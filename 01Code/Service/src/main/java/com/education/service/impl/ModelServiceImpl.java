package com.education.service.impl;

import com.education.service.ModelService;
import com.education.vo.ModelVO;
import com.education.vo.ModelDetailVO;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ModelServiceImpl implements ModelService {

    @Override
    public List<ModelVO> getModelList(String category, String tags, Integer page, Integer size) {
        return new ArrayList<>();
    }

    @Override
    public ModelDetailVO getModelDetail(Long id) {
        return null;
    }

    @Override
    public String downloadModel(Long id) {
        return "/models/download/" + id;
    }
}