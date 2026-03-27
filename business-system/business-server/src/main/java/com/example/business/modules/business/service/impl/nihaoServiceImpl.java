package com.example.business.modules.business.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.business.modules.business.entity.nihao;
import com.example.business.modules.business.mapper.nihaoMapper;
import com.example.business.modules.business.service.nihaoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class nihaoServiceImpl implements nihaoService {

    private final nihaoMapper nihaoMapper;

    public nihaoServiceImpl(nihaoMapper nihaoMapper) {
        this.nihaoMapper = nihaoMapper;
    }

    @Override
    public List<nihao> list() {
        return nihaoMapper.selectList(new LambdaQueryWrapper<nihao>());
    }

    @Override
    public nihao getById(String nihao) {
        return nihaoMapper.selectById(nihao);
    }
}
