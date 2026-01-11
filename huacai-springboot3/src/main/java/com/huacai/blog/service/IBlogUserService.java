package com.huacai.blog.service;

import java.util.List;
import com.huacai.blog.domain.BlogUser;

/**
 * 用户Service接口
 *
 * @author huacai
 * @date 2026-01-11
 */
public interface IBlogUserService
{
    /**
     * 查询用户
     *
     * @param id 用户主键
     * @return 用户
     */
    public BlogUser selectBlogUserById(String id);

    /**
     * 查询用户列表
     *
     * @param blogUser 用户
     * @return 用户集合
     */
    public List<BlogUser> selectBlogUserList(BlogUser blogUser);

    /**
     * 新增用户
     *
     * @param blogUser 用户
     * @return 结果
     */
    public int insertBlogUser(BlogUser blogUser);

    /**
     * 批量新增用户
     *
     * @param blogUsers 用户List
     * @return 结果
     */
    public int batchInsertBlogUser(List<BlogUser> blogUsers);

    /**
     * 修改用户
     *
     * @param blogUser 用户
     * @return 结果
     */
    public int updateBlogUser(BlogUser blogUser);

    /**
     * 批量删除用户
     *
     * @param ids 需要删除的用户主键集合
     * @return 结果
     */
    public int deleteBlogUserByIds(String[] ids);

    /**
     * 删除用户信息
     *
     * @param id 用户主键
     * @return 结果
     */
    public int deleteBlogUserById(String id);
}
