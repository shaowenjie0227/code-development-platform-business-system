export interface ApiResult<T> {
  code: number
  message: string
  data: T
}

export interface LoginForm {
  username: string
  password: string
}

export interface RegisterForm {
  username: string
  password: string
  nickName: string
  realName?: string
  phone?: string
  email?: string
}

export interface LoginUser {
  id: number
  username: string
  realName: string
  loginType: 'USER' | 'ADMIN'
}

export interface LoginResponse {
  token: string
  tokenType: string
  expireSeconds: number
  id: number
  username: string
  realName: string
  loginType: 'USER' | 'ADMIN'
}

export interface FeatureItem {
  id: number
  title: string
  summary?: string
  content?: string
  coverImage?: string
  price?: number
  status: number
  sortNo: number
  createTime: string
}

export interface FeatureItemForm {
  id?: number
  title: string
  summary?: string
  content?: string
  coverImage?: string
  price?: number
  status: number
  sortNo: number
}

export interface FeatureComment {
  id: number
  featureId: number
  userId: number
  content: string
  createTime: string
}

export interface FeatureDetail extends FeatureItem {
  comments: FeatureComment[]
}

export interface FeatureOrder {
  id: number
  featureId: number
  orderNo: string
  quantity: number
  amount: number
  contactName: string
  contactPhone: string
  remark?: string
  orderStatus: number
  createTime: string
}

export interface FeatureOrderForm {
  featureId: number
  quantity: number
  contactName: string
  contactPhone: string
  remark?: string
}
