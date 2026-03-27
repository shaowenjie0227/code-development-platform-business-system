package com.example.lowcode.modules.generator.model;

import com.example.lowcode.modules.lowcode.entity.LcApp;
import com.example.lowcode.modules.lowcode.entity.LcTable;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GeneratorContext {

    private LcApp app;
    private LcTable table;
    private List<GeneratorFieldModel> fields;
    private String packageName;
    private String moduleName;
    private String className;
    private String instanceName;
    private String requestMapping;
    private String author;
}
