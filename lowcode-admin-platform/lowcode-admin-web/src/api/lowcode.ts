import request from '@/utils/request'
import type {
  ExportResult,
  GeneratorPreview,
  LowCodeApp,
  LowCodeAppForm,
  LowCodeTable,
  LowCodeTableForm,
  PublishRecord
} from '@/types'

export function listAppsApi() {
  return request.get<unknown, { code: number; message: string; data: LowCodeApp[] }>('/lowcode/app/list')
}

export function createAppApi(data: LowCodeAppForm) {
  return request.post('/lowcode/app/create', data)
}

export function listTablesApi() {
  return request.get<unknown, { code: number; message: string; data: LowCodeTable[] }>('/lowcode/table/list')
}

export function createTableApi(data: LowCodeTableForm) {
  return request.post('/lowcode/table/create', data)
}

export function getTableDetailApi(tableId: number) {
  return request.get<unknown, { code: number; message: string; data: LowCodeTable }>(`/lowcode/table/detail/${tableId}`)
}

export function previewGeneratorApi(tableId: number) {
  return request.get<unknown, { code: number; message: string; data: GeneratorPreview }>(`/lowcode/generator/preview?tableId=${tableId}`)
}

export function exportGeneratorApi(tableId: number) {
  return request.post<unknown, { code: number; message: string; data: ExportResult }>('/lowcode/generator/export', {
    tableId
  })
}

export function publishApi(tableId: number, artifactType: string) {
  return request.post('/lowcode/generator/publish', {
    tableId,
    artifactType
  })
}

export function listPublishRecordsApi(tableId?: number) {
  const suffix = tableId ? `?tableId=${tableId}` : ''
  return request.get<unknown, { code: number; message: string; data: PublishRecord[] }>(`/lowcode/generator/publish-record/list${suffix}`)
}
