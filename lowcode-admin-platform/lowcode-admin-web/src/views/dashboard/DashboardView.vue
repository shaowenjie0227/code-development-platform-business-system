<template>
  <div class="dashboard">
    <section class="stats-grid">
      <article class="metric-card">
        <div class="metric-label">平台定位</div>
        <div class="metric-value">双项目独立运行</div>
        <p>低代码平台与业务系统数据库完全分离，便于答辩展示。</p>
      </article>
      <article class="metric-card">
        <div class="metric-label">技术主线</div>
        <div class="metric-value">SpringBoot + Vue3</div>
        <p>后端元数据驱动，前端页面模板化生成。</p>
      </article>
      <article class="metric-card">
        <div class="metric-label">认证体系</div>
        <div class="metric-value">JWT + Redis</div>
        <p>管理员登录、会话续期、权限菜单已接通。</p>
      </article>
    </section>

    <el-card shadow="never">
      <template #header>当前开发进度</template>
      <el-timeline>
        <el-timeline-item timestamp="已完成">超级管理员后端工程骨架</el-timeline-item>
        <el-timeline-item timestamp="已完成">RBAC 基础接口</el-timeline-item>
        <el-timeline-item timestamp="已完成">应用管理、表设计、字段配置</el-timeline-item>
        <el-timeline-item timestamp="已完成">SQL / Java / Vue3 代码生成预览</el-timeline-item>
      </el-timeline>
    </el-card>
  </div>
</template>

<style scoped lang="scss">
.dashboard {
  display: grid;
  gap: 20px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 18px;
}

.metric-card {
  padding: 22px;
  border-radius: 24px;
  background: linear-gradient(135deg, #fffaf2 0%, #ffffff 100%);
}

.metric-label {
  font-size: 13px;
  color: #6b7280;
}

.metric-value {
  margin: 8px 0 10px;
  font-size: 26px;
  font-weight: 700;
  color: #1d3557;
}

@media (max-width: 960px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
}
</style>
