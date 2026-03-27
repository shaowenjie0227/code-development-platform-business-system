package com.example.business.modules.business.controller;

import com.example.business.modules.business.entity.biz_Lwgl;
import com.example.business.modules.business.service.biz_LwglService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/business/biz_lwgl")
public class biz_LwglController {

    private final biz_LwglService biz_LwglService;

    public biz_LwglController(biz_LwglService biz_LwglService) {
        this.biz_LwglService = biz_LwglService;
    }

    @GetMapping("/list")
    public List<biz_Lwgl> list() {
        return biz_LwglService.list();
    }

    @GetMapping("/{id}")
    public biz_Lwgl detail(@PathVariable String id) {
        return biz_LwglService.getById(id);
    }
}
