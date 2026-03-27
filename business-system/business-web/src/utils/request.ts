import axios from 'axios'
import { ElMessage } from 'element-plus'
import type { ApiResult } from '@/types'
import { getToken, removeToken } from './auth'
import router from '@/router'

const request = axios.create({
  baseURL: '/api',
  timeout: 15000
})

function resolveLoginTypeByRouteOrUrl(url?: string) {
  const currentPath = router.currentRoute.value.path || ''
  if (currentPath.startsWith('/admin')) {
    return 'ADMIN' as const
  }
  if (currentPath.startsWith('/user')) {
    return 'USER' as const
  }
  const requestPath = url || ''
  return requestPath.includes('/admin/') ? 'ADMIN' as const : 'USER' as const
}

request.interceptors.request.use((config) => {
  const loginType = resolveLoginTypeByRouteOrUrl(config.url)
  const token = getToken(loginType)
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

request.interceptors.response.use(
  (response) => {
    const result = response.data as ApiResult<unknown>
    if (result.code !== 200) {
      ElMessage.error(result.message || '请求失败')
      if (result.code === 401) {
        const loginType = resolveLoginTypeByRouteOrUrl()
        removeToken(loginType)
        router.push(loginType === 'ADMIN' ? '/login/admin' : '/login/user')
      }
      return Promise.reject(result)
    }
    return result as any
  },
  (error) => {
    ElMessage.error(error?.response?.data?.message || error.message || '网络异常')
    if (error?.response?.status === 401) {
      const loginType = resolveLoginTypeByRouteOrUrl(error?.config?.url)
      removeToken(loginType)
      router.push(loginType === 'ADMIN' ? '/login/admin' : '/login/user')
    }
    return Promise.reject(error)
  }
)

export default request
