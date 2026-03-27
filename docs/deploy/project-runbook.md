# Project Runbook

## 1. Project Composition

This graduation project contains two fully independent systems:

1. `lowcode-admin-platform`
   - low-code metadata management platform
   - database: `lowcode_engine`
2. `business-system`
   - generated business system
   - database: `business_system`

Both systems:

- run independently
- use separate databases
- use separate Redis key namespaces
- can be deployed and demonstrated separately

## 2. Directory Mapping

- low-code platform backend:
  - [lowcode-admin-server](/G:/project/lowcode-admin-platform/lowcode-admin-server)
- low-code platform frontend:
  - [lowcode-admin-web](/G:/project/lowcode-admin-platform/lowcode-admin-web)
- business system backend:
  - [business-server](/G:/project/business-system/business-server)
- business system frontend:
  - [business-web](/G:/project/business-system/business-web)
- database scripts:
  - [lowcode-engine.sql](/G:/project/sql/lowcode-engine.sql)
  - [business-system.sql](/G:/project/sql/business-system.sql)

## 3. Environment Requirements

- JDK 8
- Maven 3.9+
- Node.js 18+
- MySQL 8.x
- Redis 6.x+

## 4. Database Initialization

### 4.1 Low-Code Platform Database

1. create database `lowcode_engine`
2. execute [lowcode-engine.sql](/G:/project/sql/lowcode-engine.sql)

Default account:

- username: `admin`
- password: `admin123`

### 4.2 Business System Database

1. create database `business_system`
2. execute [business-system.sql](/G:/project/sql/business-system.sql)

Default business admin account:

- username: `admin`
- password: `admin123`

## 5. Startup Order

Recommended startup order:

1. start MySQL
2. start Redis
3. start `lowcode-admin-server`
4. start `lowcode-admin-web`
5. start `business-server`
6. start `business-web`

## 6. Startup Commands

### 6.1 Low-Code Platform Backend

Path:

- [lowcode-admin-server](/G:/project/lowcode-admin-platform/lowcode-admin-server)

Command:

```bash
mvn spring-boot:run
```

Access:

- backend: `http://localhost:8080`
- swagger: `http://localhost:8080/swagger-ui.html`

### 6.2 Low-Code Platform Frontend

Path:

- [lowcode-admin-web](/G:/project/lowcode-admin-platform/lowcode-admin-web)

Command:

```bash
npm install
npm run dev
```

Access:

- frontend: `http://localhost:3000`

### 6.3 Business System Backend

Path:

- [business-server](/G:/project/business-system/business-server)

Command:

```bash
mvn spring-boot:run
```

Access:

- backend: `http://localhost:8081`
- swagger: `http://localhost:8081/swagger-ui.html`

### 6.4 Business System Frontend

Path:

- [business-web](/G:/project/business-system/business-web)

Command:

```bash
npm install
npm run dev
```

Access:

- frontend: `http://localhost:3001`

## 7. Main Demonstration Chain

### 7.1 Low-Code Platform Demo

1. log in to low-code platform with `admin / admin123`
2. create an app in `应用管理`
3. create a table in `表设计`
4. configure fields for the table
5. open `代码生成`
6. preview SQL, Java backend files, and Vue frontend files
7. click export to write generated files into the business system project
8. view publish/export records

### 7.2 Business System Demo

1. open user frontend
2. register a user account
3. login as user
4. enter the user feature center and view published function items
5. open admin frontend
6. login with `admin / admin123`
7. maintain function items in the admin panel
8. verify the user frontend shows the updated function items

## 8. Export Result Path

Generated business artifacts are exported to:

- backend project:
  - `G:/project/business-system/business-server`
- frontend project:
  - `G:/project/business-system/business-web`
- sql output:
  - `G:/project/business-system/sql/generated`

## 9. Verification Status

Verified commands:

- low-code backend compile:
  - `mvn -q -DskipTests compile`
- low-code frontend build:
  - `npm run build`
- business backend compile:
  - `mvn -q -DskipTests compile`
- business frontend build:
  - `npm run build`
