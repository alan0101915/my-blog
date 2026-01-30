package com.huacai.blog.controller;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.huacai.system.general.core.controller.BaseController;
import com.huacai.system.general.core.domain.AjaxResult;
import java.io.InputStream;
import org.springframework.web.multipart.MultipartFile;
import com.huacai.blog.domain.BlogArticle;
import com.huacai.blog.service.IBlogArticleService;
import com.huacai.system.general.utils.poi.ExcelUtil;
import com.huacai.system.general.core.page.TableDataInfo;

/**
 * 文章Controller
 *
 * @author huacai
 * @date 2026-01-11
 */
@RestController
@RequestMapping("/blog/article")
public class BlogArticleController extends BaseController
{
    @Autowired
    private IBlogArticleService blogArticleService;

    /**
     * 查询文章列表（支持分页+筛选）
     */
    @GetMapping("/list")
    public TableDataInfo list(BlogArticle blogArticle)
    {
        startPage(); // 启动分页（BaseController自带）
        List<BlogArticle> list = blogArticleService.selectBlogArticleList(blogArticle);
        return getDataTable(list); // 返回分页数据
    }

    /**
     * 查询热门文章（按阅读量降序）
     */
    @GetMapping("/hot")
    public AjaxResult hot(@RequestParam(defaultValue = "5") Integer limit)
    {
        List<BlogArticle> list = blogArticleService.selectHotArticleList(limit);
        return AjaxResult.success(list);
    }

    /**
     * 导出文章列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, BlogArticle blogArticle)
    {
        List<BlogArticle> list = blogArticleService.selectBlogArticleList(blogArticle);
        ExcelUtil<BlogArticle> util = new ExcelUtil<>(BlogArticle.class);
        util.exportExcel(response, list, "文章数据");
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<BlogArticle> util = new ExcelUtil<>(BlogArticle.class);
        util.importTemplateExcel(response, "文章数据");
    }

    /**
     * 导入数据
     */
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception
    {
        InputStream inputStream = file.getInputStream();
        ExcelUtil<BlogArticle> util = new ExcelUtil<>(BlogArticle.class);
        List<BlogArticle> list = util.importExcel(inputStream);
        inputStream.close();

        int count = blogArticleService.batchInsertBlogArticle(list);
        return AjaxResult.success("导入成功" + count + "条信息！");
    }

    /**
     * 获取文章详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        // 阅读量+1（已在Service层添加参数校验，无需额外处理）
        blogArticleService.incrementViewCount(id);
        return AjaxResult.success(blogArticleService.selectBlogArticleById(id));
    }

    /**
     * 新增文章
     */
    @PostMapping
    public AjaxResult add(@RequestBody BlogArticle blogArticle)
    {
        return toAjax(blogArticleService.insertBlogArticle(blogArticle));
    }

    /**
     * 修改文章
     */
    @PutMapping
    public AjaxResult edit(@RequestBody BlogArticle blogArticle)
    {
        return toAjax(blogArticleService.updateBlogArticle(blogArticle));
    }

    /**
     * 删除文章
     */
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(blogArticleService.deleteBlogArticleByIds(ids));
    }

    /**
     * 根据分类ID查询文章列表（支持分页+发布状态筛选）
     */
    @GetMapping("/category/{categoryId}")
    public TableDataInfo listByCategoryId(
            @PathVariable String categoryId,
            @RequestParam(required = false) Long isPublish) {
        // 构造查询条件
        BlogArticle blogArticle = new BlogArticle();
        blogArticle.setCategoryId(categoryId);
        blogArticle.setIsPublish(isPublish); // 可选：筛选已发布/草稿

        startPage(); // 启用分页（和现有list接口一致）
        List<BlogArticle> list = blogArticleService.selectBlogArticleList(blogArticle);
        return getDataTable(list); // 返回分页数据
    }

    /**
     * 根据分类名称模糊查询文章列表（关联分类表，支持分页）
     */
    @GetMapping("/category/name/{categoryName}")
    public TableDataInfo listByCategoryName(
            @PathVariable String categoryName,
            @RequestParam(required = false) Long isPublish) {
        startPage();
        List<BlogArticle> list = blogArticleService.selectArticleListByCategoryName(categoryName, isPublish);
        return getDataTable(list);
    }

    // ========== 新增标签查询接口 ==========
    /**
     * 根据标签ID查询文章列表（支持分页+发布状态筛选）
     */
    @GetMapping("/tag/{tagId}")
    public TableDataInfo listByTagId(
            @PathVariable String tagId,
            @RequestParam(required = false) Long isPublish) {
        startPage();
        List<BlogArticle> list = blogArticleService.selectArticleListByTagId(tagId, isPublish);
        return getDataTable(list);
    }

    /**
     * 根据标签名称模糊查询文章列表（支持分页+发布状态筛选）
     */
    @GetMapping("/tag/name/{tagName}")
    public TableDataInfo listByTagName(
            @PathVariable String tagName,
            @RequestParam(required = false) Long isPublish) {
        startPage();
        List<BlogArticle> list = blogArticleService.selectArticleListByTagName(tagName, isPublish);
        return getDataTable(list);
    }
}