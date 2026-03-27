<template>
  <div class="page-container">
    <el-card shadow="never">
      <template #header>
        <div class="card-header">
          <span>${ctx.table.functionName}列表</span>
          <el-button type="primary">新增</el-button>
        </div>
      </template>

      <el-table :data="tableData" border>
<#list ctx.fields as field>
<#if field.isPk != 1>
        <el-table-column prop="${field.javaFieldName}" label="${field.columnComment}" />
</#if>
</#list>
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { list${ctx.className}Api } from '@/api/generated/${ctx.table.businessName}'

const tableData = ref<any[]>([])

async function loadData() {
  const res = await list${ctx.className}Api()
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
