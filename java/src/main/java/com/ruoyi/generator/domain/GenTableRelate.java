package com.ruoyi.generator.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.StringUtils;

import javax.validation.constraints.NotBlank;

/**
 * 代码生成业务字段表 gen_table_column
 *
 * @author ruoyi
 */
public class GenTableRelate extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long columnId;

    /** 归属表编号 */
    private Long tableId;

    private Long relateTableId;
    private Long relateColumnId;
    private String relateType;


    private String columnName;
    private String columnComment;

    private String relateColumnName;
    private String relateColumnComment;

    private String tableName;
    private String tableComment;

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    public String getColumnComment() {
        return columnComment;
    }

    public void setColumnComment(String columnComment) {
        this.columnComment = columnComment;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getTableComment() {
        return tableComment;
    }

    public void setTableComment(String tableComment) {
        this.tableComment = tableComment;
    }
    public Long getColumnId() {
        return columnId;
    }

    public void setColumnId(Long columnId) {
        this.columnId = columnId;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public Long getRelateTableId() {
        return relateTableId;
    }

    public void setRelateTableId(Long relateTableId) {
        this.relateTableId = relateTableId;
    }

    public String getRelateType() {
        return relateType;
    }

    public void setRelateType(String relateType) {
        this.relateType = relateType;
    }

    public String getRelateColumnName() {
        return relateColumnName;
    }

    public void setRelateColumnName(String relateColumnName) {
        this.relateColumnName = relateColumnName;
    }

    public String getRelateColumnComment() {
        return relateColumnComment;
    }

    public void setRelateColumnComment(String relateColumnComment) {
        this.relateColumnComment = relateColumnComment;
    }

    public Long getRelateColumnId() {
        return relateColumnId;
    }

    public void setRelateColumnId(Long relateColumnId) {
        this.relateColumnId = relateColumnId;
    }
}
