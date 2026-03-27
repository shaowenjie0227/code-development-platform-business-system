CREATE TABLE biz_nihao (
    nihao varchar(255) NOT NULL COMMENT 'nihao',
    PRIMARY KEY (nihao),
    KEY idx_biz_nihao_nihao (nihao)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='nihao';
