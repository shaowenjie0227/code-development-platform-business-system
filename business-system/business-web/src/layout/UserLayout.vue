<template>
  <div class="layout-shell user-shell">
    <header class="topbar">
      <div>
        <div class="title">用户端业务系统</div>
        <div class="subtitle">请假申请与状态查询</div>
      </div>
      <div class="actions">
        <span>{{ authStore.userInfo?.realName || authStore.userInfo?.username }}</span>
        <el-button text type="primary" @click="logout">退出</el-button>
      </div>
    </header>
    <nav class="nav-tabs">
      <router-link class="nav-link" to="/user/feature">功能中心</router-link>
      <router-link
        v-for="item in generatedMenus"
        :key="item.path"
        class="nav-link"
        :to="item.path"
      >
        {{ item.title }}
      </router-link>
    </nav>
    <main class="content">
      <router-view />
    </main>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from 'vue-router'
import { useAuthStore } from '@/store/auth'
import { generatedUserMenus } from '@/router/generated-routes'

const router = useRouter()
const authStore = useAuthStore()
const generatedMenus = generatedUserMenus

async function logout() {
  await authStore.logoutUser()
  router.push('/login/user')
}
</script>

<style scoped lang="scss">
.layout-shell {
  min-height: 100vh;
  background: linear-gradient(135deg, #f7f9fc 0%, #eef4ff 100%);
}

.topbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 24px 28px;
}

.title {
  font-size: 26px;
  font-weight: 700;
  color: #16324f;
}

.subtitle {
  margin-top: 6px;
  color: #64748b;
}

.actions {
  display: flex;
  gap: 12px;
  align-items: center;
}

.content {
  padding: 0 28px 28px;
}

.nav-tabs {
  display: flex;
  gap: 12px;
  padding: 0 28px 16px;
  flex-wrap: wrap;
}

.nav-link {
  padding: 8px 14px;
  border-radius: 999px;
  background: rgba(22, 50, 79, 0.08);
  color: #16324f;
  text-decoration: none;
  font-weight: 600;
}

.nav-link.router-link-active {
  background: #16324f;
  color: #fff;
}
</style>
