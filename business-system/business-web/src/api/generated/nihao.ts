import request from '@/utils/request'

export function listnihaoApi() {
  return request({
    url: '/business/nihao/list',
    method: 'get'
  })
}

export function getnihaoDetailApi(id: string) {
  return request({
    url: '/business/nihao/' + id,
    method: 'get'
  })
}
