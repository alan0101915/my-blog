package com.huacai.blog.domain;

import com.huacai.system.general.annotation.Excel;
import com.huacai.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 文章-标签关联对象 blog_article_tag
 *
 * @author huacai
 * @date 2026-01-11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogArticleTag extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关联ID（主键） */
    private String id;

    /** 文章ID（关联blog_article表） */
    @Excel(name = "文章ID", readConverterExp = "关=联blog_article表")
    private String articleId;

    /** 标签ID（关联blog_tag表） */
    @Excel(name = "标签ID", readConverterExp = "关=联blog_tag表")
    private String tagId;


}
