package com.example.business.modules.business.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.business.modules.business.entity.biz_Lwgl;
import com.example.business.modules.business.mapper.biz_LwglMapper;
import com.example.business.modules.business.service.biz_LwglService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class biz_LwglServiceImpl implements biz_LwglService {

    private final biz_LwglMapper biz_LwglMapper;

    public biz_LwglServiceImpl(biz_LwglMapper biz_LwglMapper) {
        this.biz_LwglMapper = biz_LwglMapper;
    }

    @Override
    public List<biz_Lwgl> list() {
        return biz_LwglMapper.selectList(new LambdaQueryWrapper<biz_Lwgl>());
    }

    @Override
    public biz_Lwgl getById(String id) {
        return biz_LwglMapper.selectById(id);
    }
}
