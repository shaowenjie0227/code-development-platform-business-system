import type { RouteRecordRaw } from 'vue-router'

const generatedViews = import.meta.glob('/src/views/generated/*/index.vue')

function resolveModuleName(filePath: string) {
  const parts = filePath.split('/')
  return parts[parts.length - 2]
}

export const generatedUserRoutes = Object.entries(generatedViews).map(([filePath, loader]) => {
  const moduleName = resolveModuleName(filePath)
  return {
    path: `generated/${moduleName}`,
    name: `Generated${moduleName}`,
    component: loader as RouteRecordRaw['component']
  }
}) as RouteRecordRaw[]

export const generatedUserMenus = generatedUserRoutes.map((route) => ({
  path: `/user/${route.path}`,
  title: String(route.name).replace(/^Generated/, '') || 'Generated'
}))

export const generatedAdminRoutes = Object.entries(generatedViews).map(([filePath, loader]) => {
  const moduleName = resolveModuleName(filePath)
  return {
    path: `generated/${moduleName}`,
    name: `AdminGenerated${moduleName}`,
    component: loader as RouteRecordRaw['component']
  }
}) as RouteRecordRaw[]

export const generatedAdminMenus = generatedAdminRoutes.map((route) => ({
  path: `/admin/${route.path}`,
  title: String(route.name).replace(/^AdminGenerated/, '') || 'Generated'
}))
