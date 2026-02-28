package com.ruoyi.generator.mapper;

import com.ruoyi.generator.domain.GenTableRelate;

import java.util.List;

/**
 * 业务字段 数据层
 *
 * @author ruoyi
 */

public interface GenTableRelateMapper
{
    public List<GenTableRelate> selectGenTableRelateListByTableId(Long tableId);

    void deleteByTableId(Long tableId);

    void insertGenTableRelate(GenTableRelate genTableRelate);
}
