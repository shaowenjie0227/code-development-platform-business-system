<template>
  <div class="page-container">
    <el-card shadow="never">
      <template #header>
        <div class="card-header">
          <span>nihao列表</span>
          <el-button type="primary">新增</el-button>
        </div>
      </template>

      <el-table :data="tableData" border>
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { listnihaoApi } from '@/api/generated/nihao'

const tableData = ref<any[]>([])

async function loadData() {
  const res = await listnihaoApi()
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
