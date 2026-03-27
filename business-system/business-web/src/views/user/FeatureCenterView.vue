<template>
  <div class="feature-center">
    <el-card shadow="never">
      <template #header>用户内容中心</template>
      <div class="feature-grid">
        <article v-for="item in list" :key="item.id" class="feature-card" @click="goDetail(item.id)">
          <div class="feature-title">{{ item.title }}</div>
          <div class="feature-summary">{{ item.summary || '暂无摘要' }}</div>
          <div class="feature-price">参考价格：¥{{ item.price ?? 0 }}</div>
        </article>
      </div>
    </el-card>

    <el-card shadow="never">
      <template #header>我的订单</template>
      <el-table :data="orders" border>
        <el-table-column prop="orderNo" label="订单号" min-width="180" />
        <el-table-column prop="quantity" label="数量" width="80" />
        <el-table-column prop="amount" label="金额" width="100" />
        <el-table-column prop="contactName" label="联系人" width="120" />
        <el-table-column prop="orderStatus" label="状态" width="100">
          <template #default="{ row }">
            <el-tag>{{ row.orderStatus === 0 ? '待处理' : '已处理' }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { listMyOrdersApi, listUserFeaturesApi } from '@/api/feature'
import type { FeatureItem, FeatureOrder } from '@/types'

const router = useRouter()
const list = ref<FeatureItem[]>([])
const orders = ref<FeatureOrder[]>([])

async function loadData() {
  const [{ data: features }, { data: myOrders }] = await Promise.all([listUserFeaturesApi(), listMyOrdersApi()])
  list.value = features
  orders.value = myOrders
}

function goDetail(id: number) {
  router.push(`/user/feature/${id}`)
}

onMounted(loadData)
</script>

<style scoped lang="scss">
.feature-center {
  display: grid;
  gap: 20px;
}

.feature-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 16px;
}

.feature-card {
  padding: 18px;
  border-radius: 18px;
  background: linear-gradient(135deg, #ffffff 0%, #f4f9ff 100%);
  border: 1px solid rgba(22, 50, 79, 0.08);
  cursor: pointer;
}

.feature-title {
  font-size: 18px;
  font-weight: 700;
  color: #16324f;
}

.feature-summary {
  margin-top: 10px;
  color: #5b6b73;
}

.feature-price {
  margin-top: 14px;
  color: #0f766e;
  font-weight: 700;
}
</style>
