# Database Design V1

## 1. Database Splitting Strategy

Use two completely independent databases:

1. `lowcode_engine`
   Stores administrator accounts, RBAC, metadata definitions, generator configuration.
2. `business_system`
   Stores end users, generated business tables, and review records.

This design makes responsibilities clear and satisfies the requirement that both modules can run independently.

## 1.1 Independence Rules

1. the low-code platform only reads and writes `lowcode_engine`
2. the business system only reads and writes `business_system`
3. no cross-database join is allowed in business runtime
4. table definitions are transferred by generated SQL and code artifacts
5. if the low-code platform is offline, the business system must still run normally

## 1.2 Database Ownership

- `lowcode_engine`: owned by the super administrator platform
- `business_system`: owned by the generated business system

## 2. lowcode_engine Core Tables

### 2.1 Authentication and RBAC

- `sys_admin`
  - admin account table
- `sys_role`
  - role table
- `sys_menu`
  - menu/resource table
- `sys_admin_role`
  - admin-role relation
- `sys_role_menu`
  - role-menu relation

### 2.2 Low-Code Metadata

- `lc_app`
  - application/project definition
- `lc_table`
  - business table metadata
- `lc_field`
  - field metadata
- `lc_gen_config`
  - generation strategy and package config
- `lc_template`
  - template metadata
- `lc_publish_record`
  - generated artifact publish/export record

### 2.3 Logging

- `sys_operation_log`
  - operation log
- `sys_login_log`
  - login log

## 3. business_system Core Tables

### 3.1 Authentication and User Center

- `biz_user`
  - end user table
- `biz_user_token_log`
  - optional login/token trace

### 3.2 Management Tables

- `biz_admin`
  - business admin account
- `biz_role`
  - business-side role table
- `biz_admin_role`
  - business admin-role relation
- `biz_audit_record`
  - review record

### 3.3 Generated Business Tables

- example: `biz_leave_apply`
  - leave application table
- example: `biz_notice`
  - business announcement table

Generated business tables are created from low-code metadata, but after generation they live entirely inside `business_system`.

## 4. Key Field Design Recommendations

Common standard fields for all business and system tables:

- `id` bigint primary key
- `create_by` bigint
- `create_time` datetime
- `update_by` bigint
- `update_time` datetime
- `deleted` tinyint

Recommended business status fields when needed:

- `status`
- `audit_status`
- `remark`

## 5. Table Relationship Overview

### 5.1 Low-Code Platform

- `sys_admin` many-to-many `sys_role` through `sys_admin_role`
- `sys_role` many-to-many `sys_menu` through `sys_role_menu`
- `lc_app` one-to-many `lc_table`
- `lc_table` one-to-many `lc_field`
- `lc_table` one-to-one or one-to-many `lc_gen_config`

### 5.2 Business System

- `biz_user` one-to-many generated business data
- generated business data one-to-many `biz_audit_record`
- `biz_admin` processes `biz_audit_record`
- `biz_admin` many-to-many `biz_role` through `biz_admin_role`

## 5.3 Cross-Database Relationship Rule

There is no runtime foreign key between `lowcode_engine` and `business_system`.

The only relationship is conceptual:

- `lowcode_engine.lc_table` and `lowcode_engine.lc_field` define metadata
- generated SQL creates actual tables in `business_system`
- generated code is then deployed with the business system

## 6. Next-Step Detailed Design

The next document should refine:

1. exact fields for each core table
2. indexes and unique constraints
3. enum design
4. sample generated table definition
