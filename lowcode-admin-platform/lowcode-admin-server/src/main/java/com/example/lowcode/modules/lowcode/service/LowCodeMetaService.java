package com.example.lowcode.modules.lowcode.service;

import com.example.lowcode.modules.lowcode.dto.LcAppCreateRequest;
import com.example.lowcode.modules.lowcode.dto.LcFieldSaveRequest;
import com.example.lowcode.modules.lowcode.dto.LcTableCreateRequest;
import com.example.lowcode.modules.lowcode.vo.LcAppVO;
import com.example.lowcode.modules.lowcode.vo.LcFieldVO;
import com.example.lowcode.modules.lowcode.vo.LcTableVO;

import java.util.List;

public interface LowCodeMetaService {

    Long createApp(LcAppCreateRequest request);

    List<LcAppVO> listApps();

    Long createTable(LcTableCreateRequest request);

    List<LcTableVO> listTables();

    LcTableVO getTableDetail(Long tableId);

    void saveFields(Long tableId, List<LcFieldSaveRequest> fields);

    List<LcFieldVO> listFieldsByTableId(Long tableId);
}
