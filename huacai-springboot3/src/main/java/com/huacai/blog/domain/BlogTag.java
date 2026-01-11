package com.huacai.blog.domain;

import com.huacai.system.general.annotation.Excel;
import com.huacai.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 文章标签对象 blog_tag
 *
 * @author huacai
 * @date 2026-01-11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogTag extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 标签ID（主键） */
    private String id;

    /** 标签名称 */
    @Excel(name = "标签名称")
    private String name;


}
