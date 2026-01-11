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
import com.huacai.blog.domain.BlogTag;
import com.huacai.blog.service.IBlogTagService;
import com.huacai.system.general.utils.poi.ExcelUtil;
import com.huacai.system.general.core.page.TableDataInfo;

/**
 * 文章标签Controller
 *
 * @author huacai
 * @date 2026-01-11
 */
@RestController
@RequestMapping("/blog/tag")
public class BlogTagController extends BaseController {
    @Autowired
    private IBlogTagService blogTagService;

    /**
     * 查询文章标签列表
     */
    @GetMapping("/list")
    public TableDataInfo list(BlogTag blogTag) {
        startPage();
        List<BlogTag> list = blogTagService.selectBlogTagList(blogTag);
        return getDataTable(list);
    }

    /**
     * 导出文章标签列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, BlogTag blogTag) {
        List<BlogTag> list = blogTagService.selectBlogTagList(blogTag);
        ExcelUtil<BlogTag> util = new ExcelUtil<BlogTag>(BlogTag. class);
        util.exportExcel(response, list, "文章标签数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<BlogTag> util = new ExcelUtil<BlogTag>(BlogTag. class);
        util.importTemplateExcel(response, "文章标签数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<BlogTag> util = new ExcelUtil<BlogTag>(BlogTag. class);
        InputStream inputStream = file.getInputStream();
        List<BlogTag> list = util.importExcel(inputStream);
        inputStream.close();
        int count = blogTagService.batchInsertBlogTag(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取文章标签详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(blogTagService.selectBlogTagById(id));
    }

    /**
     * 新增文章标签
     */
    @PostMapping
    public AjaxResult add(@RequestBody BlogTag blogTag) {
        return toAjax(blogTagService.insertBlogTag(blogTag));
    }

    /**
     * 修改文章标签
     */
    @PutMapping
    public AjaxResult edit(@RequestBody BlogTag blogTag) {
        return toAjax(blogTagService.updateBlogTag(blogTag));
    }

    /**
     * 删除文章标签
     */
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(blogTagService.deleteBlogTagByIds(ids));
    }
}
