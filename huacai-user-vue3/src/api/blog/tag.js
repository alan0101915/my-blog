import request from '@/utils/request'

// 获取标签列表
export function getTagList() {
    return request({
        url: '/blog/tag/list',
        method: 'get'
    })
}