package com.example.business.modules.business.controller;

import com.example.business.modules.business.entity.nihao;
import com.example.business.modules.business.service.nihaoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/business/nihao")
public class nihaoController {

    private final nihaoService nihaoService;

    public nihaoController(nihaoService nihaoService) {
        this.nihaoService = nihaoService;
    }

    @GetMapping("/list")
    public List<nihao> list() {
        return nihaoService.list();
    }

    @GetMapping("/{id}")
    public nihao detail(@PathVariable String id) {
        return nihaoService.getById(id);
    }
}
