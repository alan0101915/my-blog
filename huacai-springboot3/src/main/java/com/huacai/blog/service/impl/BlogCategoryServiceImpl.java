package com.huacai.blog.service.impl;

import java.util.List;

import com.huacai.system.general.utils.uuid.IdUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.huacai.blog.mapper.BlogCategoryMapper;
import com.huacai.blog.domain.BlogCategory;
import com.huacai.blog.service.IBlogCategoryService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

/**
 * 文章分类Service业务层处理
 *
 * @author huacai
 * @date 2026-01-11
 */
@Service
public class BlogCategoryServiceImpl implements IBlogCategoryService
{
    @Autowired
    private BlogCategoryMapper blogCategoryMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询文章分类
     *
     * @param id 文章分类主键
     * @return 文章分类
     */
    @Override
    public BlogCategory selectBlogCategoryById(String id)
    {
        return blogCategoryMapper.selectBlogCategoryById(id);
    }

    /**
     * 查询文章分类列表
     *
     * @param blogCategory 文章分类
     * @return 文章分类
     */
    @Override
    public List<BlogCategory> selectBlogCategoryList(BlogCategory blogCategory)
    {
        return blogCategoryMapper.selectBlogCategoryList(blogCategory);
    }

    /**
     * 新增文章分类
     *
     * @param blogCategory 文章分类
     * @return 结果
     */
    @Override
    public int insertBlogCategory(BlogCategory blogCategory)
    {
        return blogCategoryMapper.insertBlogCategory(blogCategory);
    }

    /**
     * 批量新增文章分类
     *
     * @param blogCategorys 文章分类List
     * @return 结果
     */
    @Override
    public int batchInsertBlogCategory(List<BlogCategory> blogCategorys)
    {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(blogCategorys)) {
            try {
                for (int i = 0; i < blogCategorys.size(); i++) {
                    int row = blogCategoryMapper.insertBlogCategory(blogCategorys.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i >0 && i%100 == 0) || i == blogCategorys.size() - 1;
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
     * 修改文章分类
     *
     * @param blogCategory 文章分类
     * @return 结果
     */
    @Override
    public int updateBlogCategory(BlogCategory blogCategory)
    {
        return blogCategoryMapper.updateBlogCategory(blogCategory);
    }

    /**
     * 批量删除文章分类
     *
     * @param ids 需要删除的文章分类主键
     * @return 结果
     */
    @Override
    public int deleteBlogCategoryByIds(String[] ids)
    {
        return blogCategoryMapper.deleteBlogCategoryByIds(ids);
    }

    /**
     * 删除文章分类信息
     *
     * @param id 文章分类主键
     * @return 结果
     */
    @Override
    public int deleteBlogCategoryById(String id)
    {
        return blogCategoryMapper.deleteBlogCategoryById(id);
    }
}
