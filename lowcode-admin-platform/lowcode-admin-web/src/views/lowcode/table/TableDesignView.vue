<template>
  <div class="table-design">
    <el-card shadow="never">
      <template #header>
        <div class="panel-header">
          <span>已配置数据表</span>
          <el-button type="primary" @click="loadTables">刷新</el-button>
        </div>
      </template>

      <el-table :data="tableList" border @row-click="handleSelectTable">
        <el-table-column prop="tableName" label="表名" min-width="140" />
        <el-table-column prop="tableComment" label="表说明" min-width="150" />
        <el-table-column prop="appName" label="所属应用" min-width="120" />
        <el-table-column prop="className" label="类名" min-width="120" />
        <el-table-column prop="businessName" label="业务名" min-width="120" />
      </el-table>
    </el-card>

    <el-card shadow="never">
      <template #header>新建表设计</template>

      <el-form ref="formRef" :model="form" :rules="rules" label-position="top">
        <el-form-item label="所属应用" prop="appId">
          <el-select v-model="form.appId" placeholder="请选择应用" style="width: 100%">
            <el-option v-for="item in appList" :key="item.id" :label="item.appName" :value="item.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="表名" prop="tableName">
          <el-input v-model="form.tableName" placeholder="如: biz_leave_apply" />
        </el-form-item>
        <el-form-item label="表注释" prop="tableComment">
          <el-input v-model="form.tableComment" placeholder="如: 请假申请表" />
        </el-form-item>
        <el-form-item label="类名" prop="className">
          <el-input v-model="form.className" placeholder="如: LeaveApply" />
        </el-form-item>
        <el-form-item label="业务名" prop="businessName">
          <el-input v-model="form.businessName" placeholder="如: leaveApply" />
        </el-form-item>
        <el-form-item label="功能名" prop="functionName">
          <el-input v-model="form.functionName" placeholder="如: 请假申请" />
        </el-form-item>
        <el-form-item label="是否启用审核">
          <el-switch v-model="auditSwitch" />
        </el-form-item>

        <div class="field-toolbar">
          <span>字段配置</span>
          <el-button size="small" @click="addField">新增字段</el-button>
        </div>

        <div v-for="(field, index) in form.fields" :key="index" class="field-card">
          <div class="field-card-title">
            <span>字段 {{ index + 1 }}</span>
            <el-button text type="danger" @click="removeField(index)">删除</el-button>
          </div>
          <div class="field-grid">
            <el-input v-model="field.columnName" placeholder="字段名" />
            <el-input v-model="field.columnComment" placeholder="字段说明" />
            <el-select v-model="field.dbType" placeholder="数据库类型">
              <el-option label="bigint" value="bigint" />
              <el-option label="varchar" value="varchar" />
              <el-option label="int" value="int" />
              <el-option label="datetime" value="datetime" />
            </el-select>
            <el-select v-model="field.javaType" placeholder="Java类型">
              <el-option label="Long" value="Long" />
              <el-option label="String" value="String" />
              <el-option label="Integer" value="Integer" />
              <el-option label="LocalDateTime" value="LocalDateTime" />
            </el-select>
            <el-select v-model="field.tsType" placeholder="TS类型">
              <el-option label="number" value="number" />
              <el-option label="string" value="string" />
            </el-select>
            <el-select v-model="field.htmlType" placeholder="组件类型">
              <el-option label="input" value="input" />
              <el-option label="textarea" value="textarea" />
              <el-option label="date" value="date" />
              <el-option label="select" value="select" />
            </el-select>
          </div>
        </div>

        <el-button type="primary" :loading="submitting" @click="submit">保存表设计</el-button>
      </el-form>
    </el-card>

    <el-card v-if="selectedTable" shadow="never">
      <template #header>表详情预览</template>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="表名">{{ selectedTable.tableName }}</el-descriptions-item>
        <el-descriptions-item label="说明">{{ selectedTable.tableComment }}</el-descriptions-item>
        <el-descriptions-item label="类名">{{ selectedTable.className }}</el-descriptions-item>
        <el-descriptions-item label="功能名">{{ selectedTable.functionName }}</el-descriptions-item>
      </el-descriptions>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'
import { ElMessage } from 'element-plus'
import { createTableApi, getTableDetailApi, listAppsApi, listTablesApi } from '@/api/lowcode'
import type { LowCodeApp, LowCodeField, LowCodeTable, LowCodeTableForm } from '@/types'

const formRef = ref<FormInstance>()
const submitting = ref(false)
const appList = ref<LowCodeApp[]>([])
const tableList = ref<LowCodeTable[]>([])
const selectedTable = ref<LowCodeTable | null>(null)
const auditSwitch = ref(false)

const form = reactive<LowCodeTableForm>({
  appId: undefined,
  tableName: '',
  tableComment: '',
  className: '',
  businessName: '',
  functionName: '',
  genMode: 1,
  tplCategory: 'single',
  hasAudit: 0,
  remark: '',
  fields: []
})

const rules: FormRules = {
  appId: [{ required: true, message: '请选择所属应用', trigger: 'change' }],
  tableName: [{ required: true, message: '请输入表名', trigger: 'blur' }],
  tableComment: [{ required: true, message: '请输入表说明', trigger: 'blur' }],
  className: [{ required: true, message: '请输入类名', trigger: 'blur' }],
  businessName: [{ required: true, message: '请输入业务名', trigger: 'blur' }],
  functionName: [{ required: true, message: '请输入功能名', trigger: 'blur' }]
}

function createDefaultField(index: number): LowCodeField {
  return {
    columnName: '',
    columnComment: '',
    dbType: 'varchar',
    javaType: 'String',
    tsType: 'string',
    columnLength: 255,
    columnScale: null,
    isPk: index === 0 ? 1 : 0,
    isRequired: 1,
    isUnique: 0,
    isInsert: 1,
    isEdit: 1,
    isList: 1,
    isQuery: 0,
    queryType: 'eq',
    htmlType: 'input',
    dictType: '',
    sortNo: index + 1
  }
}

function addField() {
  form.fields.push(createDefaultField(form.fields.length))
}

function removeField(index: number) {
  form.fields.splice(index, 1)
}

async function loadApps() {
  const { data } = await listAppsApi()
  appList.value = data
}

async function loadTables() {
  const { data } = await listTablesApi()
  tableList.value = data
}

async function handleSelectTable(row: LowCodeTable) {
  const { data } = await getTableDetailApi(row.id)
  selectedTable.value = data
}

async function submit() {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return
  if (!form.fields.length) {
    ElMessage.warning('请至少配置一个字段')
    return
  }
  form.hasAudit = auditSwitch.value ? 1 : 0
  submitting.value = true
  try {
    await createTableApi(form)
    ElMessage.success('表设计保存成功')
    Object.assign(form, {
      appId: undefined,
      tableName: '',
      tableComment: '',
      className: '',
      businessName: '',
      functionName: '',
      genMode: 1,
      tplCategory: 'single',
      hasAudit: 0,
      remark: '',
      fields: []
    })
    auditSwitch.value = false
    addField()
    await loadTables()
  } finally {
    submitting.value = false
  }
}

onMounted(async () => {
  addField()
  await Promise.all([loadApps(), loadTables()])
})
</script>

<style scoped lang="scss">
.table-design {
  display: grid;
  gap: 20px;
}

.panel-header,
.field-toolbar,
.field-card-title {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.field-card {
  margin-bottom: 14px;
  padding: 16px;
  border-radius: 16px;
  background: #f8fafc;
}

.field-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 12px;
}

@media (max-width: 900px) {
  .field-grid {
    grid-template-columns: 1fr;
  }
}
</style>
