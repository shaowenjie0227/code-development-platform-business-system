# 低代码开发平台 + 业务系统（两个前后端独立项目）

本项目是一个双系统的低代码开发与生成平台，包含两个独立运行的系统（运行截图在下面）：

1. 超级管理员平台 `lowcode-admin-platform`
   - 用于表设计、字段配置、代码生成、发布记录管理
2. 业务系统 `business-system`
   - 用于用户注册登录、内容展示、评论、下单、管理员内容管理

## 技术栈

- 后端：Spring Boot、MyBatis-Plus、MySQL、Redis、JWT
- 前端：Vue3、Vite、TypeScript、Element Plus、Pinia

## 项目结构

```text
G:/project
├── lowcode-admin-platform
│   ├── lowcode-admin-server
│   └── lowcode-admin-web
├── business-system
│   ├── business-server
│   └── business-web
├── sql
└── docs
```

## 数据库

- 低代码平台数据库：`lowcode_engine`
- 业务系统数据库：`business_system`

两个系统数据库完全分离，可独立部署运行。

## 运行截图

### ![7eccdd35-601e-40c6-aded-d30a4cb95d5b](G:\project\docs\pictures\7eccdd35-601e-40c6-aded-d30a4cb95d5b.png)

![e507fc48-e3b6-4323-9d31-0d3fb7267ae1](G:\project\docs\pictures\e507fc48-e3b6-4323-9d31-0d3fb7267ae1.png)

![db6b88d1-35cf-4998-b4b0-3c2e9ccfd22c](G:\project\docs\pictures\db6b88d1-35cf-4998-b4b0-3c2e9ccfd22c.png)

![bcbba3da-dc40-49f6-9f69-cb6dace7a1b3](G:\project\docs\pictures\bcbba3da-dc40-49f6-9f69-cb6dace7a1b3.png)

![db379ad3-264c-43f6-b1a1-342b809360f1](G:\project\docs\pictures\db379ad3-264c-43f6-b1a1-342b809360f1.png)

![1063a65c-d347-4ffe-bac1-8da81fe78f51](G:\project\docs\pictures\1063a65c-d347-4ffe-bac1-8da81fe78f51.png)

![86d0d078-bea7-4e4d-943e-9f21ea6ca3e1](G:\project\docs\pictures\86d0d078-bea7-4e4d-943e-9f21ea6ca3e1.png)

![b4c43a48-f5b9-411a-a8ad-298ddd74add8](G:\project\docs\pictures\b4c43a48-f5b9-411a-a8ad-298ddd74add8.png)

![8fa1bb0e-333f-4d8d-ba05-68d468ac111d](G:\project\docs\pictures\8fa1bb0e-333f-4d8d-ba05-68d468ac111d.png)

![b3c511c0-87c5-4655-b0ca-3ea93c299b99](G:\project\docs\pictures\b3c511c0-87c5-4655-b0ca-3ea93c299b99.png)

![68924da6-8318-460d-9b4f-04786b93a9d1](G:\project\docs\pictures\68924da6-8318-460d-9b4f-04786b93a9d1.png)



## 启动方式

### 1. 低代码平台

后端：

```bash
cd G:/project/lowcode-admin-platform/lowcode-admin-server
mvn spring-boot:run
```

前端：

```bash
cd G:/project/lowcode-admin-platform/lowcode-admin-web
npm install
npm run dev
```

### 2. 业务系统

后端：

```bash
cd G:/project/business-system/business-server
mvn spring-boot:run
```

前端：

```bash
cd G:/project/business-system/business-web
npm install
npm run dev
```

## 默认账号

超级管理员平台：

- 用户名：`admin`
- 密码：`admin123`

业务系统管理员：

- 用户名：`admin`
- 密码：`admin123`

## 核心功能

- 超级管理员平台支持应用管理、表设计、字段配置、代码生成、导出到业务系统
- 业务系统支持用户注册登录、内容展示、内容详情、评论、下单、管理员内容维护
- 生成模块可导出到业务系统，并在用户端和管理员端显示

## 相关文档

- 架构设计：`docs/architecture/overall-architecture.md`
- 数据库设计：`docs/database/core-table-design.md`
- 启动说明：`docs/deploy/project-runbook.md`
- 接口摘要：`docs/api/api-summary.md`
