package com.huacai.blog.service;

import java.util.List;
import com.huacai.blog.domain.BlogCategory;

/**
 * 文章分类Service接口
 *
 * @author huacai
 * @date 2026-01-11
 */
public interface IBlogCategoryService
{
    /**
     * 查询文章分类
     *
     * @param id 文章分类主键
     * @return 文章分类
     */
    public BlogCategory selectBlogCategoryById(String id);

    /**
     * 查询文章分类列表
     *
     * @param blogCategory 文章分类
     * @return 文章分类集合
     */
    public List<BlogCategory> selectBlogCategoryList(BlogCategory blogCategory);

    /**
     * 新增文章分类
     *
     * @param blogCategory 文章分类
     * @return 结果
     */
    public int insertBlogCategory(BlogCategory blogCategory);

    /**
     * 批量新增文章分类
     *
     * @param blogCategorys 文章分类List
     * @return 结果
     */
    public int batchInsertBlogCategory(List<BlogCategory> blogCategorys);

    /**
     * 修改文章分类
     *
     * @param blogCategory 文章分类
     * @return 结果
     */
    public int updateBlogCategory(BlogCategory blogCategory);

    /**
     * 批量删除文章分类
     *
     * @param ids 需要删除的文章分类主键集合
     * @return 结果
     */
    public int deleteBlogCategoryByIds(String[] ids);

    /**
     * 删除文章分类信息
     *
     * @param id 文章分类主键
     * @return 结果
     */
    public int deleteBlogCategoryById(String id);
}
