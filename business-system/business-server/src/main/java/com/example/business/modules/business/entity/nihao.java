package com.example.business.modules.business.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("biz_nihao")
public class nihao {

    @TableId(type = IdType.AUTO)
    private String nihao;
}
