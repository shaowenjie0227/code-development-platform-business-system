<template>
  <div class="page-container">
    <el-card shadow="never">
      <template #header>
        <div class="card-header">
          <span>论文管理列表</span>
          <el-button type="primary">新增</el-button>
        </div>
      </template>

      <el-table :data="tableData" border>
        <el-table-column prop="name" label="用户名" />
        <el-table-column prop="luwenname" label="论文题目" />
        <el-table-column prop="lunwenupload" label="论文附件" />
        <el-table-column prop="luwencontent" label="内容" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { listbiz_LwglApi } from '@/api/generated/biz_lwgl'

const tableData = ref<any[]>([])

async function loadData() {
  const res = await listbiz_LwglApi()
  tableData.value = res.data || []
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.page-container {
  padding: 16px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
