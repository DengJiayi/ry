package com.ruoyi.generator.service;

import com.ruoyi.generator.domain.GenTableRelate;

import java.util.List;

public interface IGenTableRelateService {

    /**
     * 查询业务字段列表
     *
     * @param tableId 业务字段编号
     * @return 业务字段集合
     */
    public List<GenTableRelate> selectGenTableRelateListByTableId(Long tableId);

}
