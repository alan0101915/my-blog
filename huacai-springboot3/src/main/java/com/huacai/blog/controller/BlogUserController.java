package com.huacai.blog.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.huacai.system.general.core.controller.BaseController;
import com.huacai.system.general.core.domain.AjaxResult;

import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;
import com.huacai.blog.domain.BlogUser;
import com.huacai.blog.service.IBlogUserService;
import com.huacai.system.general.utils.poi.ExcelUtil;
import com.huacai.system.general.core.page.TableDataInfo;

/**
 * 用户Controller
 *
 * @author huacai
 * @date 2026-01-11
 */
@RestController
@RequestMapping("/blog/users")
public class BlogUserController extends BaseController {
    @Autowired
    private IBlogUserService blogUserService;

    /**
     * 查询用户列表
     */
    @GetMapping("/list")
    public TableDataInfo list(BlogUser blogUser) {
        startPage();
        List<BlogUser> list = blogUserService.selectBlogUserList(blogUser);
        return getDataTable(list);
    }

    /**
     * 导出用户列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, BlogUser blogUser) {
        List<BlogUser> list = blogUserService.selectBlogUserList(blogUser);
        ExcelUtil<BlogUser> util = new ExcelUtil<BlogUser>(BlogUser. class);
        util.exportExcel(response, list, "用户数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<BlogUser> util = new ExcelUtil<BlogUser>(BlogUser. class);
        util.importTemplateExcel(response, "用户数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<BlogUser> util = new ExcelUtil<BlogUser>(BlogUser. class);
        InputStream inputStream = file.getInputStream();
        List<BlogUser> list = util.importExcel(inputStream);
        inputStream.close();
        int count = blogUserService.batchInsertBlogUser(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取用户详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(blogUserService.selectBlogUserById(id));
    }

    /**
     * 新增用户
     */
    @PostMapping
    public AjaxResult add(@RequestBody BlogUser blogUser) {
        return toAjax(blogUserService.insertBlogUser(blogUser));
    }

    /**
     * 修改用户
     */
    @PutMapping
    public AjaxResult edit(@RequestBody BlogUser blogUser) {
        return toAjax(blogUserService.updateBlogUser(blogUser));
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(blogUserService.deleteBlogUserByIds(ids));
    }
}
