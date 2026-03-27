package com.example.lowcode.modules.generator.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GeneratedFileVO {

    private String fileName;
    private String filePath;
    private String content;
}
