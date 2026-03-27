package com.example.business.modules.business.service;

import com.example.business.modules.business.dto.FeatureItemSaveRequest;
import com.example.business.modules.business.dto.FeatureCommentSaveRequest;
import com.example.business.modules.business.dto.FeatureOrderCreateRequest;
import com.example.business.modules.business.vo.FeatureCommentVO;
import com.example.business.modules.business.vo.FeatureDetailVO;
import com.example.business.modules.business.vo.FeatureItemVO;
import com.example.business.modules.business.vo.FeatureOrderVO;

import java.util.List;

public interface FeatureItemService {

    Long saveFeatureItem(FeatureItemSaveRequest request);

    List<FeatureItemVO> listAdminFeatures();

    List<FeatureItemVO> listPublishedFeatures();

    FeatureDetailVO getFeatureDetail(Long featureId);

    Long addComment(FeatureCommentSaveRequest request);

    Long createOrder(FeatureOrderCreateRequest request);

    List<FeatureOrderVO> listCurrentUserOrders();
}
