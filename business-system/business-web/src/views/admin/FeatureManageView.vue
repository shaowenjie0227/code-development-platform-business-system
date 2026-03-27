<template>
  <div class="page-grid">
    <el-card shadow="never">
      <template #header>
        <div class="header-bar">
          <span>展示内容列表</span>
          <el-button type="primary" @click="loadData">刷新</el-button>
        </div>
      </template>

      <el-table :data="list" border @row-click="fillForm">
        <el-table-column prop="title" label="标题" min-width="160" />
        <el-table-column prop="summary" label="摘要" min-width="200" />
        <el-table-column prop="price" label="价格" width="100" />
        <el-table-column prop="sortNo" label="排序" width="90" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'">
              {{ row.status === 1 ? '上架' : '下架' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-card shadow="never">
      <template #header>内容维护</template>
      <el-form :model="form" label-position="top">
        <el-form-item label="标题">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="摘要">
          <el-input v-model="form.summary" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="form.content" type="textarea" :rows="5" />
        </el-form-item>
        <el-form-item label="图片地址">
          <el-input v-model="form.coverImage" />
        </el-form-item>
        <el-form-item label="价格">
          <el-input-number v-model="form.price" :min="0" :precision="2" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sortNo" :min="0" />
        </el-form-item>
        <el-form-item label="上架状态">
          <el-switch v-model="statusSwitch" />
        </el-form-item>
        <div class="form-actions">
          <el-button type="primary" @click="submit">保存</el-button>
          <el-button @click="resetForm">重置</el-button>
        </div>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { listAdminFeaturesApi, saveFeatureApi } from '@/api/feature'
import type { FeatureItem, FeatureItemForm } from '@/types'

const list = ref<FeatureItem[]>([])
const statusSwitch = ref(true)
const form = reactive<FeatureItemForm>({
  id: undefined,
  title: '',
  summary: '',
  content: '',
  coverImage: '',
  price: 0,
  status: 1,
  sortNo: 1
})

async function loadData() {
  const { data } = await listAdminFeaturesApi()
  list.value = data
}

function fillForm(row: FeatureItem) {
  Object.assign(form, row)
  statusSwitch.value = row.status === 1
}

function resetForm() {
  Object.assign(form, {
    id: undefined,
    title: '',
    summary: '',
    content: '',
    coverImage: '',
    price: 0,
    status: 1,
    sortNo: 1
  })
  statusSwitch.value = true
}

async function submit() {
  form.status = statusSwitch.value ? 1 : 0
  await saveFeatureApi(form)
  ElMessage.success('保存成功')
  resetForm()
  await loadData()
}

onMounted(loadData)
</script>

<style scoped lang="scss">
.page-grid {
  display: grid;
  grid-template-columns: 1.1fr 0.9fr;
  gap: 20px;
}

.header-bar,
.form-actions {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
