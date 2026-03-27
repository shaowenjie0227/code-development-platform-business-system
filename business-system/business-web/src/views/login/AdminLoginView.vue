<template>
  <div class="login-page admin-page">
    <el-card class="login-card">
      <template #header>业务管理员登录</template>
      <el-form :model="form" label-position="top">
        <el-form-item label="用户名">
          <el-input v-model="form.username" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" show-password @keyup.enter="submit" />
        </el-form-item>
        <el-button type="primary" class="full-btn" @click="submit">登录管理员端</el-button>
        <div class="switch-links">
          <router-link to="/login/user">用户登录</router-link>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useAuthStore } from '@/store/auth'

const router = useRouter()
const authStore = useAuthStore()
const form = reactive({ username: 'admin', password: 'admin123' })

async function submit() {
  await authStore.loginAdmin(form)
  ElMessage.success('登录成功')
  router.push('/admin/feature')
}
</script>

<style scoped lang="scss">
.login-page {
  min-height: 100vh;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, #f6e7c7 0%, #fbfcfe 100%);
}

.login-card {
  width: min(420px, calc(100% - 40px));
}

.full-btn {
  width: 100%;
}

.switch-links {
  margin-top: 14px;
}
</style>
