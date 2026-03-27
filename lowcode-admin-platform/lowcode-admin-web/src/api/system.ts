import request from '@/utils/request'
import type { MenuItem } from '@/types'

export function getCurrentMenusApi() {
  return request.get<unknown, { code: number; message: string; data: MenuItem[] }>('/system/menu/current')
}
