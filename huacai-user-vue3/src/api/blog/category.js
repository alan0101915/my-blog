import request from '@/utils/request'

// 获取分类列表（含每个分类的文章数量）
export const getCategoryList = () => {
    return request({
        url: '/blog/category/list',
        method: 'get'
    })
}