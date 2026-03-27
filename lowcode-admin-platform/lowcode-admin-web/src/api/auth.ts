import request from '@/utils/request'
import type { LoginForm, LoginResponse, LoginUser } from '@/types'

export function loginApi(data: LoginForm) {
  return request.post<unknown, { code: number; message: string; data: LoginResponse }>('/auth/login', data)
}

export function currentUserApi() {
  return request.get<unknown, { code: number; message: string; data: LoginUser }>('/auth/me')
}

export function logoutApi() {
  return request.post('/auth/logout')
}
