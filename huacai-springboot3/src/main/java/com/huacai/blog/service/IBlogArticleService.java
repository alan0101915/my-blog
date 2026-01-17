package com.huacai.blog.service;

import java.util.List;
import com.huacai.blog.domain.BlogArticle;

/**
 * 文章Service接口
 *
 * @author huacai
 * @date 2026-01-11
 */
public interface IBlogArticleService
{
    /**
     * 查询文章
     *
     * @param id 文章主键
     * @return 文章
     */
    public BlogArticle selectBlogArticleById(String id);

    /**
     * 查询文章列表
     *
     * @param blogArticle 文章
     * @return 文章集合
     */
    public List<BlogArticle> selectBlogArticleList(BlogArticle blogArticle);

    /**
     * 查询热门文章（按阅读量降序，仅查已发布）
     *
     * @param limit 限制条数
     * @return 热门文章列表
     */
    public List<BlogArticle> selectHotArticleList(Integer limit);

    /**
     * 新增文章
     *
     * @param blogArticle 文章
     * @return 结果
     */
    public int insertBlogArticle(BlogArticle blogArticle);

    /**
     * 批量新增文章
     *
     * @param blogArticles 文章列表
     * @return 结果
     */
    public int batchInsertBlogArticle(List<BlogArticle> blogArticles);

    /**
     * 修改文章
     *
     * @param blogArticle 文章
     * @return 结果
     */
    public int updateBlogArticle(BlogArticle blogArticle);

    /**
     * 批量删除文章
     *
     * @param ids 需要删除的文章主键集合
     * @return 结果
     */
    public int deleteBlogArticleByIds(String[] ids);

    /**
     * 删除文章信息
     *
     * @param id 文章主键
     * @return 结果
     */
    public int deleteBlogArticleById(String id);

    /**
     * 递增文章阅读量
     *
     * @param id 文章ID
     * @return 结果
     */
    public int incrementViewCount(String id);

    /**
     * 根据分类名称模糊查询文章列表（关联分类表）
     * @param categoryName 分类名称
     * @param isPublish 发布状态（1-发布，0-草稿，null-全部）
     * @return 文章列表
     */
    public List<BlogArticle> selectArticleListByCategoryName(String categoryName, Long isPublish);

    // ========== 新增标签查询方法 ==========
    /**
     * 根据标签ID查询文章列表
     * @param tagId 标签ID
     * @param isPublish 发布状态（1-发布，0-草稿，null-全部）
     * @return 文章列表
     */
    public List<BlogArticle> selectArticleListByTagId(String tagId, Long isPublish);

    /**
     * 根据标签名称模糊查询文章列表
     * @param tagName 标签名称
     * @param isPublish 发布状态（1-发布，0-草稿，null-全部）
     * @return 文章列表
     */
    public List<BlogArticle> selectArticleListByTagName(String tagName, Long isPublish);
}