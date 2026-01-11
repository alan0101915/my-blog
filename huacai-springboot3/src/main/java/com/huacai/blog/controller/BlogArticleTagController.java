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
import com.huacai.blog.domain.BlogArticleTag;
import com.huacai.blog.service.IBlogArticleTagService;
import com.huacai.system.general.utils.poi.ExcelUtil;
import com.huacai.system.general.core.page.TableDataInfo;

/**
 * 文章-标签关联Controller
 *
 * @author huacai
 * @date 2026-01-11
 */
@RestController
@RequestMapping("/blog/tag_category")
public class BlogArticleTagController extends BaseController {
    @Autowired
    private IBlogArticleTagService blogArticleTagService;

    /**
     * 查询文章-标签关联列表
     */
    @GetMapping("/list")
    public TableDataInfo list(BlogArticleTag blogArticleTag) {
        startPage();
        List<BlogArticleTag> list = blogArticleTagService.selectBlogArticleTagList(blogArticleTag);
        return getDataTable(list);
    }

    /**
     * 导出文章-标签关联列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, BlogArticleTag blogArticleTag) {
        List<BlogArticleTag> list = blogArticleTagService.selectBlogArticleTagList(blogArticleTag);
        ExcelUtil<BlogArticleTag> util = new ExcelUtil<BlogArticleTag>(BlogArticleTag. class);
        util.exportExcel(response, list, "文章-标签关联数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<BlogArticleTag> util = new ExcelUtil<BlogArticleTag>(BlogArticleTag. class);
        util.importTemplateExcel(response, "文章-标签关联数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<BlogArticleTag> util = new ExcelUtil<BlogArticleTag>(BlogArticleTag. class);
        InputStream inputStream = file.getInputStream();
        List<BlogArticleTag> list = util.importExcel(inputStream);
        inputStream.close();
        int count = blogArticleTagService.batchInsertBlogArticleTag(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取文章-标签关联详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(blogArticleTagService.selectBlogArticleTagById(id));
    }

    /**
     * 新增文章-标签关联
     */
    @PostMapping
    public AjaxResult add(@RequestBody BlogArticleTag blogArticleTag) {
        return toAjax(blogArticleTagService.insertBlogArticleTag(blogArticleTag));
    }

    /**
     * 修改文章-标签关联
     */
    @PutMapping
    public AjaxResult edit(@RequestBody BlogArticleTag blogArticleTag) {
        return toAjax(blogArticleTagService.updateBlogArticleTag(blogArticleTag));
    }

    /**
     * 删除文章-标签关联
     */
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(blogArticleTagService.deleteBlogArticleTagByIds(ids));
    }
}
