package com.example.lowcode.modules.generator.service;

import com.example.lowcode.modules.generator.vo.GeneratorPreviewVO;
import com.example.lowcode.modules.generator.vo.ExportResultVO;
import com.example.lowcode.modules.generator.vo.PublishRecordVO;

import java.util.List;

public interface CodeGeneratorService {

    GeneratorPreviewVO preview(Long tableId);

    ExportResultVO exportToBusinessSystem(Long tableId);

    PublishRecordVO publish(Long tableId, String artifactType);

    List<PublishRecordVO> listPublishRecords(Long tableId);
}
