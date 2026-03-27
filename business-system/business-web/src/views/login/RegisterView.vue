<template>
  <div class="login-page register-page">
    <el-card class="login-card">
      <template #header>用户注册</template>
      <el-form :model="form" label-position="top">
        <el-form-item label="用户名">
          <el-input v-model="form.username" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" show-password />
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="form.nickName" />
        </el-form-item>
        <el-form-item label="真实姓名">
          <el-input v-model="form.realName" />
        </el-form-item>
        <el-button type="primary" class="full-btn" @click="submit">注册并返回登录</el-button>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { userRegisterApi } from '@/api/auth'

const router = useRouter()
const form = reactive({
  username: '',
  password: '',
  nickName: '',
  realName: '',
  phone: '',
  email: ''
})

async function submit() {
  await userRegisterApi(form)
  ElMessage.success('注册成功')
  router.push('/login/user')
}
</script>

<style scoped lang="scss">
.login-page {
  min-height: 100vh;
  display: grid;
  place-items: center;
  background: linear-gradient(135deg, #f4f9e8 0%, #fafcff 100%);
}

.login-card {
  width: min(460px, calc(100% - 40px));
}

.full-btn {
  width: 100%;
}
</style>
