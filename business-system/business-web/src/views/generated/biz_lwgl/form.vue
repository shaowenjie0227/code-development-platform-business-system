<template>
  <div class="page-container">
    <el-card shadow="never">
      <template #header>论文管理表单</template>
      <el-form label-width="110px">
        <el-form-item label="用户名">
          <el-input v-model="form['name']" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="论文题目">
          <el-input v-model="form['luwenname']" placeholder="请输入论文题目" />
        </el-form-item>
        <el-form-item label="论文附件">
          <el-input v-model="form['lunwenupload']" placeholder="请输入论文附件" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="form['luwencontent']" placeholder="请输入内容" />
        </el-form-item>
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
  'name': null,
  'luwenname': null,
  'lunwenupload': null,
  'luwencontent': null,
})
</script>

<style scoped>
.page-container {
  padding: 16px;
}
</style>
