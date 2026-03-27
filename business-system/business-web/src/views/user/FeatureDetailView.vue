<template>
  <div v-if="detail" class="detail-page">
    <el-card shadow="never">
      <template #header>{{ detail.title }}</template>
      <div class="detail-summary">{{ detail.summary }}</div>
      <div class="detail-content">{{ detail.content }}</div>
      <div class="detail-price">价格：¥{{ detail.price ?? 0 }}</div>
    </el-card>

    <div class="grid">
      <el-card shadow="never">
        <template #header>发表评论</template>
        <el-input v-model="commentText" type="textarea" :rows="4" placeholder="请输入评论内容" />
        <el-button type="primary" class="action-btn" @click="submitComment">提交评论</el-button>
        <div class="comment-list">
          <div v-for="item in detail.comments" :key="item.id" class="comment-item">
            <div>{{ item.content }}</div>
            <small>{{ item.createTime }}</small>
          </div>
        </div>
      </el-card>

      <el-card shadow="never">
        <template #header>提交订单</template>
        <el-form :model="orderForm" label-position="top">
          <el-form-item label="数量">
            <el-input-number v-model="orderForm.quantity" :min="1" />
          </el-form-item>
          <el-form-item label="联系人">
            <el-input v-model="orderForm.contactName" />
          </el-form-item>
          <el-form-item label="联系电话">
            <el-input v-model="orderForm.contactPhone" />
          </el-form-item>
          <el-form-item label="备注">
            <el-input v-model="orderForm.remark" type="textarea" :rows="3" />
          </el-form-item>
          <el-button type="success" class="action-btn" @click="submitOrder">提交订单</el-button>
        </el-form>
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import { createFeatureCommentApi, createFeatureOrderApi, getFeatureDetailApi } from '@/api/feature'
import type { FeatureDetail, FeatureOrderForm } from '@/types'

const route = useRoute()
const detail = ref<FeatureDetail | null>(null)
const commentText = ref('')
const orderForm = reactive<FeatureOrderForm>({
  featureId: 0,
  quantity: 1,
  contactName: '',
  contactPhone: '',
  remark: ''
})

async function loadDetail() {
  const { data } = await getFeatureDetailApi(Number(route.params.id))
  detail.value = data
  orderForm.featureId = data.id
}

async function submitComment() {
  if (!detail.value || !commentText.value.trim()) return
  await createFeatureCommentApi(detail.value.id, commentText.value)
  ElMessage.success('评论成功')
  commentText.value = ''
  await loadDetail()
}

async function submitOrder() {
  await createFeatureOrderApi(orderForm)
  ElMessage.success('下单成功')
  orderForm.quantity = 1
  orderForm.contactName = ''
  orderForm.contactPhone = ''
  orderForm.remark = ''
}

onMounted(loadDetail)
</script>

<style scoped lang="scss">
.detail-page {
  display: grid;
  gap: 20px;
}

.detail-summary {
  color: #64748b;
}

.detail-content {
  margin-top: 14px;
  line-height: 1.9;
}

.detail-price {
  margin-top: 16px;
  font-size: 20px;
  font-weight: 700;
  color: #0f766e;
}

.grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.action-btn {
  margin-top: 12px;
}

.comment-list {
  margin-top: 18px;
  display: grid;
  gap: 12px;
}

.comment-item {
  padding: 12px;
  border-radius: 12px;
  background: #f8fafc;
}
</style>
