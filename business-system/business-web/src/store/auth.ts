import { defineStore } from 'pinia'
import { adminLoginApi, adminLogoutApi, adminMeApi, userLoginApi, userLogoutApi, userMeApi } from '@/api/auth'
import type { LoginForm, LoginUser } from '@/types'
import { getToken, removeToken, setToken } from '@/utils/auth'

interface AuthState {
  userToken: string
  adminToken: string
  userInfo: LoginUser | null
  adminInfo: LoginUser | null
}

export const useAuthStore = defineStore('auth', {
  state: (): AuthState => ({
    userToken: getToken('USER') || '',
    adminToken: getToken('ADMIN') || '',
    userInfo: null,
    adminInfo: null
  }),
  actions: {
    async loginUser(form: LoginForm) {
      const { data } = await userLoginApi(form)
      this.userToken = data.token
      setToken('USER', data.token)
      await this.loadUser()
    },
    async loginAdmin(form: LoginForm) {
      const { data } = await adminLoginApi(form)
      this.adminToken = data.token
      setToken('ADMIN', data.token)
      await this.loadAdmin()
    },
    async loadUser() {
      const { data } = await userMeApi()
      this.userInfo = data
    },
    async loadAdmin() {
      const { data } = await adminMeApi()
      this.adminInfo = data
    },
    async logoutUser() {
      try {
        await userLogoutApi()
      } finally {
        this.userToken = ''
        this.userInfo = null
        removeToken('USER')
      }
    },
    async logoutAdmin() {
      try {
        await adminLogoutApi()
      } finally {
        this.adminToken = ''
        this.adminInfo = null
        removeToken('ADMIN')
      }
    }
  }
})
