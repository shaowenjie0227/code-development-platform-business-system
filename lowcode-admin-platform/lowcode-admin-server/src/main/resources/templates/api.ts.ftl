import request from '@/utils/request'

export function list${ctx.className}Api() {
  return request({
    url: '${ctx.requestMapping}/list',
    method: 'get'
  })
}

export function get${ctx.className}DetailApi(id: ${(pkField.javaType == "Long")?string("number", "string")}) {
  return request({
    url: '${ctx.requestMapping}/' + id,
    method: 'get'
  })
}
