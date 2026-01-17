package com.huacai.blog.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.huacai.blog.domain.BlogArticle;

/**
 * 文章Mapper接口
 *
 * @author huacai
 * @date 2026-01-11
 */
@Mapper
public interface BlogArticleMapper
{
    /**
     * 查询文章
     *
     * @param id 文章主键
     * @return 文章
     */
    public BlogArticle selectBlogArticleById(String id);

    /**
     * 查询文章列表（支持模糊搜索、分类筛选、发布状态筛选）
     *
     * @param blogArticle 文章
     * @return 文章集合
     */
    public List<BlogArticle> selectBlogArticleList(BlogArticle blogArticle);

    /**
     * 查询热门文章（按阅读量降序）
     *
     * @param blogArticle 查询条件（仅用isPublish）
     * @return 热门文章列表
     */
    public List<BlogArticle> selectHotArticleList(BlogArticle blogArticle);

    /**
     * 新增文章
     *
     * @param blogArticle 文章
     * @return 结果
     */
    public int insertBlogArticle(BlogArticle blogArticle);

    /**
     * 修改文章
     *
     * @param blogArticle 文章
     * @return 结果
     */
    public int updateBlogArticle(BlogArticle blogArticle);

    /**
     * 删除文章
     *
     * @param id 文章主键
     * @return 结果
     */
    public int deleteBlogArticleById(String id);

    /**
     * 批量删除文章
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBlogArticleByIds(String[] ids);

    /**
     * 递增阅读量
     *
     * @param id 文章ID
     * @return 结果
     */
    public int incrementViewCount(String id);

    /**
     * 根据分类名称模糊查询文章列表（关联分类表）
     * @param categoryName 分类名称
     * @param isPublish 发布状态
     * @return 文章列表
     */
    public List<BlogArticle> selectArticleListByCategoryName(String categoryName, Long isPublish);

    // ========== 新增标签查询方法 ==========
    /**
     * 根据标签ID查询文章列表（关联中间表blog_article_tag）
     * @param tagId 标签ID
     * @param isPublish 发布状态
     * @return 文章列表
     */
    public List<BlogArticle> selectArticleListByTagId(String tagId, Long isPublish);

    /**
     * 根据标签名称模糊查询文章列表（关联标签表+中间表）
     * @param tagName 标签名称
     * @param isPublish 发布状态
     * @return 文章列表
     */
    public List<BlogArticle> selectArticleListByTagName(String tagName, Long isPublish);
}