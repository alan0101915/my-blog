package com.huacai.blog.domain;

import com.huacai.system.general.annotation.Excel;
import com.huacai.system.general.core.domain.BaseEntity;
import lombok.*;

/**
 * 用户对象 blog_user
 *
 * @author huacai
 * @date 2026-01-11
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogUser extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID（主键） */
    private String id;

    /** 用户名/博主昵称 */
    @Excel(name = "用户名/博主昵称")
    private String username;

    /** 加密后的密码 */
    @Excel(name = "加密后的密码")
    private String password;


}
