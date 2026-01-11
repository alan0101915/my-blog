package com.huacai.blog.service;

import java.util.List;
import com.huacai.blog.domain.BlogTag;

/**
 * 文章标签Service接口
 *
 * @author huacai
 * @date 2026-01-11
 */
public interface IBlogTagService
{
    /**
     * 查询文章标签
     *
     * @param id 文章标签主键
     * @return 文章标签
     */
    public BlogTag selectBlogTagById(String id);

    /**
     * 查询文章标签列表
     *
     * @param blogTag 文章标签
     * @return 文章标签集合
     */
    public List<BlogTag> selectBlogTagList(BlogTag blogTag);

    /**
     * 新增文章标签
     *
     * @param blogTag 文章标签
     * @return 结果
     */
    public int insertBlogTag(BlogTag blogTag);

    /**
     * 批量新增文章标签
     *
     * @param blogTags 文章标签List
     * @return 结果
     */
    public int batchInsertBlogTag(List<BlogTag> blogTags);

    /**
     * 修改文章标签
     *
     * @param blogTag 文章标签
     * @return 结果
     */
    public int updateBlogTag(BlogTag blogTag);

    /**
     * 批量删除文章标签
     *
     * @param ids 需要删除的文章标签主键集合
     * @return 结果
     */
    public int deleteBlogTagByIds(String[] ids);

    /**
     * 删除文章标签信息
     *
     * @param id 文章标签主键
     * @return 结果
     */
    public int deleteBlogTagById(String id);
}
