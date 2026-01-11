package com.huacai.blog.service;

import java.util.List;
import com.huacai.blog.domain.BlogArticleTag;

/**
 * 文章-标签关联Service接口
 *
 * @author huacai
 * @date 2026-01-11
 */
public interface IBlogArticleTagService
{
    /**
     * 查询文章-标签关联
     *
     * @param id 文章-标签关联主键
     * @return 文章-标签关联
     */
    public BlogArticleTag selectBlogArticleTagById(String id);

    /**
     * 查询文章-标签关联列表
     *
     * @param blogArticleTag 文章-标签关联
     * @return 文章-标签关联集合
     */
    public List<BlogArticleTag> selectBlogArticleTagList(BlogArticleTag blogArticleTag);

    /**
     * 新增文章-标签关联
     *
     * @param blogArticleTag 文章-标签关联
     * @return 结果
     */
    public int insertBlogArticleTag(BlogArticleTag blogArticleTag);

    /**
     * 批量新增文章-标签关联
     *
     * @param blogArticleTags 文章-标签关联List
     * @return 结果
     */
    public int batchInsertBlogArticleTag(List<BlogArticleTag> blogArticleTags);

    /**
     * 修改文章-标签关联
     *
     * @param blogArticleTag 文章-标签关联
     * @return 结果
     */
    public int updateBlogArticleTag(BlogArticleTag blogArticleTag);

    /**
     * 批量删除文章-标签关联
     *
     * @param ids 需要删除的文章-标签关联主键集合
     * @return 结果
     */
    public int deleteBlogArticleTagByIds(String[] ids);

    /**
     * 删除文章-标签关联信息
     *
     * @param id 文章-标签关联主键
     * @return 结果
     */
    public int deleteBlogArticleTagById(String id);
}
