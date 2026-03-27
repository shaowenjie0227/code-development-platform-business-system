<template>
  <div class="page-container">
    <el-card shadow="never">
      <template #header>nihao表单</template>
      <el-form label-width="110px">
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
})
</script>

<style scoped>
.page-container {
  padding: 16px;
}
</style>
