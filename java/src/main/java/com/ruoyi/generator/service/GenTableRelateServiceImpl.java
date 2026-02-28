package com.ruoyi.generator.service;

import com.ruoyi.generator.domain.GenTableRelate;
import com.ruoyi.generator.mapper.GenTableRelateMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务字段 服务层实现
 *
 * @author ruoyi
 */
@Service
public class GenTableRelateServiceImpl implements IGenTableRelateService {
    @Autowired
    private GenTableRelateMapper genTableRelateMapper;

    /**
     * 查询业务字段列表
     *
     * @param tableId 业务字段编号
     * @return 业务字段集合
     */
    @Override
    public List<GenTableRelate> selectGenTableRelateListByTableId(Long tableId) {
        return genTableRelateMapper.selectGenTableRelateListByTableId(tableId);
    }

}
