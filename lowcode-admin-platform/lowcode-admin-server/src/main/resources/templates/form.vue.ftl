<template>
  <div class="page-container">
    <el-card shadow="never">
      <template #header>${ctx.table.functionName}表单</template>
      <el-form label-width="110px">
<#list ctx.fields as field>
<#if field.isPk != 1>
        <el-form-item label="${field.columnComment}">
          <el-input v-model="form['${field.javaFieldName}']" placeholder="请输入${field.columnComment}" />
        </el-form-item>
</#if>
</#list>
        <el-form-item>
          <el-button type="primary">保存</el-button>
          <el-button>取消</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { reactive } from 'vue'

const form = reactive({
<#list ctx.fields as field>
<#if field.isPk != 1>
  '${field.javaFieldName}': null,
</#if>
</#list>
})
</script>

<style scoped>
.page-container {
  padding: 16px;
}
</style>
