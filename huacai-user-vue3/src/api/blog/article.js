import request from '@/utils/request'

/**
 * 查询文章列表（分页+筛选）
 * @param {Object} params 筛选参数
 * @param {String} params.title 文章标题（模糊搜索）
 * @param {String} params.categoryId 分类ID
 * @param {Number} params.isPublish 发布状态（1-发布，0-草稿）
 * @param {Number} params.pageNum 当前页
 * @param {Number} params.pageSize 每页条数
 * @returns {Promise} 分页结果
 */
export function getArticleList(params) {
    return request({
        url: '/blog/article/list',
        method: 'get',
        params
    })
}

/**
 * 查询热门文章
 * @param {Number} limit 限制条数（默认5）
 * @returns {Promise} 热门文章列表
 */
export function getHotArticles(limit = 5) {
    return request({
        url: '/blog/article/hot',
        method: 'get',
        params: { limit }
    })
}

/**
 * 获取文章详情（自动增加阅读量）
 * @param {String} id 文章ID
 * @returns {Promise} 文章详情
 */
export function getArticleDetail(id) {
    return request({
        url: `/blog/article/${id}`,
        method: 'get'
    })
}

/**
 * 新增文章
 * @param {Object} data 文章数据
 * @returns {Promise} 操作结果
 */
export function addArticle(data) {
    return request({
        url: '/blog/article',
        method: 'post',
        data
    })
}

/**
 * 修改文章
 * @param {Object} data 文章数据
 * @returns {Promise} 操作结果
 */
export function updateArticle(data) {
    return request({
        url: '/blog/article',
        method: 'put',
        data
    })
}

/**
 * 删除文章
 * @param {Array} ids 文章ID数组
 * @returns {Promise} 操作结果
 */
export function deleteArticle(ids) {
    return request({
        url: `/blog/article/${ids.join(',')}`,
        method: 'delete'
    })
}

/**
 * 导出文章列表
 * @param {Object} params 筛选参数
 * @returns {Promise} 文件流
 */
export function exportArticle(params) {
    return request({
        url: '/blog/article/export',
        method: 'post',
        params,
        responseType: 'blob'
    })
}

/**
 * 导入文章数据
 * @param {File} file Excel文件
 * @returns {Promise} 导入结果
 */
export function importArticle(file) {
    const formData = new FormData()
    formData.append('file', file)
    return request({
        url: '/blog/article/importData',
        method: 'post',
        data: formData,
        headers: { 'Content-Type': 'multipart/form-data' }
    })
}

/**
 * 下载导入模板
 * @returns {Promise} 模板文件流
 */
export function downloadArticleTemplate() {
    return request({
        url: '/blog/article/importTemplate',
        method: 'post',
        responseType: 'blob'
    })
}

// ========== 新增标签查询接口 ==========
/**
 * 根据标签ID查询文章列表
 * @param {Object} params 查询参数
 * @param {String} params.tagId 标签ID
 * @param {Number} params.isPublish 发布状态（1-发布，0-草稿）
 * @param {Number} params.pageNum 当前页
 * @param {Number} params.pageSize 每页条数
 * @returns {Promise} 分页结果
 */
export function getArticleListByTagId(params) {
    return request({
        url: `/blog/article/tag/${params.tagId}`,
        method: 'get',
        params: {
            isPublish: params.isPublish,
            pageNum: params.pageNum,
            pageSize: params.pageSize
        }
    })
}

/**
 * 根据标签名称查询文章列表
 * @param {Object} params 查询参数
 * @param {String} params.tagName 标签名称
 * @param {Number} params.isPublish 发布状态（1-发布，0-草稿）
 * @param {Number} params.pageNum 当前页
 * @param {Number} params.pageSize 每页条数
 * @returns {Promise} 分页结果
 */
export function getArticleListByTagName(params) {
    return request({
        url: `/blog/article/tag/name/${params.tagName}`,
        method: 'get',
        params: {
            isPublish: params.isPublish,
            pageNum: params.pageNum,
            pageSize: params.pageSize
        }
    })
}