package com.example.business.modules.business.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("biz_lwgl")
public class biz_Lwgl {

    @TableId(type = IdType.AUTO)
    private String id;
    private String name;
    private String luwenname;
    private String lunwenupload;
    private String luwencontent;
}
