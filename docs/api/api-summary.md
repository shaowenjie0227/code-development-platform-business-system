# API Summary

## 1. Low-Code Platform

Base backend url:

- `http://localhost:8080`

### 1.1 Authentication

- `POST /auth/login`
- `POST /auth/logout`
- `GET /auth/me`

### 1.2 RBAC Basic Query

- `GET /system/admin/list`
- `GET /system/role/list`
- `GET /system/menu/list`
- `GET /system/menu/current`

### 1.3 Low-Code Metadata

- `POST /lowcode/app/create`
- `GET /lowcode/app/list`
- `POST /lowcode/table/create`
- `GET /lowcode/table/list`
- `GET /lowcode/table/detail/{tableId}`
- `POST /lowcode/table/fields/save?tableId=xxx`
- `GET /lowcode/table/fields/{tableId}`

### 1.4 Generator

- `GET /lowcode/generator/preview?tableId=xxx`
- `POST /lowcode/generator/export`
- `POST /lowcode/generator/publish`
- `GET /lowcode/generator/publish-record/list`

## 2. Business System

Base backend url:

- `http://localhost:8081`

### 2.1 User Authentication

- `POST /auth/user/register`
- `POST /auth/user/login`
- `POST /auth/user/logout`
- `GET /auth/user/me`

### 2.2 Admin Authentication

- `POST /auth/admin/login`
- `POST /auth/admin/logout`
- `GET /auth/admin/me`

### 2.3 Feature Management Business

- user side:
  - `GET /business/user/feature/list`
- admin side:
  - `GET /business/admin/feature/list`
  - `POST /business/admin/feature/save`
