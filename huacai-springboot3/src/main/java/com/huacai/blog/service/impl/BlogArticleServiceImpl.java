package com.huacai.blog.service.impl;

import java.util.List;
import com.huacai.system.general.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.huacai.blog.mapper.BlogArticleMapper;
import com.huacai.blog.domain.BlogArticle;
import com.huacai.blog.service.IBlogArticleService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

/**
 * 文章Service业务层处理
 *
 * @author huacai
 * @date 2026-01-11
 */
@Service
public class BlogArticleServiceImpl implements IBlogArticleService
{
    @Autowired
    private BlogArticleMapper blogArticleMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询文章
     *
     * @param id 文章主键
     * @return 文章
     */
    @Override
    public BlogArticle selectBlogArticleById(String id)
    {
        return blogArticleMapper.selectBlogArticleById(id);
    }

    /**
     * 查询文章列表
     *
     * @param blogArticle 文章
     * @return 文章集合
     */
    @Override
    public List<BlogArticle> selectBlogArticleList(BlogArticle blogArticle)
    {
        return blogArticleMapper.selectBlogArticleList(blogArticle);
    }

    /**
     * 查询热门文章
     *
     * @param limit 限制条数
     * @return 热门文章列表
     */
    @Override
    public List<BlogArticle> selectHotArticleList(Integer limit)
    {
        BlogArticle query = new BlogArticle();
        query.setIsPublish(1L); // 仅查已发布
        List<BlogArticle> list = blogArticleMapper.selectHotArticleList(query);
        // 限制返回条数
        if (limit != null && list.size() > limit) {
            return list.subList(0, limit);
        }
        return list;
    }

    /**
     * 新增文章
     *
     * @param blogArticle 文章
     * @return 结果
     */
    @Override
    public int insertBlogArticle(BlogArticle blogArticle)
    {
        // 设置默认值
        if (blogArticle.getViewCount() == null) {
            blogArticle.setViewCount(0L);
        }
        if (blogArticle.getIsPublish() == null) {
            blogArticle.setIsPublish(0L); // 默认草稿
        }
        blogArticle.setCreateTime(DateUtils.getNowDate());
        blogArticle.setUpdateTime(DateUtils.getNowDate());
        return blogArticleMapper.insertBlogArticle(blogArticle);
    }

    /**
     * 批量新增文章
     *
     * @param blogArticles 文章列表
     * @return 结果
     */
    @Override
    public int batchInsertBlogArticle(List<BlogArticle> blogArticles)
    {
        if (CollectionUtils.isEmpty(blogArticles)) {
            return 0;
        }

        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        BlogArticleMapper batchMapper = sqlSession.getMapper(BlogArticleMapper.class);
        int count = 0;

        try {
            for (int i = 0; i < blogArticles.size(); i++) {
                BlogArticle article = blogArticles.get(i);
                // 设置默认值和时间
                if (article.getViewCount() == null) {
                    article.setViewCount(0L);
                }
                if (article.getIsPublish() == null) {
                    article.setIsPublish(0L);
                }
                article.setCreateTime(DateUtils.getNowDate());
                article.setUpdateTime(DateUtils.getNowDate());

                batchMapper.insertBlogArticle(article);
                count++;

                // 每100条提交一次，防止内存溢出
                if (i > 0 && i % 100 == 0) {
                    sqlSession.commit();
                    sqlSession.clearCache();
                }
            }
            // 提交剩余数据
            sqlSession.commit();
        } catch (Exception e) {
            sqlSession.rollback();
            e.printStackTrace();
            count = 0;
        } finally {
            sqlSession.close();
        }
        return count;
    }

    /**
     * 修改文章
     *
     * @param blogArticle 文章
     * @return 结果
     */
    @Override
    public int updateBlogArticle(BlogArticle blogArticle)
    {
        blogArticle.setUpdateTime(DateUtils.getNowDate());
        return blogArticleMapper.updateBlogArticle(blogArticle);
    }

    /**
     * 批量删除文章
     *
     * @param ids 需要删除的文章主键集合
     * @return 结果
     */
    @Override
    public int deleteBlogArticleByIds(String[] ids)
    {
        return blogArticleMapper.deleteBlogArticleByIds(ids);
    }

    /**
     * 删除文章信息
     *
     * @param id 文章主键
     * @return 结果
     */
    @Override
    public int deleteBlogArticleById(String id)
    {
        return blogArticleMapper.deleteBlogArticleById(id);
    }

    /**
     * 递增阅读量（核心优化：添加参数校验，杜绝非数字值传入）
     *
     * @param id 文章ID
     * @return 结果
     */
    @Override
    public int incrementViewCount(String id)
    {
        // 1. 非空校验：避免null或空字符串传入
        if (id == null || id.trim().isEmpty()) {
            return 0;
        }
        String articleId = id.trim();

        // 2. 纯数字校验：避免"listByTag"、"Vue3"等非数字字符串传入
        if (!articleId.matches("^\\d+$")) {
            return 0;
        }

        // 3. 校验通过，执行数据库更新
        return blogArticleMapper.incrementViewCount(articleId);
    }

    @Override
    public List<BlogArticle> selectArticleListByCategoryName(String categoryName, Long isPublish) {
        return blogArticleMapper.selectArticleListByCategoryName(categoryName, isPublish);
    }

    // ========== 新增标签查询实现 ==========
    @Override
    public List<BlogArticle> selectArticleListByTagId(String tagId, Long isPublish) {
        return blogArticleMapper.selectArticleListByTagId(tagId, isPublish);
    }

    @Override
    public List<BlogArticle> selectArticleListByTagName(String tagName, Long isPublish) {
        return blogArticleMapper.selectArticleListByTagName(tagName, isPublish);
    }
}