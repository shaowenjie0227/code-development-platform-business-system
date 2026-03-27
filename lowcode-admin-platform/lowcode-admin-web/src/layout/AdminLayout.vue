<template>
  <div class="admin-layout">
    <aside class="sidebar">
      <div class="brand">
        <div class="brand-badge">LC</div>
        <div>
          <div class="brand-title">低代码引擎</div>
          <div class="brand-subtitle">Super Admin Console</div>
        </div>
      </div>

      <el-menu
        router
        :default-active="activePath"
        background-color="transparent"
        text-color="#d8deef"
        active-text-color="#ffffff"
      >
        <el-menu-item index="/dashboard">控制台</el-menu-item>
        <el-menu-item index="/lowcode/app">应用管理</el-menu-item>
        <el-menu-item index="/lowcode/table">表设计</el-menu-item>
        <el-menu-item index="/lowcode/generator">代码生成</el-menu-item>
      </el-menu>
    </aside>

    <section class="main-panel">
      <header class="topbar">
        <div>
          <div class="page-title">超级管理员平台</div>
          <div class="page-subtitle">独立运行的低代码配置与生成中心</div>
        </div>
        <div class="toolbar">
          <span class="user-name">{{ userStore.userInfo?.realName || userStore.userInfo?.username }}</span>
          <el-button text type="primary" @click="handleLogout">退出登录</el-button>
        </div>
      </header>

      <main class="page-body">
        <router-view />
      </main>
    </section>
  </div>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const activePath = computed(() => route.path)

async function handleLogout() {
  await userStore.logout()
  router.push('/login')
}
</script>

<style scoped lang="scss">
.admin-layout {
  display: grid;
  grid-template-columns: 260px 1fr;
  min-height: 100vh;
  background:
    radial-gradient(circle at top left, rgba(39, 125, 161, 0.2), transparent 26%),
    linear-gradient(135deg, #f4efe7 0%, #eef4f8 45%, #f9fafc 100%);
}

.sidebar {
  padding: 24px 18px;
  background: linear-gradient(180deg, #1f3a5f 0%, #16263c 100%);
  color: #fff;
}

.brand {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 4px 8px 24px;
}

.brand-badge {
  width: 44px;
  height: 44px;
  display: grid;
  place-items: center;
  border-radius: 14px;
  background: linear-gradient(135deg, #ffb703 0%, #fb8500 100%);
  color: #10233d;
  font-weight: 700;
}

.brand-title {
  font-size: 18px;
  font-weight: 700;
}

.brand-subtitle {
  font-size: 12px;
  color: rgba(216, 222, 239, 0.7);
}

.main-panel {
  display: flex;
  flex-direction: column;
  min-width: 0;
}

.topbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 24px 28px 12px;
}

.page-title {
  font-size: 24px;
  font-weight: 700;
  color: #1d3557;
}

.page-subtitle {
  margin-top: 6px;
  color: #5c677d;
  font-size: 13px;
}

.toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-name {
  padding: 8px 12px;
  border-radius: 999px;
  background: rgba(29, 53, 87, 0.08);
  color: #1d3557;
  font-weight: 600;
}

.page-body {
  padding: 0 28px 28px;
}

@media (max-width: 960px) {
  .admin-layout {
    grid-template-columns: 1fr;
  }
}
</style>
