package com.huacai.blog.service.impl;

import java.util.List;
import com.huacai.system.general.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.huacai.blog.mapper.BlogUserMapper;
import com.huacai.blog.domain.BlogUser;
import com.huacai.blog.service.IBlogUserService;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.util.CollectionUtils;

/**
 * 用户Service业务层处理
 *
 * @author huacai
 * @date 2026-01-11
 */
@Service
public class BlogUserServiceImpl implements IBlogUserService
{
    @Autowired
    private BlogUserMapper blogUserMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询用户
     *
     * @param id 用户主键
     * @return 用户
     */
    @Override
    public BlogUser selectBlogUserById(String id)
    {
        return blogUserMapper.selectBlogUserById(id);
    }

    /**
     * 查询用户列表
     *
     * @param blogUser 用户
     * @return 用户
     */
    @Override
    public List<BlogUser> selectBlogUserList(BlogUser blogUser)
    {
        return blogUserMapper.selectBlogUserList(blogUser);
    }

    /**
     * 新增用户
     *
     * @param blogUser 用户
     * @return 结果
     */
    @Override
    public int insertBlogUser(BlogUser blogUser)
    {
        blogUser.setCreateTime(DateUtils.getNowDate());
        return blogUserMapper.insertBlogUser(blogUser);
    }

    /**
     * 批量新增用户
     *
     * @param blogUsers 用户List
     * @return 结果
     */
    @Override
    public int batchInsertBlogUser(List<BlogUser> blogUsers)
    {
        SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
        int count = 0;
        if (!CollectionUtils.isEmpty(blogUsers)) {
            try {
                for (int i = 0; i < blogUsers.size(); i++) {
                    int row = blogUserMapper.insertBlogUser(blogUsers.get(i));
                    // 防止内存溢出，每100次提交一次,并清除缓存
                    boolean bool = (i >0 && i%100 == 0) || i == blogUsers.size() - 1;
                    if (bool){
                        sqlSession.commit();
                        sqlSession.clearCache();
                    }
                    count = i + 1;
                }
            }catch (Exception e){
                e.printStackTrace();
                // 没有提交的数据可以回滚
                sqlSession.rollback();
            }finally {
                sqlSession.close();
                return count;
            }
        }
        return count;
    }

    /**
     * 修改用户
     *
     * @param blogUser 用户
     * @return 结果
     */
    @Override
    public int updateBlogUser(BlogUser blogUser)
    {
        return blogUserMapper.updateBlogUser(blogUser);
    }

    /**
     * 批量删除用户
     *
     * @param ids 需要删除的用户主键
     * @return 结果
     */
    @Override
    public int deleteBlogUserByIds(String[] ids)
    {
        return blogUserMapper.deleteBlogUserByIds(ids);
    }

    /**
     * 删除用户信息
     *
     * @param id 用户主键
     * @return 结果
     */
    @Override
    public int deleteBlogUserById(String id)
    {
        return blogUserMapper.deleteBlogUserById(id);
    }
}
