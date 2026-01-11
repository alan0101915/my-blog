package com.huacai.blog.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.huacai.blog.domain.BlogUser;

/**
 * 用户Mapper接口
 *
 * @author huacai
 * @date 2026-01-11
 */
@Mapper
public interface BlogUserMapper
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
     * 修改用户
     *
     * @param blogUser 用户
     * @return 结果
     */
    public int updateBlogUser(BlogUser blogUser);

    /**
     * 删除用户
     *
     * @param id 用户主键
     * @return 结果
     */
    public int deleteBlogUserById(String id);

    /**
     * 批量删除用户
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBlogUserByIds(String[] ids);
}
