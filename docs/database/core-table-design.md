# Core Table Design

## 1. Design Goal

This document refines the core tables for the two independent databases:

- `lowcode_engine`
- `business_system`

The focus is to ensure:

1. independent deployment
2. clear ownership
3. support for code generation
4. enterprise-style common fields

## 2. lowcode_engine Core Tables

## 2.1 `sys_admin`

Administrator account table.

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| username | varchar(64) | unique, not null | login account |
| password | varchar(255) | not null | encrypted password |
| real_name | varchar(64) | not null | admin name |
| phone | varchar(20) | null | phone |
| email | varchar(128) | null | email |
| status | tinyint | not null | 1 enabled, 0 disabled |
| last_login_time | datetime | null | last login time |
| create_by | bigint | null | creator |
| create_time | datetime | not null | create time |
| update_by | bigint | null | updater |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete flag |

Indexes:

- unique index on `username`
- index on `status`

## 2.2 `sys_role`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| role_code | varchar(64) | unique, not null | role code |
| role_name | varchar(64) | not null | role name |
| remark | varchar(255) | null | remark |
| status | tinyint | not null | status |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

## 2.3 `sys_menu`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| parent_id | bigint | not null | parent menu id |
| menu_name | varchar(64) | not null | menu name |
| menu_type | tinyint | not null | directory/menu/button |
| route_path | varchar(128) | null | frontend route |
| component_path | varchar(255) | null | component path |
| permission_code | varchar(128) | null | permission identifier |
| icon | varchar(64) | null | icon |
| sort_no | int | not null | sort |
| visible | tinyint | not null | whether visible |
| status | tinyint | not null | status |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

## 2.4 `sys_admin_role`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| admin_id | bigint | not null | admin id |
| role_id | bigint | not null | role id |

Indexes:

- unique index on `(admin_id, role_id)`

## 2.5 `sys_role_menu`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| role_id | bigint | not null | role id |
| menu_id | bigint | not null | menu id |

Indexes:

- unique index on `(role_id, menu_id)`

## 2.6 `lc_app`

Low-code application definition.

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| app_code | varchar(64) | unique, not null | application code |
| app_name | varchar(128) | not null | application name |
| package_base | varchar(255) | not null | backend base package |
| module_name | varchar(64) | not null | module name |
| table_prefix | varchar(32) | null | generated table prefix |
| author | varchar(64) | null | author |
| status | tinyint | not null | status |
| remark | varchar(255) | null | remark |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

## 2.7 `lc_table`

Business table metadata.

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| app_id | bigint | not null | app id |
| table_name | varchar(64) | unique, not null | physical table name |
| table_comment | varchar(128) | not null | table comment |
| class_name | varchar(64) | not null | generated class name |
| business_name | varchar(64) | not null | business module name |
| function_name | varchar(64) | not null | menu/function name |
| gen_mode | tinyint | not null | zip/local/custom |
| tpl_category | varchar(32) | not null | single/tree/main-sub |
| has_audit | tinyint | not null | audit enabled |
| status | tinyint | not null | status |
| remark | varchar(255) | null | remark |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

Indexes:

- unique index on `table_name`
- index on `app_id`

## 2.8 `lc_field`

Field metadata.

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| table_id | bigint | not null | table id |
| column_name | varchar(64) | not null | physical column name |
| column_comment | varchar(128) | not null | column comment |
| db_type | varchar(32) | not null | database type |
| java_type | varchar(64) | not null | java type |
| ts_type | varchar(64) | not null | typescript type |
| column_length | int | null | length |
| column_scale | int | null | decimal scale |
| is_pk | tinyint | not null | primary key |
| is_required | tinyint | not null | not null flag |
| is_unique | tinyint | not null | unique flag |
| is_insert | tinyint | not null | show in insert form |
| is_edit | tinyint | not null | show in edit form |
| is_list | tinyint | not null | show in list |
| is_query | tinyint | not null | show in query form |
| query_type | varchar(32) | null | equal/like/between |
| html_type | varchar(32) | not null | input/select/date etc |
| dict_type | varchar(64) | null | dictionary type |
| sort_no | int | not null | field order |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

Indexes:

- unique index on `(table_id, column_name)`

## 2.9 `lc_gen_config`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| table_id | bigint | not null | table id |
| backend_path | varchar(255) | not null | backend output path |
| frontend_path | varchar(255) | not null | frontend output path |
| options_json | text | null | generation options |
| overwrite_flag | tinyint | not null | overwrite flag |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |

## 2.10 `lc_template`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| template_code | varchar(64) | unique, not null | template code |
| template_name | varchar(128) | not null | template name |
| template_type | varchar(32) | not null | backend/frontend/sql |
| file_name | varchar(128) | not null | output file name |
| file_path_rule | varchar(255) | not null | output path rule |
| content | longtext | not null | template content |
| status | tinyint | not null | enabled/disabled |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |

## 2.11 `lc_publish_record`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| table_id | bigint | not null | table id |
| publish_version | varchar(64) | not null | version |
| artifact_type | varchar(32) | not null | zip/sql/source |
| target_system | varchar(32) | not null | business-system |
| publish_status | tinyint | not null | status |
| artifact_path | varchar(255) | null | package path |
| create_time | datetime | not null | create time |

## 3. business_system Core Tables

## 3.1 `biz_user`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| username | varchar(64) | unique, not null | login username |
| password | varchar(255) | not null | encrypted password |
| nick_name | varchar(64) | not null | nickname |
| real_name | varchar(64) | null | real name |
| phone | varchar(20) | null | phone |
| email | varchar(128) | null | email |
| gender | tinyint | null | gender |
| avatar | varchar(255) | null | avatar |
| status | tinyint | not null | status |
| register_time | datetime | not null | register time |
| last_login_time | datetime | null | last login |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

## 3.2 `biz_admin`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| username | varchar(64) | unique, not null | login account |
| password | varchar(255) | not null | encrypted password |
| real_name | varchar(64) | not null | admin name |
| phone | varchar(20) | null | phone |
| email | varchar(128) | null | email |
| status | tinyint | not null | status |
| last_login_time | datetime | null | last login |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

## 3.3 `biz_role`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| role_code | varchar(64) | unique, not null | role code |
| role_name | varchar(64) | not null | role name |
| status | tinyint | not null | status |
| remark | varchar(255) | null | remark |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

## 3.4 `biz_admin_role`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| admin_id | bigint | not null | admin id |
| role_id | bigint | not null | role id |

## 3.5 `biz_audit_record`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| business_type | varchar(64) | not null | business type |
| business_id | bigint | not null | business data id |
| applicant_id | bigint | not null | applicant user id |
| audit_admin_id | bigint | null | audit admin id |
| audit_status | tinyint | not null | pending/pass/reject |
| audit_remark | varchar(255) | null | remark |
| audit_time | datetime | null | audit time |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

Indexes:

- index on `(business_type, business_id)`
- index on `applicant_id`
- index on `audit_status`

## 3.6 Example Generated Table: `biz_leave_apply`

| Field | Type | Constraint | Description |
|---|---|---|---|
| id | bigint | PK | primary key |
| user_id | bigint | not null | applicant |
| leave_type | varchar(32) | not null | leave type |
| start_time | datetime | not null | start time |
| end_time | datetime | not null | end time |
| reason | varchar(500) | not null | leave reason |
| audit_status | tinyint | not null | audit status |
| create_time | datetime | not null | create time |
| update_time | datetime | not null | update time |
| deleted | tinyint | not null | logical delete |

## 4. Enum Recommendations

- status: `1 enabled`, `0 disabled`
- deleted: `0 normal`, `1 deleted`
- menu_type: `1 directory`, `2 menu`, `3 button`
- audit_status: `0 pending`, `1 passed`, `2 rejected`
- gen_mode: `1 zip`, `2 custom path`

## 5. Database Independence Summary

`lowcode_engine` and `business_system` are physically and logically independent.

The low-code platform manages metadata and exports artifacts.
The business system imports artifacts and runs on its own database without runtime dependency on the low-code platform.
