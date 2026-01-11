import request from '@/utils/request'

// 查询文章-标签关联列表
export function listTag_category(query) {
  return request({
    url: '/blog/tag_category/list',
    method: 'get',
    params: query
  })
}

// 查询文章-标签关联详细
export function getTag_category(id) {
  return request({
    url: '/blog/tag_category/' + id,
    method: 'get'
  })
}

// 新增文章-标签关联
export function addTag_category(data) {
  return request({
    url: '/blog/tag_category',
    method: 'post',
    data: data
  })
}

// 修改文章-标签关联
export function updateTag_category(data) {
  return request({
    url: '/blog/tag_category',
    method: 'put',
    data: data
  })
}

// 删除文章-标签关联
export function delTag_category(id) {
  return request({
    url: '/blog/tag_category/' + id,
    method: 'delete'
  })
}
