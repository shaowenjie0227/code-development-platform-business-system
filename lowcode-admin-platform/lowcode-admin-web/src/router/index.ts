import { createRouter, createWebHistory } from 'vue-router'
import { getToken } from '@/utils/auth'
import { useUserStore } from '@/store/user'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/login/LoginView.vue')
    },
    {
      path: '/',
      component: () => import('@/layout/AdminLayout.vue'),
      redirect: '/dashboard',
      children: [
        {
          path: 'dashboard',
          name: 'Dashboard',
          component: () => import('@/views/dashboard/DashboardView.vue')
        },
        {
          path: 'lowcode/app',
          name: 'LowCodeApp',
          component: () => import('@/views/lowcode/app/AppManageView.vue')
        },
        {
          path: 'lowcode/table',
          name: 'LowCodeTable',
          component: () => import('@/views/lowcode/table/TableDesignView.vue')
        },
        {
          path: 'lowcode/generator',
          name: 'LowCodeGenerator',
          component: () => import('@/views/lowcode/generator/GeneratorView.vue')
        }
      ]
    }
  ]
})

router.beforeEach(async (to, _from, next) => {
  const token = getToken()
  if (to.path === '/login') {
    if (token) {
      next('/')
    } else {
      next()
    }
    return
  }

  if (!token) {
    next('/login')
    return
  }

  const userStore = useUserStore()
  if (!userStore.userInfo) {
    try {
      await userStore.loadCurrentUser()
      await userStore.loadMenus()
    } catch (_error) {
      userStore.clearLoginState()
      next('/login')
      return
    }
  }

  next()
})

export default router
