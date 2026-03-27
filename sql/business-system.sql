CREATE DATABASE IF NOT EXISTS business_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE business_system;

CREATE TABLE IF NOT EXISTS biz_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL,
    password VARCHAR(255) NOT NULL,
    nick_name VARCHAR(64) NOT NULL,
    real_name VARCHAR(64) DEFAULT NULL,
    phone VARCHAR(20) DEFAULT NULL,
    email VARCHAR(128) DEFAULT NULL,
    gender TINYINT DEFAULT NULL,
    avatar VARCHAR(255) DEFAULT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    register_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_login_time DATETIME DEFAULT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_biz_user_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务用户表';

CREATE TABLE IF NOT EXISTS biz_admin (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(64) NOT NULL,
    password VARCHAR(255) NOT NULL,
    real_name VARCHAR(64) NOT NULL,
    phone VARCHAR(20) DEFAULT NULL,
    email VARCHAR(128) DEFAULT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    last_login_time DATETIME DEFAULT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_biz_admin_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务管理员表';

CREATE TABLE IF NOT EXISTS biz_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_code VARCHAR(64) NOT NULL,
    role_name VARCHAR(64) NOT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    remark VARCHAR(255) DEFAULT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_biz_role_code (role_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务角色表';

CREATE TABLE IF NOT EXISTS biz_admin_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    admin_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    UNIQUE KEY uk_biz_admin_role (admin_id, role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='业务管理员角色关联表';

CREATE TABLE IF NOT EXISTS biz_audit_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    business_type VARCHAR(64) NOT NULL,
    business_id BIGINT NOT NULL,
    applicant_id BIGINT NOT NULL,
    audit_admin_id BIGINT DEFAULT NULL,
    audit_status TINYINT NOT NULL DEFAULT 0,
    audit_remark VARCHAR(255) DEFAULT NULL,
    audit_time DATETIME DEFAULT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_biz_audit_business (business_type, business_id),
    KEY idx_biz_audit_applicant (applicant_id),
    KEY idx_biz_audit_status (audit_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审核记录表';

CREATE TABLE IF NOT EXISTS biz_leave_apply (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    leave_type VARCHAR(32) NOT NULL,
    start_time DATETIME NOT NULL,
    end_time DATETIME NOT NULL,
    reason VARCHAR(500) NOT NULL,
    audit_status TINYINT NOT NULL DEFAULT 0,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_biz_leave_user_id (user_id),
    KEY idx_biz_leave_audit_status (audit_status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='示例业务表-请假申请';

CREATE TABLE IF NOT EXISTS biz_feature_item (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(128) NOT NULL,
    summary VARCHAR(255) DEFAULT NULL,
    content TEXT DEFAULT NULL,
    cover_image VARCHAR(255) DEFAULT NULL,
    price DECIMAL(10,2) DEFAULT NULL,
    status TINYINT NOT NULL DEFAULT 1,
    sort_no INT NOT NULL DEFAULT 0,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_biz_feature_status (status),
    KEY idx_biz_feature_sort_no (sort_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='功能项管理表';

CREATE TABLE IF NOT EXISTS biz_feature_comment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    feature_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    content VARCHAR(500) NOT NULL,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    KEY idx_biz_feature_comment_feature_id (feature_id),
    KEY idx_biz_feature_comment_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='功能项评论表';

CREATE TABLE IF NOT EXISTS biz_feature_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    feature_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    order_no VARCHAR(64) NOT NULL,
    quantity INT NOT NULL DEFAULT 1,
    amount DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    contact_name VARCHAR(64) NOT NULL,
    contact_phone VARCHAR(32) NOT NULL,
    remark VARCHAR(255) DEFAULT NULL,
    order_status TINYINT NOT NULL DEFAULT 0,
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT NOT NULL DEFAULT 0,
    UNIQUE KEY uk_biz_feature_order_no (order_no),
    KEY idx_biz_feature_order_feature_id (feature_id),
    KEY idx_biz_feature_order_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='功能项订单表';

INSERT INTO biz_admin (id, username, password, real_name, phone, email, status, deleted)
SELECT 1, 'admin', '$2a$10$lhhdnSE1QTn7P7HEpqkyB.aUDLvKzFCisE/6nfBumAK3GWda3y3/S', '业务管理员', '13900000000', 'bizadmin@example.com', 1, 0
WHERE NOT EXISTS (SELECT 1 FROM biz_admin WHERE username = 'admin');

INSERT INTO biz_role (id, role_code, role_name, status, remark, deleted)
SELECT 1, 'BIZ_ADMIN', '业务管理员', 1, '系统内置业务管理员角色', 0
WHERE NOT EXISTS (SELECT 1 FROM biz_role WHERE role_code = 'BIZ_ADMIN');

INSERT INTO biz_admin_role (id, admin_id, role_id)
SELECT 1, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM biz_admin_role WHERE admin_id = 1 AND role_id = 1);

INSERT INTO biz_feature_item (id, title, summary, content, cover_image, price, status, sort_no, deleted)
SELECT 1, '首页内容', '这是业务系统默认展示内容', '该内容由管理员维护，用户可进入详情页查看内容、发表评论或提交订单。', '', 99.00, 1, 1, 0
WHERE NOT EXISTS (SELECT 1 FROM biz_feature_item WHERE id = 1);
