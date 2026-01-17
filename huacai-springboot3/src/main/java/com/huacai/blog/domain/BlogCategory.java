package com.huacai.blog.domain;

import com.huacai.system.general.annotation.Excel;
import com.huacai.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 文章分类对象 blog_category
 *
 * @author huacai
 * @date 2026-01-11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogCategory extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 分类ID（主键） */
    private String id;

    /** 分类名称 */
    @Excel(name = "分类名称")
    private String name;

    @Excel(name = "文章数量")
    private Long articleCount;

// 记得加get/set（Lombok的@Data会自动生成）


}
