package com.example.business.modules.business.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.business.common.constant.CommonConstants;
import com.example.business.common.exception.BusinessException;
import com.example.business.common.result.ResultCode;
import com.example.business.common.security.LoginContext;
import com.example.business.modules.business.dto.FeatureCommentSaveRequest;
import com.example.business.modules.business.dto.FeatureItemSaveRequest;
import com.example.business.modules.business.dto.FeatureOrderCreateRequest;
import com.example.business.modules.business.entity.BizFeatureComment;
import com.example.business.modules.business.entity.BizFeatureItem;
import com.example.business.modules.business.entity.BizFeatureOrder;
import com.example.business.modules.business.mapper.BizFeatureCommentMapper;
import com.example.business.modules.business.mapper.BizFeatureItemMapper;
import com.example.business.modules.business.mapper.BizFeatureOrderMapper;
import com.example.business.modules.business.service.FeatureItemService;
import com.example.business.modules.business.vo.FeatureCommentVO;
import com.example.business.modules.business.vo.FeatureDetailVO;
import com.example.business.modules.business.vo.FeatureItemVO;
import com.example.business.modules.business.vo.FeatureOrderVO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FeatureItemServiceImpl implements FeatureItemService {

    private final BizFeatureItemMapper bizFeatureItemMapper;
    private final BizFeatureCommentMapper bizFeatureCommentMapper;
    private final BizFeatureOrderMapper bizFeatureOrderMapper;

    public FeatureItemServiceImpl(BizFeatureItemMapper bizFeatureItemMapper,
                                  BizFeatureCommentMapper bizFeatureCommentMapper,
                                  BizFeatureOrderMapper bizFeatureOrderMapper) {
        this.bizFeatureItemMapper = bizFeatureItemMapper;
        this.bizFeatureCommentMapper = bizFeatureCommentMapper;
        this.bizFeatureOrderMapper = bizFeatureOrderMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long saveFeatureItem(FeatureItemSaveRequest request) {
        if (!"ADMIN".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅业务管理员可维护功能项");
        }
        LocalDateTime now = LocalDateTime.now();
        if (request.getId() == null) {
            BizFeatureItem entity = new BizFeatureItem();
            BeanUtils.copyProperties(request, entity);
            entity.setDeleted(CommonConstants.DELETED_NO);
            entity.setCreateTime(now);
            entity.setUpdateTime(now);
            bizFeatureItemMapper.insert(entity);
            return entity.getId();
        }

        BizFeatureItem exists = bizFeatureItemMapper.selectById(request.getId());
        if (exists == null || CommonConstants.DELETED_YES.equals(exists.getDeleted())) {
            throw new BusinessException(ResultCode.NOT_FOUND, "功能项不存在");
        }
        BizFeatureItem update = new BizFeatureItem();
        BeanUtils.copyProperties(request, update);
        update.setUpdateTime(now);
        bizFeatureItemMapper.updateById(update);
        return update.getId();
    }

    @Override
    public List<FeatureItemVO> listAdminFeatures() {
        if (!"ADMIN".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅业务管理员可查看全部功能项");
        }
        return bizFeatureItemMapper.selectList(new LambdaQueryWrapper<BizFeatureItem>()
                        .eq(BizFeatureItem::getDeleted, CommonConstants.DELETED_NO)
                        .orderByAsc(BizFeatureItem::getSortNo)
                        .orderByDesc(BizFeatureItem::getId))
                .stream()
                .map(this::toVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<FeatureItemVO> listPublishedFeatures() {
        return bizFeatureItemMapper.selectList(new LambdaQueryWrapper<BizFeatureItem>()
                        .eq(BizFeatureItem::getDeleted, CommonConstants.DELETED_NO)
                        .eq(BizFeatureItem::getStatus, CommonConstants.STATUS_ENABLED)
                        .orderByAsc(BizFeatureItem::getSortNo)
                        .orderByDesc(BizFeatureItem::getId))
                .stream()
                .map(this::toVO)
                .collect(Collectors.toList());
    }

    @Override
    public FeatureDetailVO getFeatureDetail(Long featureId) {
        BizFeatureItem entity = bizFeatureItemMapper.selectById(featureId);
        if (entity == null || CommonConstants.DELETED_YES.equals(entity.getDeleted())) {
            throw new BusinessException(ResultCode.NOT_FOUND, "内容不存在");
        }
        FeatureDetailVO vo = new FeatureDetailVO();
        BeanUtils.copyProperties(entity, vo);
        vo.setComments(bizFeatureCommentMapper.selectList(new LambdaQueryWrapper<BizFeatureComment>()
                        .eq(BizFeatureComment::getFeatureId, featureId)
                        .eq(BizFeatureComment::getDeleted, CommonConstants.DELETED_NO)
                        .orderByDesc(BizFeatureComment::getId))
                .stream()
                .map(this::toCommentVO)
                .collect(Collectors.toList()));
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long addComment(FeatureCommentSaveRequest request) {
        if (!"USER".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅用户可评论");
        }
        ensureFeaturePublished(request.getFeatureId());
        BizFeatureComment entity = new BizFeatureComment();
        entity.setFeatureId(request.getFeatureId());
        entity.setUserId(LoginContext.getLoginId());
        entity.setContent(request.getContent());
        entity.setCreateTime(LocalDateTime.now());
        entity.setUpdateTime(LocalDateTime.now());
        entity.setDeleted(CommonConstants.DELETED_NO);
        bizFeatureCommentMapper.insert(entity);
        return entity.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createOrder(FeatureOrderCreateRequest request) {
        if (!"USER".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅用户可下单");
        }
        BizFeatureItem feature = ensureFeaturePublished(request.getFeatureId());
        BigDecimal unitPrice = feature.getPrice() == null ? BigDecimal.ZERO : feature.getPrice();
        BizFeatureOrder entity = new BizFeatureOrder();
        entity.setFeatureId(request.getFeatureId());
        entity.setUserId(LoginContext.getLoginId());
        entity.setOrderNo("ORD" + UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        entity.setQuantity(request.getQuantity());
        entity.setAmount(unitPrice.multiply(BigDecimal.valueOf(request.getQuantity())));
        entity.setContactName(request.getContactName());
        entity.setContactPhone(request.getContactPhone());
        entity.setRemark(request.getRemark());
        entity.setOrderStatus(0);
        entity.setCreateTime(LocalDateTime.now());
        entity.setUpdateTime(LocalDateTime.now());
        entity.setDeleted(CommonConstants.DELETED_NO);
        bizFeatureOrderMapper.insert(entity);
        return entity.getId();
    }

    @Override
    public List<FeatureOrderVO> listCurrentUserOrders() {
        if (!"USER".equals(LoginContext.getLoginType())) {
            throw new BusinessException(ResultCode.FORBIDDEN, "仅用户可查看订单");
        }
        return bizFeatureOrderMapper.selectList(new LambdaQueryWrapper<BizFeatureOrder>()
                        .eq(BizFeatureOrder::getUserId, LoginContext.getLoginId())
                        .eq(BizFeatureOrder::getDeleted, CommonConstants.DELETED_NO)
                        .orderByDesc(BizFeatureOrder::getId))
                .stream()
                .map(this::toOrderVO)
                .collect(Collectors.toList());
    }

    private BizFeatureItem ensureFeaturePublished(Long featureId) {
        BizFeatureItem feature = bizFeatureItemMapper.selectById(featureId);
        if (feature == null || CommonConstants.DELETED_YES.equals(feature.getDeleted()) || !CommonConstants.STATUS_ENABLED.equals(feature.getStatus())) {
            throw new BusinessException(ResultCode.NOT_FOUND, "内容不存在或未上架");
        }
        return feature;
    }

    private FeatureItemVO toVO(BizFeatureItem entity) {
        FeatureItemVO vo = new FeatureItemVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

    private FeatureCommentVO toCommentVO(BizFeatureComment entity) {
        FeatureCommentVO vo = new FeatureCommentVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }

    private FeatureOrderVO toOrderVO(BizFeatureOrder entity) {
        FeatureOrderVO vo = new FeatureOrderVO();
        BeanUtils.copyProperties(entity, vo);
        return vo;
    }
}
