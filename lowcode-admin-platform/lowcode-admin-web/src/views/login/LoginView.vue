<template>
  <div class="login-page">
    <div class="login-hero">
      <div class="hero-kicker">Graduation Project</div>
      <h1>低代码超级管理员平台</h1>
      <p>从数据表设计到业务系统代码生成，统一在这里完成。</p>
      <ul class="hero-points">
        <li>独立数据库与独立部署架构</li>
        <li>JWT + Redis 企业级认证</li>
        <li>后端与 Vue3 页面自动生成</li>
      </ul>
    </div>

    <el-card class="login-card" shadow="hover">
      <template #header>
        <div class="login-card-title">管理员登录</div>
      </template>

      <el-form ref="formRef" :model="form" :rules="rules" label-position="top">
        <el-form-item prop="username" label="用户名">
          <el-input v-model="form.username" placeholder="请输入管理员账号" />
        </el-form-item>
        <el-form-item prop="password" label="密码">
          <el-input v-model="form.password" show-password placeholder="请输入密码" @keyup.enter="handleLogin" />
        </el-form-item>
        <el-button type="primary" class="submit-btn" :loading="loading" @click="handleLogin">登录平台</el-button>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'

const router = useRouter()
const userStore = useUserStore()
const loading = ref(false)
const formRef = ref<FormInstance>()

const form = reactive({
  username: 'admin',
  password: 'admin123'
})

const rules: FormRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

async function handleLogin() {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) {
    return
  }
  loading.value = true
  try {
    await userStore.login(form)
    ElMessage.success('登录成功')
    router.push('/dashboard')
  } finally {
    loading.value = false
  }
}
</script>

<style scoped lang="scss">
.login-page {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 1.15fr 0.85fr;
  background:
    radial-gradient(circle at 15% 20%, rgba(255, 183, 3, 0.28), transparent 18%),
    radial-gradient(circle at 78% 16%, rgba(42, 157, 143, 0.22), transparent 24%),
    linear-gradient(135deg, #12355b 0%, #1d3557 42%, #faf7f2 42%, #f5efe6 100%);
}

.login-hero {
  padding: 72px 64px;
  color: #fffdf8;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.login-hero h1 {
  margin: 8px 0 16px;
  font-size: 48px;
  line-height: 1.1;
}

.hero-kicker {
  display: inline-flex;
  width: fit-content;
  padding: 6px 12px;
  border-radius: 999px;
  background: rgba(255, 255, 255, 0.12);
  font-size: 12px;
}

.hero-points {
  margin-top: 28px;
  padding-left: 20px;
  line-height: 2;
}

.login-card {
  width: min(440px, calc(100% - 48px));
  align-self: center;
  justify-self: center;
}

.login-card-title {
  font-size: 20px;
  font-weight: 700;
  color: #1d3557;
}

.submit-btn {
  width: 100%;
  margin-top: 12px;
}

@media (max-width: 960px) {
  .login-page {
    grid-template-columns: 1fr;
  }
}
</style>
