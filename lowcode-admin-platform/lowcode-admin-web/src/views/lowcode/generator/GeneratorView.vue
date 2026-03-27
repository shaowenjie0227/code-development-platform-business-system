<template>
  <div class="generator-page">
    <el-card shadow="never">
      <template #header>代码生成预览</template>
      <div class="toolbar">
        <el-select v-model="selectedTableId" placeholder="请选择数据表" style="width: 320px">
          <el-option v-for="item in tableList" :key="item.id" :label="`${item.tableName} - ${item.tableComment}`" :value="item.id" />
        </el-select>
        <el-button type="primary" :disabled="!selectedTableId" @click="loadPreview">生成预览</el-button>
        <el-button type="success" :disabled="!selectedTableId" @click="exportSource">导出到业务系统</el-button>
        <el-button :disabled="!selectedTableId" @click="publish('full')">记录发布</el-button>
      </div>
    </el-card>

    <el-card v-if="preview" shadow="never">
      <template #header>{{ preview.tableName }} 生成结果</template>
      <el-tabs>
        <el-tab-pane label="SQL">
          <pre class="code-block">{{ preview.createTableSql }}</pre>
        </el-tab-pane>
        <el-tab-pane label="后端文件">
          <div v-for="file in preview.backendFiles" :key="file.filePath" class="code-section">
            <div class="code-title">{{ file.filePath }}{{ file.fileName }}</div>
            <pre class="code-block">{{ file.content }}</pre>
          </div>
        </el-tab-pane>
        <el-tab-pane label="前端文件">
          <div v-for="file in preview.frontendFiles" :key="file.filePath" class="code-section">
            <div class="code-title">{{ file.filePath }}</div>
            <pre class="code-block">{{ file.content }}</pre>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>

    <el-card shadow="never">
      <template #header>发布记录</template>
      <el-table :data="publishRecords" border>
        <el-table-column prop="publishVersion" label="版本号" min-width="160" />
        <el-table-column prop="artifactType" label="产物类型" min-width="100" />
        <el-table-column prop="targetSystem" label="目标系统" min-width="120" />
        <el-table-column prop="artifactPath" label="产物路径" min-width="220" />
        <el-table-column prop="createTime" label="发布时间" min-width="160" />
      </el-table>
    </el-card>

    <el-card v-if="exportSummary" shadow="never">
      <template #header>最近一次导出结果</template>
      <el-descriptions :column="1" border>
        <el-descriptions-item label="SQL 文件">{{ exportSummary.sqlFile }}</el-descriptions-item>
        <el-descriptions-item label="后端文件数">{{ exportSummary.backendFiles.length }}</el-descriptions-item>
        <el-descriptions-item label="前端文件数">{{ exportSummary.frontendFiles.length }}</el-descriptions-item>
      </el-descriptions>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { exportGeneratorApi, listPublishRecordsApi, listTablesApi, previewGeneratorApi, publishApi } from '@/api/lowcode'
import type { ExportResult, GeneratorPreview, LowCodeTable, PublishRecord } from '@/types'

const tableList = ref<LowCodeTable[]>([])
const selectedTableId = ref<number>()
const preview = ref<GeneratorPreview | null>(null)
const publishRecords = ref<PublishRecord[]>([])
const exportSummary = ref<ExportResult | null>(null)

async function loadTables() {
  const { data } = await listTablesApi()
  tableList.value = data
}

async function loadPreview() {
  if (!selectedTableId.value) return
  const { data } = await previewGeneratorApi(selectedTableId.value)
  preview.value = data
  await loadPublishRecords()
}

async function publish(artifactType: string) {
  if (!selectedTableId.value) return
  await publishApi(selectedTableId.value, artifactType)
  ElMessage.success('发布记录已生成')
  await loadPublishRecords()
}

async function exportSource() {
  if (!selectedTableId.value) return
  const { data } = await exportGeneratorApi(selectedTableId.value)
  exportSummary.value = data
  ElMessage.success('代码已导出到 business-system 工程目录')
  await loadPublishRecords()
}

async function loadPublishRecords() {
  const { data } = await listPublishRecordsApi(selectedTableId.value)
  publishRecords.value = data
}

onMounted(async () => {
  await loadTables()
  await loadPublishRecords()
})
</script>

<style scoped lang="scss">
.generator-page {
  display: grid;
  gap: 20px;
}

.toolbar {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.code-section + .code-section {
  margin-top: 20px;
}

.code-title {
  margin-bottom: 10px;
  font-weight: 600;
  color: #1d3557;
}

.code-block {
  margin: 0;
  padding: 18px;
  border-radius: 16px;
  background: #10233d;
  color: #f7f7f7;
  overflow: auto;
  line-height: 1.6;
}
</style>
