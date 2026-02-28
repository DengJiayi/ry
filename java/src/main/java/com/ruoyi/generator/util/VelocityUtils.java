package com.ruoyi.generator.util;

import java.util.*;

import com.alibaba.fastjson2.JSONArray;
import com.ruoyi.generator.config.GenConfig;
import org.apache.velocity.VelocityContext;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.constant.GenConstants;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.generator.domain.GenTable;
import com.ruoyi.generator.domain.GenTableColumn;

/**
 * 模板处理工具类
 *
 * @author ruoyi
 */
public class VelocityUtils {
    /**
     * 项目空间路径
     */
    private static final String PROJECT_PATH = "main/java";

    /**
     * mybatis空间路径
     */
    private static final String MYBATIS_PATH = "main/resources/mapper";

    /**
     * 默认上级菜单，系统工具
     */
    private static final String DEFAULT_PARENT_MENU_ID = "3";

    /**
     * 设置模板变量信息
     *
     * @return 模板列表
     */
    public static VelocityContext prepareContext(GenTable genTable) {
        String moduleName = genTable.getModuleName();
        String businessName = genTable.getBusinessName();
        String packageName = genTable.getPackageName();
        String tplCategory = genTable.getTplCategory();
        String functionName = genTable.getFunctionName();

        VelocityContext velocityContext = new VelocityContext();
        velocityContext.put("tplCategory", genTable.getTplCategory());
        velocityContext.put("smallName", genTable.getTableName().replace(GenConfig.getTablePrefix(), "").replaceAll("_", ""));
        velocityContext.put("tableName", genTable.getTableName());
        velocityContext.put("functionName", StringUtils.isNotEmpty(functionName) ? functionName : "【请填写功能名称】");
        velocityContext.put("ClassName", genTable.getClassName());
        velocityContext.put("className", StringUtils.uncapitalize(genTable.getClassName()));
        velocityContext.put("moduleName", genTable.getModuleName());
        velocityContext.put("BusinessName", StringUtils.capitalize(genTable.getBusinessName()));
        velocityContext.put("businessName", genTable.getBusinessName());
        velocityContext.put("basePackage", getPackagePrefix(packageName));
        velocityContext.put("packageName", packageName);
        velocityContext.put("author", genTable.getFunctionAuthor());
        velocityContext.put("systemName", genTable.getSystemName());
        velocityContext.put("datetime", DateUtils.getDate());
        velocityContext.put("pkColumn", genTable.getPkColumn());
        velocityContext.put("importList", getImportList(genTable));
        velocityContext.put("permissionPrefix", getPermissionPrefix(moduleName, businessName));
        velocityContext.put("columns", genTable.getColumns());
        velocityContext.put("table", genTable);
        velocityContext.put("dicts", getDicts(genTable));

        List<GenTableColumn> genTableColumnList = genTable.getColumns();
        HashMap<Long, GenTableColumn> stringGenTableColumnHashMap = new HashMap<>();
        for (GenTableColumn item : genTableColumnList) {
            stringGenTableColumnHashMap.put(item.getColumnId(), item);
        }
        //搜索框相关===begin
        JSONArray searchs = JSONObject.parseObject(genTable.getExpandJson()).getJSONArray("searchs");
        JSONArray backSearchs = new JSONArray();
        for (int i = 0; i < searchs.size(); i++) {//重新装填searchs，因为有可能列信息发生了改变
            JSONObject jsonObject = searchs.getJSONObject(i);
            GenTableColumn genTableColumn = stringGenTableColumnHashMap.get(jsonObject.getLong("columnId"));
            backSearchs.add(JSONObject.from(genTableColumn));
        }
        if (backSearchs.isEmpty()) {
            //用户没有手动重选搜索库，给它自动装填
            for (int i = 0; i < genTableColumnList.size(); i++) {
                GenTableColumn genTableColumn = genTableColumnList.get(i);
                if (genTableColumn.getIsQuery() != null && genTableColumn.getIsQuery().equals("1")) {
                    backSearchs.add(JSONObject.from(genTableColumn));
                }
            }
        }
        velocityContext.put("searchs", backSearchs);
        //搜索框相关===end

        //列表相关===begin
        JSONArray lists = JSONObject.parseObject(genTable.getExpandJson()).getJSONArray("lists");
        JSONArray backLists = new JSONArray();
        for (int i = 0; i < lists.size(); i++) {//重新装填lists，因为有可能列信息发生了改变
            JSONObject jsonObject = lists.getJSONObject(i);
            GenTableColumn genTableColumn = stringGenTableColumnHashMap.get(jsonObject.getLong("columnId"));
            backLists.add(JSONObject.from(genTableColumn));
        }
        if (backLists.isEmpty()) {
            //用户没有手动重选搜索库，给它自动装填
            for (int i = 0; i < genTableColumnList.size(); i++) {
                GenTableColumn genTableColumn = genTableColumnList.get(i);
                if (genTableColumn.getIsList() != null && genTableColumn.getIsList().equals("1")) {
                    backLists.add(JSONObject.from(genTableColumn));
                }
            }
        }
        velocityContext.put("lists", backLists);
        //列表相关===end

        //导出相关===begin
        JSONArray exports = JSONObject.parseObject(genTable.getExpandJson()).getJSONArray("exports");
        JSONArray exportsLists = new JSONArray();
        for (int i = 0; i < exports.size(); i++) {//重新装填exports，因为有可能列信息发生了改变
            JSONObject jsonObject = exports.getJSONObject(i);
            GenTableColumn genTableColumn = stringGenTableColumnHashMap.get(jsonObject.getLong("columnId"));
            exportsLists.add(JSONObject.from(genTableColumn));
        }
        if (exportsLists.isEmpty()) {
            //用户没有手动重选搜索库，给它自动装填
            for (int i = 0; i < genTableColumnList.size(); i++) {
                GenTableColumn genTableColumn = genTableColumnList.get(i);
                if (genTableColumn.getIsExport() != null && genTableColumn.getIsExport().equals("1")) {
                    exportsLists.add(JSONObject.from(genTableColumn));
                }
            }
        }
        velocityContext.put("exports", exportsLists);
        //导出相关===end

        //弹窗相关===begin
        JSONArray dialogs = JSONObject.parseObject(genTable.getExpandJson()).getJSONArray("dialogs");
        JSONArray dialogsLists = new JSONArray();
        for (int i = 0; i < dialogs.size(); i++) {//重新装填edits，因为有可能列信息发生了改变
            JSONObject jsonObject = dialogs.getJSONObject(i);
            GenTableColumn genTableColumn = stringGenTableColumnHashMap.get(jsonObject.getLong("columnId"));
            JSONObject jsonObject1 = JSONObject.from(genTableColumn);
            jsonObject1.put("detailColumnLength", jsonObject.getIntValue("detailColumnLength", 8));
            dialogsLists.add(jsonObject1);
        }
        if (dialogsLists.isEmpty()) {
            //用户没有手动重选搜索库，给它自动装填
            for (int i = 0; i < genTableColumnList.size(); i++) {
                GenTableColumn genTableColumn = genTableColumnList.get(i);
                if (genTableColumn.getIsDialog() != null && genTableColumn.getIsDialog().equals("1")) {
                    JSONObject jsonObject = JSONObject.from(genTableColumn);
                    jsonObject.put("detailColumnLength", 8);
                    dialogsLists.add(jsonObject);
                }
            }
        }
        velocityContext.put("dialogs", dialogsLists);
        //弹窗相关===end

        //详情相关===begin
        JSONArray details = JSONObject.parseObject(genTable.getExpandJson()).getJSONArray("details");
        JSONArray detailLists = new JSONArray();
        for (int i = 0; i < details.size(); i++) {//重新装填edits，因为有可能列信息发生了改变
            JSONObject jsonObject = details.getJSONObject(i);
            GenTableColumn genTableColumn = stringGenTableColumnHashMap.get(jsonObject.getLong("columnId"));
            JSONObject jsonObject1 = JSONObject.from(genTableColumn);
            jsonObject1.put("detailColumnLength", jsonObject.getIntValue("detailColumnLength", 8));
            detailLists.add(jsonObject1);
        }

        if (detailLists.isEmpty()) {
            //用户没有手动重选搜索库，给它自动装填
            for (int i = 0; i < genTableColumnList.size(); i++) {
                GenTableColumn genTableColumn = genTableColumnList.get(i);
                if (genTableColumn.getIsDetail() != null && genTableColumn.getIsDetail().equals("1")) {
                    JSONObject jsonObject = JSONObject.from(genTableColumn);
                    jsonObject.put("detailColumnLength", 8);
                    detailLists.add(jsonObject);
                }
            }
        }
        velocityContext.put("details", detailLists);
        //详情相关===end


        setMenuVelocityContext(velocityContext, genTable);
        if (GenConstants.TPL_TREE.equals(tplCategory)) {
            setTreeVelocityContext(velocityContext, genTable);
        }
        if (GenConstants.TPL_SUB.equals(tplCategory)) {
            setSubVelocityContext(velocityContext, genTable);
        }

        velocityContext.put("haveFile", genTable.getHaveFile());
        velocityContext.put("canAdd", genTable.getCanAdd());
        velocityContext.put("canEdit", genTable.getCanEdit());
        velocityContext.put("canDel", genTable.getCanDel());
        velocityContext.put("canImport", genTable.getCanImport());
        velocityContext.put("canExport", genTable.getCanExport());
        velocityContext.put("canUnitSimple", genTable.getCanUnitSimple());
        //是否可以被简单关联
        Long selfShowValue = genTable.getSelfShowValue();
        if (selfShowValue != null) {
            for (GenTableColumn column : genTable.getColumns()) {
                if (column.getColumnId().compareTo(selfShowValue) == 0) {
                    velocityContext.put("selfShowValue", column.getColumnName());
                    break;
                }
            }
        }
        Long selfShowName = genTable.getSelfShowName();
        if (selfShowName != null) {
            for (GenTableColumn column : genTable.getColumns()) {
                if (column.getColumnId().compareTo(selfShowName) == 0) {
                    velocityContext.put("selfShowName", column.getColumnName());
                    break;
                }
            }
        }
        velocityContext.put("canUnitComplex", genTable.getCanUnitComplex());
        return velocityContext;
    }

    public static void setMenuVelocityContext(VelocityContext context, GenTable genTable) {
        String options = genTable.getOptions();
        JSONObject paramsObj = JSON.parseObject(options);
        String parentMenuId = getParentMenuId(paramsObj);
        context.put("parentMenuId", parentMenuId);
    }

    public static void setTreeVelocityContext(VelocityContext context, GenTable genTable) {
        String options = genTable.getOptions();
        JSONObject paramsObj = JSON.parseObject(options);
        String treeCode = getTreecode(paramsObj);
        String treeParentCode = getTreeParentCode(paramsObj);
        String treeName = getTreeName(paramsObj);

        context.put("treeCode", treeCode);
        context.put("treeParentCode", treeParentCode);
        context.put("treeName", treeName);
        context.put("expandColumn", getExpandColumn(genTable));
        if (paramsObj.containsKey(GenConstants.TREE_PARENT_CODE)) {
            context.put("tree_parent_code", paramsObj.getString(GenConstants.TREE_PARENT_CODE));
        }
        if (paramsObj.containsKey(GenConstants.TREE_NAME)) {
            context.put("tree_name", paramsObj.getString(GenConstants.TREE_NAME));
        }
    }

    public static void setSubVelocityContext(VelocityContext context, GenTable genTable) {
        GenTable subTable = genTable.getSubTable();
        String subTableName = genTable.getSubTableName();
        String subTableFkName = genTable.getSubTableFkName();
        String subClassName = genTable.getSubTable().getClassName();
        String subTableFkClassName = StringUtils.convertToCamelCase(subTableFkName);

        context.put("subTable", subTable);
        context.put("subTableName", subTableName);
        context.put("subTableFkName", subTableFkName);
        context.put("subTableFkClassName", subTableFkClassName);
        context.put("subTableFkclassName", StringUtils.uncapitalize(subTableFkClassName));
        context.put("subClassName", subClassName);
        context.put("subclassName", StringUtils.uncapitalize(subClassName));
        context.put("subImportList", getImportList(genTable.getSubTable()));
    }


    /**
     * 获取模板信息
     *
     * @param tplCategory 生成的模板
     * @param tplWebType  前端类型
     * @return 模板列表
     */
    public static List<String> getTemplateList(String tplCategory, String tplWebType, GenTable table) {
        String useWebType = "vm/vue";
        if ("element-plus".equals(tplWebType)) {
            useWebType = "vm/vue/v3";
        }
        List<String> templates = new ArrayList<String>();
        templates.add("vm/java/application.java.vm");
        if (table.getCanAdd().equals("1")) {
            templates.add("vm/java/AddDTO.java.vm");
        }
        templates.add("vm/java/QueryDTO.java.vm");
        if (table.getCanEdit().equals("1")) {
            templates.add("vm/java/UpdateDTO.java.vm");
        }
        if (table.getCanImport().equals("1")) {
            templates.add("vm/java/ImportDTO.java.vm");
        }
        templates.add("vm/java/InfoVO.java.vm");
        templates.add("vm/java/DetailVO.java.vm");
        if (table.getCanExport().equals("1")) {
            templates.add("vm/java/ExportVO.java.vm");
        }
        templates.add("vm/java/domain.java.vm");
        templates.add("vm/java/mapper.java.vm");
        templates.add("vm/java/service.java.vm");
        templates.add("vm/java/serviceImpl.java.vm");
        templates.add("vm/java/controller.java.vm");
        templates.add("vm/xml/mapper.xml.vm");
        templates.add("vm/sql/sql.vm");
        templates.add("vm/js/api.js.vm");
        if (table.getCanUnitComplex().equals("1")) {
            templates.add(useWebType + "/SearchDialog.vue.vm");
        }
        if (GenConstants.TPL_CRUD.equals(tplCategory)) {
            templates.add(useWebType + "/index.vue.vm");
            templates.add(useWebType + "/DetailDialog.vue.vm");
            if (table.getCanAdd().equals("1")) {
                templates.add(useWebType + "/AddDialog.vue.vm");
            }
            if (table.getCanEdit().equals("1")) {
                templates.add(useWebType + "/UpdateDialog.vue.vm");
            }
            if (table.getCanImport().equals("1")) {
                templates.add(useWebType + "/ImportDialog.vue.vm");
            }
        } else if (GenConstants.TPL_TREE.equals(tplCategory)) {
            templates.add(useWebType + "/index-tree.vue.vm");
//            templates.add(useWebType + "/DetailDialog.vue.vm");
//            if (table.getCanAdd().equals("1")) {
//                templates.add(useWebType + "/AddDialog.vue.vm");
//            }
//            if (table.getCanEdit().equals("1")) {
//                templates.add(useWebType + "/UpdateDialog.vue.vm");
//            }
//            if (table.getCanImport().equals("1")) {
//                templates.add(useWebType + "/ImportDialog.vue.vm");
//            }
        } else if (GenConstants.TPL_SUB.equals(tplCategory)) {
            templates.add(useWebType + "/index.vue.vm");
            templates.add(useWebType + "/DetailDialog.vue.vm");
            if (table.getCanAdd().equals("1")) {
                templates.add(useWebType + "/AddDialog.vue.vm");
            }
            if (table.getCanEdit().equals("1")) {
                templates.add(useWebType + "/UpdateDialog.vue.vm");
            }

            if (table.getCanImport().equals("1")) {
                templates.add(useWebType + "/ImportDialog.vue.vm");
            }
            templates.add("vm/java/sub-domain.java.vm");
        }
        return templates;
    }

    /**
     * 获取文件名
     */
    public static String getFileName(String template, GenTable genTable) {
        // 文件名称
        String fileName = "";
        // 包路径
        String packageName = genTable.getPackageName();
        // 模块名
        String moduleName = genTable.getModuleName();
        // 系统名
        String systemName = genTable.getSystemName();
        // 大写类名
        String className = genTable.getClassName();
        // 业务名称
        String businessName = genTable.getBusinessName();
        String smallName = genTable.getTableName().replace(GenConfig.getTablePrefix(), "").replaceAll("_", "");

        String javaPath = PROJECT_PATH + "/" + StringUtils.replace(packageName, ".", "/");
        String mybatisPath = MYBATIS_PATH + "/" + systemName + "/" + moduleName;
        String vuePath = "src";

        if (template.contains("domain.java.vm")) {
            fileName = StringUtils.format("{}/domain/{}.java", javaPath, className);
        }
        if (template.contains("sub-domain.java.vm") && StringUtils.equals(GenConstants.TPL_SUB, genTable.getTplCategory())) {
            fileName = StringUtils.format("{}/domain/{}.java", javaPath, genTable.getSubTable().getClassName());
        } else if (template.contains("mapper.java.vm")) {
            fileName = StringUtils.format("{}/mapper/{}Mapper.java", javaPath, className);
        } else if (template.contains("service.java.vm")) {
            fileName = StringUtils.format("{}/service/{}Service.java", javaPath, className);
        } else if (template.contains("serviceImpl.java.vm")) {
            fileName = StringUtils.format("{}/service/impl/{}ServiceImpl.java", javaPath, className);
        } else if (template.contains("controller.java.vm")) {
            fileName = StringUtils.format("{}/controller/{}/{}Controller.java", javaPath, smallName, className);
        } else if (template.contains("mapper.xml.vm")) {
            fileName = StringUtils.format("{}/{}Mapper.xml", mybatisPath, className);
        } else if (template.contains("sql.vm")) {
            fileName = businessName + "Menu.sql";
        } else if (template.contains("api.js.vm")) {
            fileName = StringUtils.format("{}/api/{}/{}/{}.js", vuePath, systemName, moduleName, businessName);
        } else if (template.contains("index.vue.vm")) {
            fileName = StringUtils.format("{}/views/{}/{}/{}/index.vue", vuePath, systemName, moduleName, businessName);
        } else if (template.contains("DetailDialog.vue.vm")) {
            fileName = StringUtils.format("{}/views/{}/{}/{}/DetailDialog.vue", vuePath, systemName, moduleName, businessName);
        } else if (template.contains("SearchDialog.vue.vm")) {
            fileName = StringUtils.format("{}/views/{}/{}/{}/SearchDialog.vue", vuePath, systemName, moduleName, businessName);
        } else if (template.contains("AddDialog.vue.vm")) {
            fileName = StringUtils.format("{}/views/{}/{}/{}/AddDialog.vue", vuePath, systemName, moduleName, businessName);
        } else if (template.contains("UpdateDialog.vue.vm")) {
            fileName = StringUtils.format("{}/views/{}/{}/{}/UpdateDialog.vue", vuePath, systemName, moduleName, businessName);
        } else if (template.contains("ImportDialog.vue.vm")) {
            fileName = StringUtils.format("{}/views/{}/{}/{}/ImportDialog.vue", vuePath, systemName, moduleName, businessName);
        } else if (template.contains("index-tree.vue.vm")) {
            fileName = StringUtils.format("{}/views/{}/{}/{}/index.vue", vuePath, systemName, moduleName, businessName);
        } else if (template.contains("application.java.vm")) {
            fileName = StringUtils.format("{}/application/{}Application.java", javaPath, className);
        } else if (template.contains("InfoVO.java.vm")) {
            fileName = StringUtils.format("{}/controller/{}/vo/{}InfoVO.java", javaPath, smallName, className);
        } else if (template.contains("DetailVO.java.vm")) {
            fileName = StringUtils.format("{}/controller/{}/vo/{}DetailVO.java", javaPath, smallName, className);
        } else if (template.contains("AddDTO.java.vm")) {
            fileName = StringUtils.format("{}/controller/{}/dto/{}AddDTO.java", javaPath, smallName, className);
        } else if (template.contains("QueryDTO.java.vm")) {
            fileName = StringUtils.format("{}/controller/{}/dto/{}QueryDTO.java", javaPath, smallName, className);
        } else if (template.contains("UpdateDTO.java.vm")) {
            fileName = StringUtils.format("{}/controller/{}/dto/{}UpdateDTO.java", javaPath, smallName, className);
        } else if (template.contains("ExportVO.java.vm")) {
            fileName = StringUtils.format("{}/controller/{}/vo/{}ExportVO.java", javaPath, smallName, className);
        } else if (template.contains("ImportDTO.java.vm")) {
            fileName = StringUtils.format("{}/controller/{}/dto/{}ImportDTO.java", javaPath, smallName, className);
        }
        return fileName;
    }

    /**
     * 获取包前缀
     *
     * @param packageName 包名称
     * @return 包前缀名称
     */
    public static String getPackagePrefix(String packageName) {
        int lastIndex = packageName.lastIndexOf(".");
        return StringUtils.substring(packageName, 0, lastIndex);
    }

    /**
     * 根据列类型获取导入包
     *
     * @param genTable 业务表对象
     * @return 返回需要导入的包列表
     */
    public static HashSet<String> getImportList(GenTable genTable) {
        List<GenTableColumn> columns = genTable.getColumns();
        GenTable subGenTable = genTable.getSubTable();
        HashSet<String> importList = new HashSet<String>();
        if (StringUtils.isNotNull(subGenTable)) {
            importList.add("java.util.List");
        }
        for (GenTableColumn column : columns) {
            if (!column.isSuperColumn() && GenConstants.TYPE_DATE.equals(column.getJavaType())) {
                importList.add("java.util.Date");
                importList.add("com.fasterxml.jackson.annotation.JsonFormat");
            } else if (!column.isSuperColumn() && GenConstants.TYPE_BIGDECIMAL.equals(column.getJavaType())) {
                importList.add("java.math.BigDecimal");
            }
        }
        return importList;
    }

    /**
     * 根据列类型获取字典组
     *
     * @param genTable 业务表对象
     * @return 返回字典组
     */
    public static String getDicts(GenTable genTable) {
        List<GenTableColumn> columns = genTable.getColumns();
        Set<String> dicts = new HashSet<String>();
        addDicts(dicts, columns);
        if (StringUtils.isNotNull(genTable.getSubTable())) {
            List<GenTableColumn> subColumns = genTable.getSubTable().getColumns();
            addDicts(dicts, subColumns);
        }
        return StringUtils.join(dicts, ", ");
    }

    /**
     * 添加字典列表
     *
     * @param dicts   字典列表
     * @param columns 列集合
     */
    public static void addDicts(Set<String> dicts, List<GenTableColumn> columns) {
        for (GenTableColumn column : columns) {
            if (!column.isSuperColumn() && StringUtils.isNotEmpty(column.getDictType()) && StringUtils.equalsAny(
                    column.getHtmlType(),
                    new String[]{GenConstants.HTML_SELECT, GenConstants.HTML_RADIO, GenConstants.HTML_CHECKBOX})) {
                dicts.add("'" + column.getDictType() + "'");
            }
        }
    }

    /**
     * 获取权限前缀
     *
     * @param moduleName   模块名称
     * @param businessName 业务名称
     * @return 返回权限前缀
     */
    public static String getPermissionPrefix(String moduleName, String businessName) {
        return StringUtils.format("{}:{}", moduleName, businessName);
    }

    /**
     * 获取上级菜单ID字段
     *
     * @param paramsObj 生成其他选项
     * @return 上级菜单ID字段
     */
    public static String getParentMenuId(JSONObject paramsObj) {
        if (StringUtils.isNotEmpty(paramsObj) && paramsObj.containsKey(GenConstants.PARENT_MENU_ID)
                && StringUtils.isNotEmpty(paramsObj.getString(GenConstants.PARENT_MENU_ID))) {
            return paramsObj.getString(GenConstants.PARENT_MENU_ID);
        }
        return DEFAULT_PARENT_MENU_ID;
    }

    /**
     * 获取树编码
     *
     * @param paramsObj 生成其他选项
     * @return 树编码
     */
    public static String getTreecode(JSONObject paramsObj) {
        if (paramsObj.containsKey(GenConstants.TREE_CODE)) {
            return StringUtils.toCamelCase(paramsObj.getString(GenConstants.TREE_CODE));
        }
        return StringUtils.EMPTY;
    }

    /**
     * 获取树父编码
     *
     * @param paramsObj 生成其他选项
     * @return 树父编码
     */
    public static String getTreeParentCode(JSONObject paramsObj) {
        if (paramsObj.containsKey(GenConstants.TREE_PARENT_CODE)) {
            return StringUtils.toCamelCase(paramsObj.getString(GenConstants.TREE_PARENT_CODE));
        }
        return StringUtils.EMPTY;
    }

    /**
     * 获取树名称
     *
     * @param paramsObj 生成其他选项
     * @return 树名称
     */
    public static String getTreeName(JSONObject paramsObj) {
        if (paramsObj.containsKey(GenConstants.TREE_NAME)) {
            return StringUtils.toCamelCase(paramsObj.getString(GenConstants.TREE_NAME));
        }
        return StringUtils.EMPTY;
    }

    /**
     * 获取需要在哪一列上面显示展开按钮
     *
     * @param genTable 业务表对象
     * @return 展开按钮列序号
     */
    public static int getExpandColumn(GenTable genTable) {
        String options = genTable.getOptions();
        JSONObject paramsObj = JSON.parseObject(options);
        String treeName = paramsObj.getString(GenConstants.TREE_NAME);
        int num = 0;
        for (GenTableColumn column : genTable.getColumns()) {
            if (column.isList()) {
                num++;
                String columnName = column.getColumnName();
                if (columnName.equals(treeName)) {
                    break;
                }
            }
        }
        return num;
    }
}
