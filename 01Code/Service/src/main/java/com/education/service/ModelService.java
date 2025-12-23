package com.education.service;

import com.education.vo.ModelVO;
import com.education.vo.ModelDetailVO;
import java.util.List;

public interface ModelService {
    List<ModelVO> getModelList(String category, String tags, Integer page, Integer size);
    ModelDetailVO getModelDetail(Long id);
    String downloadModel(Long id);
}