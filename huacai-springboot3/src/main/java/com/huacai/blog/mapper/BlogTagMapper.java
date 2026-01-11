package com.huacai.blog.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.huacai.blog.domain.BlogTag;

/**
 * 文章标签Mapper接口
 *
 * @author huacai
 * @date 2026-01-11
 */
@Mapper
public interface BlogTagMapper
{
    /**
     * 查询文章标签
     *
     * @param id 文章标签主键
     * @return 文章标签
     */
    public BlogTag selectBlogTagById(String id);

    /**
     * 查询文章标签列表
     *
     * @param blogTag 文章标签
     * @return 文章标签集合
     */
    public List<BlogTag> selectBlogTagList(BlogTag blogTag);

    /**
     * 新增文章标签
     *
     * @param blogTag 文章标签
     * @return 结果
     */
    public int insertBlogTag(BlogTag blogTag);

    /**
     * 修改文章标签
     *
     * @param blogTag 文章标签
     * @return 结果
     */
    public int updateBlogTag(BlogTag blogTag);

    /**
     * 删除文章标签
     *
     * @param id 文章标签主键
     * @return 结果
     */
    public int deleteBlogTagById(String id);

    /**
     * 批量删除文章标签
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBlogTagByIds(String[] ids);
}
