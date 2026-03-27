package com.example.business.modules.business.service;

import com.example.business.modules.business.entity.biz_Lwgl;

import java.util.List;

public interface biz_LwglService {

    List<biz_Lwgl> list();

    biz_Lwgl getById(String id);
}
