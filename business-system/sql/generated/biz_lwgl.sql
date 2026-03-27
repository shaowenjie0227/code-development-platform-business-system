CREATE TABLE biz_lwgl (
    ID varchar(255) NOT NULL COMMENT '自增主键',
    name varchar(255) NOT NULL COMMENT '用户名',
    luwenname varchar(255) NOT NULL COMMENT '论文题目',
    lunwenupload varchar(255) NOT NULL COMMENT '论文附件',
    luwencontent varchar(255) NOT NULL COMMENT '内容',
    PRIMARY KEY (ID),
    KEY idx_biz_lwgl_ID (ID),
    KEY idx_biz_lwgl_name (name),
    KEY idx_biz_lwgl_luwenname (luwenname),
    KEY idx_biz_lwgl_lunwenupload (lunwenupload),
    KEY idx_biz_lwgl_luwencontent (luwencontent)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='论文管理表';
