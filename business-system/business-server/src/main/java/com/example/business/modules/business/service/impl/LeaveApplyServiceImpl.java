package com.example.business.modules.business.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.business.common.constant.CommonConstants;
import com.example.business.common.exception.BusinessException;
import com.example.business.common.result.ResultCode;
import com.example.business.common.security.LoginContext;
import com.example.business.modules.business.dto.LeaveApplyCreateRequest;
import com.example.business.modules.business.dto.LeaveAuditRequest;
import com.example.business.modules.business.entity.BizAuditRecord;
import com.example.business.modules.business.entity.BizLeaveApply;
import com.example.business.modules.business.mapper.BizAuditRecordMapper;
import com.example.business.modules.business.mapper.BizLeaveApplyMapper;
import com.example.business.modules.business.service.LeaveApplyService;
import com.example.business.modules.business.vo.LeaveApplyVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveApplyServiceImpl implements LeaveApplyService {

    private final BizLeaveApplyMapper bizLeaveApplyMapper;
    private final BizAuditRecordMapper bizAuditRecordMapper;

    public LeaveApplyServiceImpl(BizLeaveApplyMapper bizLeaveApplyMapper, BizAuditRecordMapper bizAuditRecordMapper) {
        this.bizLeaveApplyMapper = bizLeaveApplyMapper;
        this.bizAuditRecordMapper = bizAuditRecordMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createLeaveApply(LeaveApplyCreateRequest request) {
        if (!"USER".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅用户可提交请假申请");
        }
        if (request.getEndTime().isBefore(request.getStartTime())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "结束时间不能早于开始时间");
        }
        LocalDateTime now = LocalDateTime.now();
        BizLeaveApply entity = new BizLeaveApply();
        entity.setUserId(LoginContext.getLoginId());
        entity.setLeaveType(request.getLeaveType());
        entity.setStartTime(request.getStartTime());
        entity.setEndTime(request.getEndTime());
        entity.setReason(request.getReason());
        entity.setAuditStatus(0);
        entity.setCreateTime(now);
        entity.setUpdateTime(now);
        entity.setDeleted(CommonConstants.DELETED_NO);
        bizLeaveApplyMapper.insert(entity);

        BizAuditRecord auditRecord = new BizAuditRecord();
        auditRecord.setBusinessType("LEAVE_APPLY");
        auditRecord.setBusinessId(entity.getId());
        auditRecord.setApplicantId(LoginContext.getLoginId());
        auditRecord.setAuditStatus(0);
        auditRecord.setCreateTime(now);
        auditRecord.setUpdateTime(now);
        auditRecord.setDeleted(CommonConstants.DELETED_NO);
        bizAuditRecordMapper.insert(auditRecord);
        return entity.getId();
    }

    @Override
    public List<LeaveApplyVO> listCurrentUserApplications() {
        if (!"USER".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅用户可查看自己的申请");
        }
        return bizLeaveApplyMapper.selectList(new LambdaQueryWrapper<BizLeaveApply>()
                        .eq(BizLeaveApply::getUserId, LoginContext.getLoginId())
                        .eq(BizLeaveApply::getDeleted, CommonConstants.DELETED_NO)
                        .orderByDesc(BizLeaveApply::getId))
                .stream()
                .map(this::toVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LeaveApplyVO> listAllApplications() {
        if (!"ADMIN".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅业务管理员可查看全部申请");
        }
        return bizLeaveApplyMapper.selectList(new LambdaQueryWrapper<BizLeaveApply>()
                        .eq(BizLeaveApply::getDeleted, CommonConstants.DELETED_NO)
                        .orderByDesc(BizLeaveApply::getId))
                .stream()
                .map(this::toVO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void auditLeaveApply(LeaveAuditRequest request) {
        if (!"ADMIN".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅业务管理员可审核");
        }
        BizLeaveApply entity = bizLeaveApplyMapper.selectById(request.getLeaveApplyId());
        if (entity == null || CommonConstants.DELETED_YES.equals(entity.getDeleted())) {
            throw new BusinessException(ResultCode.NOT_FOUND, "请假申请不存在");
        }
        if (entity.getAuditStatus() != 0) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "当前申请已审核");
        }
        LocalDateTime now = LocalDateTime.now();
        BizLeaveApply update = new BizLeaveApply();
        update.setId(entity.getId());
        update.setAuditStatus(request.getAuditStatus());
        update.setUpdateTime(now);
        bizLeaveApplyMapper.updateById(update);

        BizAuditRecord auditRecord = bizAuditRecordMapper.selectOne(new LambdaQueryWrapper<BizAuditRecord>()
                .eq(BizAuditRecord::getBusinessType, "LEAVE_APPLY")
                .eq(BizAuditRecord::getBusinessId, entity.getId())
                .eq(BizAuditRecord::getDeleted, CommonConstants.DELETED_NO)
                .last("limit 1"));
        if (auditRecord != null) {
            BizAuditRecord auditUpdate = new BizAuditRecord();
            auditUpdate.setId(auditRecord.getId());
            auditUpdate.setAuditAdminId(LoginContext.getLoginId());
            auditUpdate.setAuditStatus(request.getAuditStatus());
            auditUpdate.setAuditRemark(request.getAuditRemark());
            auditUpdate.setAuditTime(now);
            auditUpdate.setUpdateTime(now);
            bizAuditRecordMapper.updateById(auditUpdate);
        }
    }

    private LeaveApplyVO toVO(BizLeaveApply entity) {
        LeaveApplyVO vo = new LeaveApplyVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }
}
