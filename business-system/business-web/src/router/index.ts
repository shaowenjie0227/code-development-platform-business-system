import { createRouter, createWebHistory } from 'vue-router'
import { getToken } from '@/utils/auth'
import { useAuthStore } from '@/store/auth'
import { generatedAdminRoutes, generatedUserRoutes } from './generated-routes'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/login/user',
      component: () => import('@/views/login/UserLoginView.vue')
    },
    {
      path: '/login/admin',
      component: () => import('@/views/login/AdminLoginView.vue')
    },
    {
      path: '/register',
      component: () => import('@/views/login/RegisterView.vue')
    },
    {
      path: '/user',
      component: () => import('@/layout/UserLayout.vue'),
      redirect: '/user/feature',
      children: [
        {
          path: 'feature',
          component: () => import('@/views/user/FeatureCenterView.vue')
        },
        {
          path: 'feature/:id',
          component: () => import('@/views/user/FeatureDetailView.vue')
        },
        ...generatedUserRoutes
      ]
    },
    {
      path: '/admin',
      component: () => import('@/layout/AdminLayout.vue'),
      redirect: '/admin/feature',
      children: [
        {
          path: 'feature',
          component: () => import('@/views/admin/FeatureManageView.vue')
        },
        ...generatedAdminRoutes
      ]
    },
    {
      path: '/',
      redirect: '/login/user'
    }
  ]
})

router.beforeEach(async (to, _from, next) => {
  const authStore = useAuthStore()
  if (to.path.startsWith('/login') || to.path === '/register') {
    next()
    return
  }

  if (to.path.startsWith('/user')) {
    const token = getToken('USER')
    if (!token) {
      next('/login/user')
      return
    }
    if (!authStore.userInfo) {
      try {
        await authStore.loadUser()
      } catch (_error) {
        next('/login/user')
        return
      }
    }
  }

  if (to.path.startsWith('/admin')) {
    const token = getToken('ADMIN')
    if (!token) {
      next('/login/admin')
      return
    }
    if (!authStore.adminInfo) {
      try {
        await authStore.loadAdmin()
      } catch (_error) {
        next('/login/admin')
        return
      }
    }
  }

  next()
})

export default router
