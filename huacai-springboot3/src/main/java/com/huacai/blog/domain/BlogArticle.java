package com.huacai.blog.domain;

import com.huacai.system.general.annotation.Excel;
import com.huacai.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 文章对象 blog_article
 *
 * @author huacai
 * @date 2026-01-11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogArticle extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 文章ID（主键） */
    private String id;

    /** 文章标题 */
    @Excel(name = "文章标题")
    private String title;

    /** 文章内容 */
    @Excel(name = "文章内容")
    private String content;

    /** 分类ID（关联blog_category表） */
    @Excel(name = "分类ID", readConverterExp = "关=联blog_category表")
    private String categoryId;

    /** 阅读量 */
    @Excel(name = "阅读量")
    private Long viewCount;

    /** 是否发布：1-发布，0-草稿 */
    @Excel(name = "是否发布：1-发布，0-草稿")
    private Long isPublish;


}
