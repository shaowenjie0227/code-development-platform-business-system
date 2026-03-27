# Overall Architecture Design

## 1. Project Positioning

The graduation project consists of two independent systems, and each system owns its own database and can run independently.

### 1.1 Low-Code Admin Platform

- Tech stack: Spring Boot + Vue 3 + MyBatis-Plus + Redis
- Core responsibilities:
  - visual table design
  - field metadata configuration
  - code generation
  - administrator RBAC
  - independent deployment and operation with its own database

### 1.2 Business System

- Tech stack: Spring Boot + Vue 3 + Redis
- Core responsibilities:
  - user registration and login
  - business operation handling
  - business admin data review and management
  - independent deployment and operation with its own database

## 1.3 Independence Principle

To satisfy the new requirement, the architecture follows these rules:

1. `lowcode-admin-platform` uses the `lowcode_engine` database only
2. `business-system` uses the `business_system` database only
3. the business system does not depend on the low-code platform at runtime
4. the low-code platform outputs SQL and source code artifacts, then the business system imports and runs them independently
5. either system can start, stop, deploy, and maintain without the other one being online

## 2. Top-Level Directory

```text
G:/project
├── docs/
│   ├── architecture/
│   ├── database/
│   ├── api/
│   ├── deploy/
│   └── thesis-material/
├── sql/
│   ├── lowcode-engine.sql
│   ├── business-system.sql
│   └── upgrade/
├── templates/
│   ├── backend/
│   ├── frontend-admin/
│   ├── frontend-user/
│   └── common/
├── lowcode-admin-platform/
│   ├── lowcode-admin-server/
│   └── lowcode-admin-web/
└── business-system/
    ├── business-server/
    └── business-web/
```

## 3. Technical Architecture

## 3.1 Backend Architecture

- Framework: Spring Boot 3.x
- ORM: MyBatis-Plus
- Database: MySQL 8.x
- Cache: Redis
- Authentication: JWT + Redis
- API style: RESTful
- Documentation: SpringDoc OpenAPI / Knife4j

Recommended backend layering:

- `controller`: request entry and parameter validation
- `service`: business orchestration
- `mapper`: data persistence
- `entity`: database entities
- `dto/vo`: transfer objects and page objects
- `common`: shared result wrapper, exception handling, constants, utilities
- `security`: JWT parsing, login interceptor/filter, current user context

Deployment mode:

- `lowcode-admin-server` connects only to `lowcode_engine`
- `business-server` connects only to `business_system`
- cross-system collaboration happens through generated files, SQL scripts, and optional package export, not direct table sharing

## 3.2 Frontend Architecture

- Framework: Vue 3 + Vite + TypeScript
- UI: Element Plus
- State management: Pinia
- Routing: Vue Router
- HTTP client: Axios

Recommended frontend structure:

- `api`: request encapsulation
- `views`: pages
- `components`: reusable components
- `layout`: system layout
- `router`: dynamic/static routes
- `store`: user token and permission state
- `utils`: token, request, permission utilities

## 3.3 Authentication Design

Unified design pattern for both systems:

1. user submits account and password
2. backend validates credentials
3. backend generates JWT
4. backend stores session/token relation in Redis
5. frontend stores token and sends it in request header
6. backend validates JWT and Redis session on every protected request

Benefits:

- stateless token with controllable session invalidation
- easy logout and forced online user kick-out
- suitable for admin platform and business system reuse

Implementation note:

- both systems use the same technical scheme, but maintain their own JWT configuration, Redis key namespace, and user tables

## 3.4 Permission Design

Low-code admin platform:

- admin user
- role
- menu
- button permission

Business system:

- normal user
- business admin
- page-level and interface-level access control

## 4. Core Modules

## 4.1 Low-Code Admin Platform Modules

- `auth`: admin login/logout/current user
- `system-user`: admin user management
- `system-role`: role and permission allocation
- `system-menu`: menu and route management
- `metadata-table`: logical/physical table design
- `metadata-field`: field metadata and form/list configuration
- `generator`: template-based code generation
- `template`: code template management
- `operation-log`: operation audit log

## 4.2 Business System Modules

- `auth`: registration, login, logout
- `user-center`: profile and account data
- `business`: generated CRUD business module
- `audit`: business review flow
- `admin`: business-side management pages

## 4.3 Cross-System Collaboration Boundary

The low-code platform and business system collaborate in offline or semi-offline mode:

1. define metadata in the low-code platform
2. generate SQL scripts and source code
3. import generated SQL into `business_system`
4. copy or publish generated backend/frontend code into the business system project
5. run the business system independently

This design ensures clean boundaries and is easier to demonstrate in a graduation defense.

## 5. Code Generation Strategy

The low-code platform stores metadata and generates:

- database create table SQL
- backend entity, mapper, service, controller
- Vue 3 list page
- Vue 3 form page
- Vue 3 detail page
- route and API request files

Generated output should be grouped by deployment target:

- `sql/` output for `business_system`
- backend Java code for `business-server`
- frontend Vue code for `business-web`
- optional zip package for one-click export

Template engine recommendation:

- FreeMarker

Template categories:

- backend templates
- admin frontend templates
- user frontend templates
- common fragments

## 6. Suggested Iteration Sequence

1. project skeleton initialization
2. common auth infrastructure
3. RBAC module
4. metadata table and field management
5. generator templates and export capability
6. generated business CRUD module
7. user registration/login and review flow
8. deployment, documentation, and defense materials
