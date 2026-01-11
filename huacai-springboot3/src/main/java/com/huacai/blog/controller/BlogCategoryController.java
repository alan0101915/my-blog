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
import com.huacai.blog.domain.BlogCategory;
import com.huacai.blog.service.IBlogCategoryService;
import com.huacai.system.general.utils.poi.ExcelUtil;
import com.huacai.system.general.core.page.TableDataInfo;

/**
 * 文章分类Controller
 *
 * @author huacai
 * @date 2026-01-11
 */
@RestController
@RequestMapping("/blog/category")
public class BlogCategoryController extends BaseController {
    @Autowired
    private IBlogCategoryService blogCategoryService;

    /**
     * 查询文章分类列表
     */
    @GetMapping("/list")
    public TableDataInfo list(BlogCategory blogCategory) {
        startPage();
        List<BlogCategory> list = blogCategoryService.selectBlogCategoryList(blogCategory);
        return getDataTable(list);
    }

    /**
     * 导出文章分类列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, BlogCategory blogCategory) {
        List<BlogCategory> list = blogCategoryService.selectBlogCategoryList(blogCategory);
        ExcelUtil<BlogCategory> util = new ExcelUtil<BlogCategory>(BlogCategory. class);
        util.exportExcel(response, list, "文章分类数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<BlogCategory> util = new ExcelUtil<BlogCategory>(BlogCategory. class);
        util.importTemplateExcel(response, "文章分类数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<BlogCategory> util = new ExcelUtil<BlogCategory>(BlogCategory. class);
        InputStream inputStream = file.getInputStream();
        List<BlogCategory> list = util.importExcel(inputStream);
        inputStream.close();
        int count = blogCategoryService.batchInsertBlogCategory(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取文章分类详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(blogCategoryService.selectBlogCategoryById(id));
    }

    /**
     * 新增文章分类
     */
    @PostMapping
    public AjaxResult add(@RequestBody BlogCategory blogCategory) {
        return toAjax(blogCategoryService.insertBlogCategory(blogCategory));
    }

    /**
     * 修改文章分类
     */
    @PutMapping
    public AjaxResult edit(@RequestBody BlogCategory blogCategory) {
        return toAjax(blogCategoryService.updateBlogCategory(blogCategory));
    }

    /**
     * 删除文章分类
     */
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(blogCategoryService.deleteBlogCategoryByIds(ids));
    }
}
