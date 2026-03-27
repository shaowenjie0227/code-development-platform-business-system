import request from '@/utils/request'

export function listbiz_LwglApi() {
  return request({
    url: '/business/biz_lwgl/list',
    method: 'get'
  })
}

export function getbiz_LwglDetailApi(id: string) {
  return request({
    url: '/business/biz_lwgl/' + id,
    method: 'get'
  })
}
