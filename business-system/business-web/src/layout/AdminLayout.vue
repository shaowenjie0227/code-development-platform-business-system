<template>
  <div class="layout-shell admin-shell">
    <header class="topbar">
      <div>
        <div class="title">业务管理员端</div>
        <div class="subtitle">功能项维护与业务数据管理</div>
      </div>
      <div class="actions">
        <span>{{ authStore.adminInfo?.realName || authStore.adminInfo?.username }}</span>
        <el-button text type="primary" @click="logout">退出</el-button>
      </div>
    </header>
    <nav class="nav-tabs">
      <router-link class="nav-link" to="/admin/feature">内容管理</router-link>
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
import { generatedAdminMenus } from '@/router/generated-routes'

const router = useRouter()
const authStore = useAuthStore()
const generatedMenus = generatedAdminMenus

async function logout() {
  await authStore.logoutAdmin()
  router.push('/login/admin')
}
</script>

<style scoped lang="scss">
.layout-shell {
  min-height: 100vh;
  background: linear-gradient(135deg, #f9f6ef 0%, #eef7f1 100%);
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
  color: #223843;
}

.subtitle {
  margin-top: 6px;
  color: #5b6b73;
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
  background: rgba(34, 56, 67, 0.08);
  color: #223843;
  text-decoration: none;
  font-weight: 600;
}

.nav-link.router-link-active {
  background: #223843;
  color: #fff;
}
</style>
