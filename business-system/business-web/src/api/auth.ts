import request from '@/utils/request'
import type { LoginForm, LoginResponse, LoginUser, RegisterForm } from '@/types'

export function userRegisterApi(data: RegisterForm) {
  return request.post('/auth/user/register', data)
}

export function userLoginApi(data: LoginForm) {
  return request.post<unknown, { code: number; message: string; data: LoginResponse }>('/auth/user/login', data)
}

export function adminLoginApi(data: LoginForm) {
  return request.post<unknown, { code: number; message: string; data: LoginResponse }>('/auth/admin/login', data)
}

export function userMeApi() {
  return request.get<unknown, { code: number; message: string; data: LoginUser }>('/auth/user/me')
}

export function adminMeApi() {
  return request.get<unknown, { code: number; message: string; data: LoginUser }>('/auth/admin/me')
}

export function userLogoutApi() {
  return request.post('/auth/user/logout')
}

export function adminLogoutApi() {
  return request.post('/auth/admin/logout')
}
