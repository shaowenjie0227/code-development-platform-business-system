CREATE DATABASE IF NOT EXISTS lowcode_engine DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE lowcode_engine;

CREATE TABLE IF NOT EXISTS sys_admin (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL,
    password VARCHAR(255) NOT NULL,
    real_name VARCHAR(64) NOT NULL,
    phone VARCHAR(20) DEFAULT NULL,
    email VARCHAR(128) DEFAULT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    last_login_time DATETIME DEFAULT NULL,
    create_by BIGINT DEFAULT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_by BIGINT DEFAULT NULL,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_sys_admin_username (username),
    KEY idx_sys_admin_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_code VARCHAR(64) NOT NULL,
    role_name VARCHAR(64) NOT NULL,
    remark VARCHAR(255) DEFAULT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_sys_role_code (role_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

CREATE TABLE IF NOT EXISTS sys_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    parent_id BIGINT NOT NULL DEFAULT 0,
    menu_name VARCHAR(64) NOT NULL,
    menu_type TINYINT NOT NULL,
    route_path VARCHAR(128) DEFAULT NULL,
    component_path VARCHAR(255) DEFAULT NULL,
    permission_code VARCHAR(128) DEFAULT NULL,
    icon VARCHAR(64) DEFAULT NULL,
    sort_no INT NOT NULL DEFAULT 0,
    visible TINYINT NOT NULL DEFAULT 1,
    status TINYINT NOT NULL DEFAULT 1,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单表';

CREATE TABLE IF NOT EXISTS sys_admin_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    admin_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    UNIQUE KEY uk_sys_admin_role (admin_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员角色关联表';

CREATE TABLE IF NOT EXISTS sys_role_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_id BIGINT NOT NULL,
    menu_id BIGINT NOT NULL,
    UNIQUE KEY uk_sys_role_menu (role_id, menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';

CREATE TABLE IF NOT EXISTS lc_app (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    app_code VARCHAR(64) NOT NULL,
    app_name VARCHAR(128) NOT NULL,
    package_base VARCHAR(255) NOT NULL,
    module_name VARCHAR(64) NOT NULL,
    table_prefix VARCHAR(32) DEFAULT NULL,
    author VARCHAR(64) DEFAULT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    remark VARCHAR(255) DEFAULT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_lc_app_code (app_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='低代码应用定义表';

CREATE TABLE IF NOT EXISTS lc_table (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    app_id BIGINT NOT NULL,
    table_name VARCHAR(64) NOT NULL,
    table_comment VARCHAR(128) NOT NULL,
    class_name VARCHAR(64) NOT NULL,
    business_name VARCHAR(64) NOT NULL,
    function_name VARCHAR(64) NOT NULL,
    gen_mode TINYINT NOT NULL DEFAULT 1,
    tpl_category VARCHAR(32) NOT NULL DEFAULT 'single',
    has_audit TINYINT NOT NULL DEFAULT 0,
    status TINYINT NOT NULL DEFAULT 1,
    remark VARCHAR(255) DEFAULT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_lc_table_name (table_name),
    KEY idx_lc_table_app_id (app_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务表元数据表';

CREATE TABLE IF NOT EXISTS lc_field (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    table_id BIGINT NOT NULL,
    column_name VARCHAR(64) NOT NULL,
    column_comment VARCHAR(128) NOT NULL,
    db_type VARCHAR(32) NOT NULL,
    java_type VARCHAR(64) NOT NULL,
    ts_type VARCHAR(64) NOT NULL,
    column_length INT DEFAULT NULL,
    column_scale INT DEFAULT NULL,
    is_pk TINYINT NOT NULL DEFAULT 0,
    is_required TINYINT NOT NULL DEFAULT 0,
    is_unique TINYINT NOT NULL DEFAULT 0,
    is_insert TINYINT NOT NULL DEFAULT 1,
    is_edit TINYINT NOT NULL DEFAULT 1,
    is_list TINYINT NOT NULL DEFAULT 1,
    is_query TINYINT NOT NULL DEFAULT 0,
    query_type VARCHAR(32) DEFAULT NULL,
    html_type VARCHAR(32) NOT NULL DEFAULT 'input',
    dict_type VARCHAR(64) DEFAULT NULL,
    sort_no INT NOT NULL DEFAULT 0,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_lc_field_table_column (table_id, column_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='字段元数据表';

CREATE TABLE IF NOT EXISTS lc_gen_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    table_id BIGINT NOT NULL,
    backend_path VARCHAR(255) NOT NULL,
    frontend_path VARCHAR(255) NOT NULL,
    options_json TEXT DEFAULT NULL,
    overwrite_flag TINYINT NOT NULL DEFAULT 0,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='代码生成配置表';

CREATE TABLE IF NOT EXISTS lc_template (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    template_code VARCHAR(64) NOT NULL,
    template_name VARCHAR(128) NOT NULL,
    template_type VARCHAR(32) NOT NULL,
    file_name VARCHAR(128) NOT NULL,
    file_path_rule VARCHAR(255) NOT NULL,
    content LONGTEXT NOT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_lc_template_code (template_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='代码模板表';

CREATE TABLE IF NOT EXISTS lc_publish_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    table_id BIGINT NOT NULL,
    publish_version VARCHAR(64) NOT NULL,
    artifact_type VARCHAR(32) NOT NULL,
    target_system VARCHAR(32) NOT NULL DEFAULT 'business-system',
    publish_status TINYINT NOT NULL DEFAULT 1,
    artifact_path VARCHAR(255) DEFAULT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='发布记录表';

INSERT INTO sys_admin (id, username, password, real_name, phone, email, status, deleted)
SELECT 1, 'admin', '$2a$10$lhhdnSE1QTn7P7HEpqkyB.aUDLvKzFCisE/6nfBumAK3GWda3y3/S', '超级管理员', '13800000000', 'admin@example.com', 1, 0
WHERE NOT EXISTS (SELECT 1 FROM sys_admin WHERE username = 'admin');

INSERT INTO sys_role (id, role_code, role_name, remark, status, deleted)
SELECT 1, 'SUPER_ADMIN', '超级管理员', '系统内置超级管理员角色', 1, 0
WHERE NOT EXISTS (SELECT 1 FROM sys_role WHERE role_code = 'SUPER_ADMIN');

INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, route_path, component_path, permission_code, icon, sort_no, visible, status, deleted)
SELECT 1, 0, '系统管理', 1, '/system', NULL, NULL, 'Setting', 1, 1, 1, 0
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE id = 1);

INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, route_path, component_path, permission_code, icon, sort_no, visible, status, deleted)
SELECT 2, 1, '管理员管理', 2, '/system/admin', 'views/system/admin/index.vue', 'system:admin:list', 'User', 1, 1, 1, 0
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE id = 2);

INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, route_path, component_path, permission_code, icon, sort_no, visible, status, deleted)
SELECT 3, 1, '角色管理', 2, '/system/role', 'views/system/role/index.vue', 'system:role:list', 'Avatar', 2, 1, 1, 0
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE id = 3);

INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, route_path, component_path, permission_code, icon, sort_no, visible, status, deleted)
SELECT 4, 0, '低代码引擎', 1, '/lowcode', NULL, NULL, 'Grid', 2, 1, 1, 0
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE id = 4);

INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, route_path, component_path, permission_code, icon, sort_no, visible, status, deleted)
SELECT 5, 4, '表设计', 2, '/lowcode/table', 'views/lowcode/table/index.vue', 'lowcode:table:list', 'Tickets', 1, 1, 1, 0
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE id = 5);

INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, route_path, component_path, permission_code, icon, sort_no, visible, status, deleted)
SELECT 6, 4, '代码生成', 2, '/lowcode/generator', 'views/lowcode/generator/index.vue', 'lowcode:generator:list', 'Monitor', 2, 1, 1, 0
WHERE NOT EXISTS (SELECT 1 FROM sys_menu WHERE id = 6);

INSERT INTO sys_admin_role (id, admin_id, role_id)
SELECT 1, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM sys_admin_role WHERE admin_id = 1 AND role_id = 1);

INSERT INTO sys_role_menu (id, role_id, menu_id)
SELECT 1, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM sys_role_menu WHERE role_id = 1 AND menu_id = 1);

INSERT INTO sys_role_menu (id, role_id, menu_id)
SELECT 2, 1, 2
WHERE NOT EXISTS (SELECT 1 FROM sys_role_menu WHERE role_id = 1 AND menu_id = 2);

INSERT INTO sys_role_menu (id, role_id, menu_id)
SELECT 3, 1, 3
WHERE NOT EXISTS (SELECT 1 FROM sys_role_menu WHERE role_id = 1 AND menu_id = 3);

INSERT INTO sys_role_menu (id, role_id, menu_id)
SELECT 4, 1, 4
WHERE NOT EXISTS (SELECT 1 FROM sys_role_menu WHERE role_id = 1 AND menu_id = 4);

INSERT INTO sys_role_menu (id, role_id, menu_id)
SELECT 5, 1, 5
WHERE NOT EXISTS (SELECT 1 FROM sys_role_menu WHERE role_id = 1 AND menu_id = 5);

INSERT INTO sys_role_menu (id, role_id, menu_id)
SELECT 6, 1, 6
WHERE NOT EXISTS (SELECT 1 FROM sys_role_menu WHERE role_id = 1 AND menu_id = 6);
