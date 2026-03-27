package com.example.business.modules.business.service;

import com.example.business.modules.business.entity.nihao;

import java.util.List;

public interface nihaoService {

    List<nihao> list();

    nihao getById(String nihao);
}
