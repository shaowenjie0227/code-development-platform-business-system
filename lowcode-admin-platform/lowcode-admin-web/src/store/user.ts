import { defineStore } from 'pinia'
import { currentUserApi, loginApi, logoutApi } from '@/api/auth'
import { getCurrentMenusApi } from '@/api/system'
import type { LoginForm, LoginUser, MenuItem } from '@/types'
import { getToken, removeToken, setToken } from '@/utils/auth'

interface UserState {
  token: string
  userInfo: LoginUser | null
  menus: MenuItem[]
}

export const useUserStore = defineStore('user', {
  state: (): UserState => ({
    token: getToken() || '',
    userInfo: null,
    menus: []
  }),
  actions: {
    async login(loginForm: LoginForm) {
      const { data } = await loginApi(loginForm)
      this.token = data.token
      setToken(data.token)
      await this.loadCurrentUser()
      await this.loadMenus()
    },
    async loadCurrentUser() {
      const { data } = await currentUserApi()
      this.userInfo = data
    },
    async loadMenus() {
      const { data } = await getCurrentMenusApi()
      this.menus = data
    },
    async logout() {
      try {
        await logoutApi()
      } finally {
        this.clearLoginState()
      }
    },
    clearLoginState() {
      this.token = ''
      this.userInfo = null
      this.menus = []
      removeToken()
    }
  }
})
