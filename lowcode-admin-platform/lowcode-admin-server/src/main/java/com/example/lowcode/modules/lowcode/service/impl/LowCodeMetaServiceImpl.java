package com.example.lowcode.modules.lowcode.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.lowcode.common.constant.CommonConstants;
import com.example.lowcode.common.exception.BusinessException;
import com.example.lowcode.common.result.ResultCode;
import com.example.lowcode.modules.lowcode.dto.LcAppCreateRequest;
import com.example.lowcode.modules.lowcode.dto.LcFieldSaveRequest;
import com.example.lowcode.modules.lowcode.dto.LcTableCreateRequest;
import com.example.lowcode.modules.lowcode.entity.LcApp;
import com.example.lowcode.modules.lowcode.entity.LcField;
import com.example.lowcode.modules.lowcode.entity.LcTable;
import com.example.lowcode.modules.lowcode.mapper.LcAppMapper;
import com.example.lowcode.modules.lowcode.mapper.LcFieldMapper;
import com.example.lowcode.modules.lowcode.mapper.LcTableMapper;
import com.example.lowcode.modules.lowcode.service.LowCodeMetaService;
import com.example.lowcode.modules.lowcode.vo.LcAppVO;
import com.example.lowcode.modules.lowcode.vo.LcFieldVO;
import com.example.lowcode.modules.lowcode.vo.LcTableVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class LowCodeMetaServiceImpl implements LowCodeMetaService {

    private final LcAppMapper lcAppMapper;
    private final LcTableMapper lcTableMapper;
    private final LcFieldMapper lcFieldMapper;

    public LowCodeMetaServiceImpl(LcAppMapper lcAppMapper,
                                  LcTableMapper lcTableMapper,
                                  LcFieldMapper lcFieldMapper) {
        this.lcAppMapper = lcAppMapper;
        this.lcTableMapper = lcTableMapper;
        this.lcFieldMapper = lcFieldMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createApp(LcAppCreateRequest request) {
        LcApp exists = lcAppMapper.selectOne(new LambdaQueryWrapper<LcApp>()
                .eq(LcApp::getAppCode, request.getAppCode())
                .eq(LcApp::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (exists != null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "应用编码已存在");
        }

        LcApp entity = new LcApp();
        BeanUtils.copyProperties(request, entity);
        entity.setStatus(CommonConstants.STATUS_ENABLED);
        entity.setDeleted(CommonConstants.DELETED_NO);
        entity.setCreateTime(LocalDateTime.now());
        entity.setUpdateTime(LocalDateTime.now());
        lcAppMapper.insert(entity);
        return entity.getId();
    }

    @Override
    public List<LcAppVO> listApps() {
        return lcAppMapper.selectList(new LambdaQueryWrapper<LcApp>()
                        .eq(LcApp::getDeleted, CommonConstants.DELETED_NO)
                        .orderByDesc(LcApp::getId))
                .stream()
                .map(this::toAppVO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createTable(LcTableCreateRequest request) {
        validateAppExists(request.getAppId());
        LcTable exists = lcTableMapper.selectOne(new LambdaQueryWrapper<LcTable>()
                .eq(LcTable::getTableName, request.getTableName())
                .eq(LcTable::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (exists != null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "数据表名称已存在");
        }

        LcTable table = new LcTable();
        BeanUtils.copyProperties(request, table);
        table.setStatus(CommonConstants.STATUS_ENABLED);
        table.setDeleted(CommonConstants.DELETED_NO);
        table.setCreateTime(LocalDateTime.now());
        table.setUpdateTime(LocalDateTime.now());
        lcTableMapper.insert(table);

        saveFieldsInternal(table.getId(), request.getFields());
        return table.getId();
    }

    @Override
    public List<LcTableVO> listTables() {
        List<LcApp> apps = lcAppMapper.selectList(new LambdaQueryWrapper<LcApp>()
                .eq(LcApp::getDeleted, CommonConstants.DELETED_NO));
        return lcTableMapper.selectList(new LambdaQueryWrapper<LcTable>()
                        .eq(LcTable::getDeleted, CommonConstants.DELETED_NO)
                        .orderByDesc(LcTable::getId))
                .stream()
                .map(item -> toTableVO(item, apps))
                .collect(Collectors.toList());
    }

    @Override
    public LcTableVO getTableDetail(Long tableId) {
        LcTable table = lcTableMapper.selectOne(new LambdaQueryWrapper<LcTable>()
                .eq(LcTable::getId, tableId)
                .eq(LcTable::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (table == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "数据表不存在");
        }

        List<LcApp> apps = lcAppMapper.selectList(new LambdaQueryWrapper<LcApp>()
                .eq(LcApp::getDeleted, CommonConstants.DELETED_NO));
        LcTableVO vo = toTableVO(table, apps);
        vo.setFields(listFieldsByTableId(tableId));
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveFields(Long tableId, List<LcFieldSaveRequest> fields) {
        validateTableExists(tableId);
        lcFieldMapper.delete(new LambdaQueryWrapper<LcField>()
                .eq(LcField::getTableId, tableId));
        saveFieldsInternal(tableId, fields);
    }

    @Override
    public List<LcFieldVO> listFieldsByTableId(Long tableId) {
        return lcFieldMapper.selectList(new LambdaQueryWrapper<LcField>()
                        .eq(LcField::getTableId, tableId)
                        .eq(LcField::getDeleted, CommonConstants.DELETED_NO)
                        .orderByAsc(LcField::getSortNo)
                        .orderByAsc(LcField::getId))
                .stream()
                .map(this::toFieldVO)
                .collect(Collectors.toList());
    }

    private void saveFieldsInternal(Long tableId, List<LcFieldSaveRequest> fields) {
        LocalDateTime now = LocalDateTime.now();
        boolean hasPk = fields.stream().anyMatch(item -> Objects.equals(item.getIsPk(), 1));
        if (!hasPk) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "至少需要配置一个主键字段");
        }
        for (LcFieldSaveRequest fieldRequest : fields) {
            LcField field = new LcField();
            BeanUtils.copyProperties(fieldRequest, field);
            field.setTableId(tableId);
            field.setDeleted(CommonConstants.DELETED_NO);
            field.setCreateTime(now);
            field.setUpdateTime(now);
            lcFieldMapper.insert(field);
        }

        LcTable table = new LcTable();
        table.setId(tableId);
        table.setUpdateTime(now);
        lcTableMapper.updateById(table);
    }

    private void validateAppExists(Long appId) {
        LcApp app = lcAppMapper.selectOne(new LambdaQueryWrapper<LcApp>()
                .eq(LcApp::getId, appId)
                .eq(LcApp::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (app == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "所属应用不存在");
        }
    }

    private void validateTableExists(Long tableId) {
        LcTable table = lcTableMapper.selectOne(new LambdaQueryWrapper<LcTable>()
                .eq(LcTable::getId, tableId)
                .eq(LcTable::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (table == null) {
            throw new BusinessException(ResultCode.NOT_FOUND, "数据表不存在");
        }
    }

    private LcAppVO toAppVO(LcApp entity) {
        LcAppVO vo = new LcAppVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

    private LcFieldVO toFieldVO(LcField entity) {
        LcFieldVO vo = new LcFieldVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

    private LcTableVO toTableVO(LcTable entity, List<LcApp> apps) {
        LcTableVO vo = new LcTableVO();
        BeanUtils.copyProperties(entity, vo);
        apps.stream()
                .filter(app -> Objects.equals(app.getId(), entity.getAppId()))
                .findFirst()
                .ifPresent(app -> vo.setAppName(app.getAppName()));
        return vo;
    }
}
