import axios from 'axios'
import { ElMessage } from 'element-plus'
import type { ApiResult } from '@/types'
import { getToken, removeToken } from './auth'
import router from '@/router'

const request = axios.create({
  baseURL: '/api',
  timeout: 15000
})

request.interceptors.request.use((config) => {
  const token = getToken()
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
        removeToken()
        router.push('/login')
      }
      return Promise.reject(result)
    }
    return result as any
  },
  (error) => {
    ElMessage.error(error?.response?.data?.message || error.message || '网络异常')
    if (error?.response?.status === 401) {
      removeToken()
      router.push('/login')
    }
    return Promise.reject(error)
  }
)

export default request
