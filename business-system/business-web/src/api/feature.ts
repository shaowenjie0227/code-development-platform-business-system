import request from '@/utils/request'
import type { FeatureComment, FeatureDetail, FeatureItem, FeatureItemForm, FeatureOrder, FeatureOrderForm } from '@/types'

export function listUserFeaturesApi() {
  return request.get<unknown, { code: number; message: string; data: FeatureItem[] }>('/business/user/feature/list')
}

export function getFeatureDetailApi(featureId: number) {
  return request.get<unknown, { code: number; message: string; data: FeatureDetail }>(`/business/user/feature/detail/${featureId}`)
}

export function createFeatureCommentApi(featureId: number, content: string) {
  return request.post<unknown, { code: number; message: string; data: number }>('/business/user/feature/comment', {
    featureId,
    content
  })
}

export function createFeatureOrderApi(data: FeatureOrderForm) {
  return request.post<unknown, { code: number; message: string; data: number }>('/business/user/feature/order', data)
}

export function listMyOrdersApi() {
  return request.get<unknown, { code: number; message: string; data: FeatureOrder[] }>('/business/user/feature/order/my-list')
}

export function listAdminFeaturesApi() {
  return request.get<unknown, { code: number; message: string; data: FeatureItem[] }>('/business/admin/feature/list')
}

export function saveFeatureApi(data: FeatureItemForm) {
  return request.post<unknown, { code: number; message: string; data: number }>('/business/admin/feature/save', data)
}
