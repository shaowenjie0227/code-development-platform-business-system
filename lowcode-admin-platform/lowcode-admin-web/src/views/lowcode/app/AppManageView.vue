<template>
  <div class="page-grid">
    <el-card shadow="never">
      <template #header>
        <div class="panel-header">
          <span>应用列表</span>
          <el-button type="primary" @click="loadApps">刷新</el-button>
        </div>
      </template>

      <el-table :data="appList" border>
        <el-table-column prop="appCode" label="应用编码" min-width="130" />
        <el-table-column prop="appName" label="应用名称" min-width="140" />
        <el-table-column prop="packageBase" label="基础包名" min-width="200" />
        <el-table-column prop="moduleName" label="模块名" min-width="110" />
        <el-table-column prop="author" label="作者" min-width="100" />
      </el-table>
    </el-card>

    <el-card shadow="never">
      <template #header>新建应用</template>

      <el-form ref="formRef" :model="form" :rules="rules" label-position="top">
        <el-form-item label="应用编码" prop="appCode">
          <el-input v-model="form.appCode" placeholder="如: business" />
        </el-form-item>
        <el-form-item label="应用名称" prop="appName">
          <el-input v-model="form.appName" placeholder="如: 业务系统" />
        </el-form-item>
        <el-form-item label="基础包名" prop="packageBase">
          <el-input v-model="form.packageBase" placeholder="如: com.example.business" />
        </el-form-item>
        <el-form-item label="模块名" prop="moduleName">
          <el-input v-model="form.moduleName" placeholder="如: business" />
        </el-form-item>
        <el-form-item label="表前缀">
          <el-input v-model="form.tablePrefix" placeholder="如: biz_" />
        </el-form-item>
        <el-form-item label="作者">
          <el-input v-model="form.author" placeholder="作者姓名" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" :rows="3" placeholder="补充说明" />
        </el-form-item>
        <el-button type="primary" :loading="submitting" @click="submit">创建应用</el-button>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { ElMessage } from 'element-plus'
import { createAppApi, listAppsApi } from '@/api/lowcode'
import type { LowCodeApp, LowCodeAppForm } from '@/types'

const appList = ref<LowCodeApp[]>([])
const submitting = ref(false)
const formRef = ref<FormInstance>()

const form = reactive<LowCodeAppForm>({
  appCode: '',
  appName: '',
  packageBase: 'com.example.business',
  moduleName: 'business',
  tablePrefix: 'biz_',
  author: 'student',
  remark: ''
})

const rules: FormRules = {
  appCode: [{ required: true, message: '请输入应用编码', trigger: 'blur' }],
  appName: [{ required: true, message: '请输入应用名称', trigger: 'blur' }],
  packageBase: [{ required: true, message: '请输入基础包名', trigger: 'blur' }],
  moduleName: [{ required: true, message: '请输入模块名', trigger: 'blur' }]
}

async function loadApps() {
  const { data } = await listAppsApi()
  appList.value = data
}

async function submit() {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return
  submitting.value = true
  try {
    await createAppApi(form)
    ElMessage.success('应用创建成功')
    Object.assign(form, {
      appCode: '',
      appName: '',
      packageBase: 'com.example.business',
      moduleName: 'business',
      tablePrefix: 'biz_',
      author: 'student',
      remark: ''
    })
    await loadApps()
  } finally {
    submitting.value = false
  }
}

onMounted(loadApps)
</script>

<style scoped lang="scss">
.page-grid {
  display: grid;
  grid-template-columns: 1.2fr 0.8fr;
  gap: 20px;
}

.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

@media (max-width: 1100px) {
  .page-grid {
    grid-template-columns: 1fr;
  }
}
</style>
