package com.example.business.modules.business.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("biz_feature_order")
public class BizFeatureOrder {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long featureId;
    private Long userId;
    private String orderNo;
    private Integer quantity;
    private BigDecimal amount;
    private String contactName;
    private String contactPhone;
    private String remark;
    private Integer orderStatus;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
