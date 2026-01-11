package com.huacai.blog.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.huacai.blog.mapper.BlogArticleTagMapper;
import com.huacai.blog.domain.BlogArticleTag;
import com.huacai.blog.service.IBlogArticleTagService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

/**
 * 文章-标签关联Service业务层处理
 *
 * @author huacai
 * @date 2026-01-11
 */
@Service
public class BlogArticleTagServiceImpl implements IBlogArticleTagService
{
    @Autowired
    private BlogArticleTagMapper blogArticleTagMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询文章-标签关联
     *
     * @param id 文章-标签关联主键
     * @return 文章-标签关联
     */
    @Override
    public BlogArticleTag selectBlogArticleTagById(String id)
    {
        return blogArticleTagMapper.selectBlogArticleTagById(id);
    }

    /**
     * 查询文章-标签关联列表
     *
     * @param blogArticleTag 文章-标签关联
     * @return 文章-标签关联
     */
    @Override
    public List<BlogArticleTag> selectBlogArticleTagList(BlogArticleTag blogArticleTag)
    {
        return blogArticleTagMapper.selectBlogArticleTagList(blogArticleTag);
    }

    /**
     * 新增文章-标签关联
     *
     * @param blogArticleTag 文章-标签关联
     * @return 结果
     */
    @Override
    public int insertBlogArticleTag(BlogArticleTag blogArticleTag)
    {
        return blogArticleTagMapper.insertBlogArticleTag(blogArticleTag);
    }

    /**
     * 批量新增文章-标签关联
     *
     * @param blogArticleTags 文章-标签关联List
     * @return 结果
     */
    @Override
    public int batchInsertBlogArticleTag(List<BlogArticleTag> blogArticleTags)
    {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(blogArticleTags)) {
            try {
                for (int i = 0; i < blogArticleTags.size(); i++) {
                    int row = blogArticleTagMapper.insertBlogArticleTag(blogArticleTags.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i >0 && i%100 == 0) || i == blogArticleTags.size() - 1;
                    if (bool){
                        sqlSession.commit();
                        sqlSession.clearCache();
                    }
                    count = i + 1;
                }
            }catch (Exception e){
                e.printStackTrace();
                // 没有提交的数据可以回滚
                sqlSession.rollback();
            }finally {
                sqlSession.close();
                return count;
            }
        }
        return count;
    }

    /**
     * 修改文章-标签关联
     *
     * @param blogArticleTag 文章-标签关联
     * @return 结果
     */
    @Override
    public int updateBlogArticleTag(BlogArticleTag blogArticleTag)
    {
        return blogArticleTagMapper.updateBlogArticleTag(blogArticleTag);
    }

    /**
     * 批量删除文章-标签关联
     *
     * @param ids 需要删除的文章-标签关联主键
     * @return 结果
     */
    @Override
    public int deleteBlogArticleTagByIds(String[] ids)
    {
        return blogArticleTagMapper.deleteBlogArticleTagByIds(ids);
    }

    /**
     * 删除文章-标签关联信息
     *
     * @param id 文章-标签关联主键
     * @return 结果
     */
    @Override
    public int deleteBlogArticleTagById(String id)
    {
        return blogArticleTagMapper.deleteBlogArticleTagById(id);
    }
}
