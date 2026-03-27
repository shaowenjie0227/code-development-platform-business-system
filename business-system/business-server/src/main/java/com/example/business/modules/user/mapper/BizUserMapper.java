package com.example.business.modules.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.business.modules.user.entity.BizUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BizUserMapper extends BaseMapper<BizUser> {
}
