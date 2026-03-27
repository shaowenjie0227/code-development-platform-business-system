# Local Start Guide

## 1. Runtime Environment

Current verified local environment:

- JDK 8
- Maven 3.9+
- Node.js 18+
- MySQL 8.x
- Redis 6.x or above

## 2. Database Initialization

Create and initialize the low-code platform database:

1. execute [lowcode-engine.sql](/G:/project/sql/lowcode-engine.sql)
2. create database `lowcode_engine`
3. import all tables and seed data

Default super admin account after first import:

- username: `admin`
- password: `admin123`

If you already imported an older version of the SQL and cannot log in, run:

```sql
USE lowcode_engine;

UPDATE sys_admin
SET password = '$2a$10$lhhdnSE1QTn7P7HEpqkyB.aUDLvKzFCisE/6nfBumAK3GWda3y3/S'
WHERE username = 'admin';
```

## 3. Backend Startup

Backend project path:

- [lowcode-admin-server](/G:/project/lowcode-admin-platform/lowcode-admin-server)

Configuration file:

- [application-dev.yml](/G:/project/lowcode-admin-platform/lowcode-admin-server/src/main/resources/application-dev.yml)

Default local configuration:

- MySQL: `localhost:3306/lowcode_engine`
- Redis: `localhost:6379`

Start command:

```bash
mvn spring-boot:run
```

After startup:

- backend base url: `http://localhost:8080`
- swagger ui: `http://localhost:8080/swagger-ui.html`

## 4. Frontend Startup

Frontend project path:

- [lowcode-admin-web](/G:/project/lowcode-admin-platform/lowcode-admin-web)

Install dependencies:

```bash
npm install
```

Start development server:

```bash
npm run dev
```

After startup:

- frontend url: `http://localhost:3000`

The Vite proxy forwards `/api` to `http://localhost:8080`.

## 5. Verified Main Flow

After backend and frontend are both started, the following flow is available:

1. admin login
2. app creation
3. table design
4. field configuration
5. SQL / Java / Vue preview
6. publish record creation
