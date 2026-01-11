package com.huacai.blog.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.huacai.blog.mapper.BlogTagMapper;
import com.huacai.blog.domain.BlogTag;
import com.huacai.blog.service.IBlogTagService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

/**
 * 文章标签Service业务层处理
 *
 * @author huacai
 * @date 2026-01-11
 */
@Service
public class BlogTagServiceImpl implements IBlogTagService
{
    @Autowired
    private BlogTagMapper blogTagMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询文章标签
     *
     * @param id 文章标签主键
     * @return 文章标签
     */
    @Override
    public BlogTag selectBlogTagById(String id)
    {
        return blogTagMapper.selectBlogTagById(id);
    }

    /**
     * 查询文章标签列表
     *
     * @param blogTag 文章标签
     * @return 文章标签
     */
    @Override
    public List<BlogTag> selectBlogTagList(BlogTag blogTag)
    {
        return blogTagMapper.selectBlogTagList(blogTag);
    }

    /**
     * 新增文章标签
     *
     * @param blogTag 文章标签
     * @return 结果
     */
    @Override
    public int insertBlogTag(BlogTag blogTag)
    {
        return blogTagMapper.insertBlogTag(blogTag);
    }

    /**
     * 批量新增文章标签
     *
     * @param blogTags 文章标签List
     * @return 结果
     */
    @Override
    public int batchInsertBlogTag(List<BlogTag> blogTags)
    {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(blogTags)) {
            try {
                for (int i = 0; i < blogTags.size(); i++) {
                    int row = blogTagMapper.insertBlogTag(blogTags.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i >0 && i%100 == 0) || i == blogTags.size() - 1;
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
     * 修改文章标签
     *
     * @param blogTag 文章标签
     * @return 结果
     */
    @Override
    public int updateBlogTag(BlogTag blogTag)
    {
        return blogTagMapper.updateBlogTag(blogTag);
    }

    /**
     * 批量删除文章标签
     *
     * @param ids 需要删除的文章标签主键
     * @return 结果
     */
    @Override
    public int deleteBlogTagByIds(String[] ids)
    {
        return blogTagMapper.deleteBlogTagByIds(ids);
    }

    /**
     * 删除文章标签信息
     *
     * @param id 文章标签主键
     * @return 结果
     */
    @Override
    public int deleteBlogTagById(String id)
    {
        return blogTagMapper.deleteBlogTagById(id);
    }
}
