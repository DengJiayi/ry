<template>
  <el-card>
    <el-col :span="12">
      <el-form-item>
        <a @click="handleDetail()">
          查看提示
        </a>
      </el-form-item>
    </el-col>
    <el-tabs v-model="activeName">


      <el-tab-pane label="基本信息" name="basic">
        <basic-info-form ref="basicInfo" :info="info"/>
      </el-tab-pane>
      <el-tab-pane label="字段信息" name="columnInfo">
        <el-table ref="dragTable" :data="columns" row-key="columnId" :max-height="tableHeight">
          <el-table-column label="序号" type="index" width="50"/>
          <el-table-column
              width="100"
              label="物理类型"
              prop="columnType"
              :show-overflow-tooltip="true"
          />
          <el-table-column label="Java类型" width="130">
            <template #default="scope">
              <el-select filterable v-model="scope.row.javaType">
                <el-option label="Long" value="Long"/>
                <el-option label="String" value="String"/>
                <el-option label="Integer" value="Integer"/>
                <el-option label="Double" value="Double"/>
                <el-option label="BigDecimal" value="BigDecimal"/>
                <el-option label="Date" value="Date"/>
                <el-option label="Boolean" value="Boolean"/>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="java属性" width="200">
            <template #default="scope">
              <el-input v-model="scope.row.javaField"></el-input>
            </template>
          </el-table-column>
          <el-table-column width="250" label="字段列名" prop="columnName" :show-overflow-tooltip="true"/>
          <el-table-column label="字段描述" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.columnComment"></el-input>
            </template>
          </el-table-column>

          <el-table-column label="弹窗" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isDialog"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="插入" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isInsert"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="编辑" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isEdit"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="列表" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isList"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="查询" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isQuery"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="导出" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isExport"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="详情" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isDetail"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="排序" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isOrder"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="查询方式" width="100">
            <template #default="scope">
              <el-select filterable v-model="scope.row.queryType">
                <el-option label="=" value="EQ"/>
                <el-option label="!=" value="NE"/>
                <el-option label=">" value="GT"/>
                <el-option label=">=" value="GTE"/>
                <el-option label="<" value="LT"/>
                <el-option label="<=" value="LTE"/>
                <el-option label="LIKE" value="LIKE"/>
                <el-option label="BETWEEN" value="BETWEEN"/>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="必填" width="40">
            <template #default="scope">
              <el-checkbox true-value="1" false-value="0" v-model="scope.row.isRequired"></el-checkbox>
            </template>
          </el-table-column>
          <el-table-column label="显示类型" width="150">
            <template #default="scope">
              <el-select filterable v-model="scope.row.htmlType">
                <el-option label="文本框" value="input"/>
                <el-option label="纯正数字(无小数点)" value="inputNumber1"/>
                <el-option label="纯正数字(保留两位数字点)" value="inputNumber2"/>
                <el-option label="可负可正数字(保留两位数字点)" value="inputNumber3"/>
                <el-option label="文本域" value="textarea"/>
                <el-option label="下拉框" value="select"/>
                <el-option label="单选框" value="radio"/>
                <el-option label="复选框" value="checkbox"/>
                <el-option label="年月日" value="date"/>
                <el-option label="年月日时分秒" value="datetime"/>
                <el-option label="图片上传" value="imageUpload"/>
                <el-option label="文件上传" value="fileUpload"/>
                <el-option label="富文本控件" value="editor"/>

                <el-option label="1对1下拉搜索-添加下拉" value="oneonexialaxiala"/>
                <el-option label="1对1下拉搜索-添加搜索页" value="oneonexialasousuo"/>
                <el-option label="1对1文字搜素-添加下拉" value="oneonewenzixiala"/>
                <el-option label="1对1文字搜索-添加搜索页" value="oneonewenzisousuo"/>
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="字典类型" width="250">
            <template #default="scope">
              <el-select
                  v-if="scope.row.htmlType=='select'||scope.row.htmlType=='radio'||scope.row.htmlType=='checkbox'"
                  v-model="scope.row.dictType" clearable filterable placeholder="请选择">
                <el-option
                    v-for="dict in dictOptions"
                    :key="dict.dictType"
                    :label="dict.dictName"
                    :value="dict.dictType">
                  <span style="float: left">{{ dict.dictName }}</span>
                  <span style="float: right; color: #8492a6; font-size: 13px">{{ dict.dictType }}</span>
                </el-option>
              </el-select>
            </template>
          </el-table-column>

          <el-table-column label="关联表" width="400" align="center">
            <template #default="scope">

              <el-select filterable v-if="scope.row.htmlType=='oneonexialaxiala'||scope.row.htmlType=='oneonexialasousuo'||scope.row.htmlType=='oneonewenzixiala'||scope.row.htmlType=='oneonewenzisousuo'" v-model="scope.row.relateTable" placeholder="请选择"
                         @change="relateTableSelectChange">
                <el-option
                    v-for="(table, index) in tables"
                    :key="index"
                    :label="table.tableName + '：' + table.tableComment"
                    :value="table.tableName"
                ></el-option>
              </el-select>
            </template>
          </el-table-column>

          <el-table-column align="center" label="关联表关联键" width="150">
            <template #default="scope">
              <el-input v-if="scope.row.htmlType=='oneonexialaxiala'||scope.row.htmlType=='oneonexialasousuo'||scope.row.htmlType=='oneonewenzixiala'||scope.row.htmlType=='oneonewenzisousuo'" v-model="scope.row.relateTableKey"></el-input>
            </template>
          </el-table-column>
          <el-table-column align="center" label="关联表显示键" width="150">
            <template #default="scope">
              <el-input v-if="scope.row.htmlType=='oneonexialaxiala'||scope.row.htmlType=='oneonexialasousuo'||scope.row.htmlType=='oneonewenzixiala'||scope.row.htmlType=='oneonewenzisousuo'" v-model="scope.row.relateTableValue"></el-input>
            </template>
          </el-table-column>
<!--          <el-table-column label="关联关系" width="200" align="center">-->
<!--            <template #default="scope">-->
<!--              <el-select filterable v-if="scope.row.htmlType=='oneonexialaxiala'||scope.row.htmlType=='oneonexialasousuo'||scope.row.htmlType=='oneonewenzixiala'||scope.row.htmlType=='oneonewenzisousuo'" v-model="scope.row.relateType" placeholder="请选择"-->
<!--                        >-->
<!--                <el-option-->
<!--                    v-for="dict in table_relate_type"-->
<!--                    :key="dict.value"-->
<!--                    :label="dict.label"-->
<!--                    :value="dict.value"-->
<!--                ></el-option>-->
<!--              </el-select>-->
<!--            </template>-->
<!--          </el-table-column>-->


        </el-table>
      </el-tab-pane>
      <el-tab-pane label="生成信息" name="genInfo">
        <gen-info-form ref="genInfo" :info="info" :tables="tables"/>
      </el-tab-pane>
      <el-tab-pane label="表关系" name="relateInfo">
        <relate-info-form ref="relateInfo" :relates="relates" :info="info" :tables="tables"/>
      </el-tab-pane>
      <el-tab-pane label="搜索框" name="searchInfo">
        <search-info-form ref="searchInfo" :searchs="searchs" :info="info" :columns="columns"/>
      </el-tab-pane>
      <el-tab-pane label="列表页" name="listInfo">
        <list-info-form ref="listInfo" :lists="lists" :info="info" :columns="columns"/>
      </el-tab-pane>
      <el-tab-pane label="弹窗页" name="dialogInfo">
        <dialog-info-form ref="dialogInfo" :dialogs="dialogs" :info="info" :columns="columns"/>
      </el-tab-pane>
      <el-tab-pane label="详情页" name="detailInfo">
        <detail-info-form ref="detailInfo" :details="details" :info="info" :columns="columns"/>
      </el-tab-pane>
      <el-tab-pane label="导出顺序" name="exportInfo">
        <export-info-form ref="exportInfo" :exports="exports" :info="info" :columns="columns"/>
      </el-tab-pane>

    </el-tabs>
    <el-form label-width="10px">
      <div style="text-align: center;margin-left:-100px;margin-top:10px;">
        <el-button type="primary" @click="getJsonData()">获取Json数据</el-button>

        <el-button type="primary" @click="submitForm()">提交</el-button>
        <el-button @click="close()">返回</el-button>
      </div>
    </el-form>
  </el-card>

  <!--  -->
  <Dialog
      :fullscreen="fullscreen"
      @zoom="zoom"

      v-model:visible="detailOpen"
      :dialogTitle="title"
      @close="cancelDetail"
  >
    <el-form ref="datasourceManageRef" :model="form" :rules="rules" label-width="180px">
       <span style="line-height: 40px;">说明：
          弹窗中勾选的会出现在弹窗中，若非插入和非编辑，则弹窗里的内容为非可编辑状态
         <br>
         一、生成的java代码路径在【java包路径】下，前端代码路径为src/api/【模块名】/【业务名】.js和src/view/【模块名】/【业务名】.js
         <br>
         项目基于wbase完成登录、菜单、接口权限。相关核心代码：PermissionService、UserInterceptor
         <br>
         生成代码的方法见：generatorCode
         <br>
         <br>
         二、接口前缀为【模块名】/【业务名】
         【Get+/list=查询列表】【Get+/{id}=查询详情】【Post=新增】【Put=修改】
         <br>【Del+/{ids}=删除】【Post+/export=导出】【Post+/import=导入】【Post+/exportImportTemplate=导出】
         <br>
         <br>
         三、若你想改生成的模版，请修改模块tjy-generator下src/main/resources/vm下的东西。其中tjy/main/resources/aa 为若依原来自己的模版
         <br>
         <br>
         四、关于单选框：是否--新增、修改、删除、导出、导入。
         <br>
         如果勾选了，则会生成相应的接口和前端代码。对应的权限标识component为：【模块名】/【业务名】/index；
         <br>
         对应的权限标识action为：【模块名】:【业务名】:(detail,dialog,edit,del,export,import) 。
         <br>
         注意：列表页接口/list是没有actions的，只有component，这是因为wbase的要求。
         <br>
         <br>
         五、当【字段信息】模块里【显示类型】选择的是下拉框或单选框或复选框时，字典类型生效
         <br>
         <br>
         六、当【字段信息】模块里【显示类型】选择的是关联表时，【关联表】、【关联表关联键】、【关联表显示键】生效；
         <br>
         当选择了简单1对1时，条件查询页面，新增页面，编辑页面都可通过“下拉框”的方式选择被简单关联的表。复杂1对1是带搜索条件的1对1
         数据库存的值是【关联表关联键】，前端展示的是【关联表显示键】
         <br>
         当选择了复杂关联表时，条件查询页面，新增页面，编辑页面都可通过“弹窗”的方式选择关联表
         数据库存的值是【关联表关联键】，前端展示的是【关联表显示键】
         <br>
         <br>



         小技巧：直接复制生成后的zip包中的main到后端根目录，src到前端根目录。
         <br>


       </span>
    </el-form>
    <template #footer>
        <el-button type="primary" @click="cancelDetail">确 定</el-button>
    </template>
  </Dialog>
</template>

<script setup name="GenEdit">
import {getGenTable, updateGenTable} from "@/api/tool/gen";
import {optionselect as getDictOptionselect} from "@/api/system/dict/type";
import basicInfoForm from "./basicInfoForm";
import genInfoForm from "./genInfoForm";
import relateInfoForm from "./relateInfoForm";
import searchInfoForm from "./searchInfoForm";
import listInfoForm from "./listInfoForm";
import dialogInfoForm from "./dialogInfoForm";
import detailInfoForm from "./detailInfoForm";
import exportInfoForm from "./exportInfoForm";
const route = useRoute();
const {proxy} = getCurrentInstance();
const {
  table_relate_type,
} = proxy.useDict('table_relate_type');

const activeName = ref("columnInfo");
const tableHeight = ref(document.documentElement.scrollHeight - 245 + "px");
const tables = ref([]);
const relates = ref([]);
const searchs = ref([]);
const lists = ref([]);
const dialogs = ref([]);
const details = ref([]);
const exports = ref([]);
const columns = ref([]);
const dictOptions = ref([]);
const info = ref({});
const title ="介绍";

const detailOpen = ref(false);

function getJsonData(){
  var textarea = document.createElement('textarea');
  textarea.style.position = 'fixed';
  textarea.style.opacity = 0;
  // textarea.value = "http://localhost/a?a="+row.shortUrl;
var cc =  columns.value;
var tt = "{";

cc.forEach((item,index)=>{
  console.log(item.columnName)
  console.log(item.columnComment)
  tt=tt+ "\""+ item.columnName+"\":\""+item.columnComment+"\",";
})
  tt=tt.substring(0,tt.length-1);
  tt=tt+"}";
  textarea.value =tt;
  document.body.appendChild(textarea);
  textarea.select();
  document.execCommand('copy');
  document.body.removeChild(textarea);

  proxy.$modal.msgSuccess("复制成功");
}
/** 提交按钮 */
function submitForm() {
  const basicForm = proxy.$refs.basicInfo.$refs.basicInfoForm;
  const genForm = proxy.$refs.genInfo.$refs.genInfoForm;
  const relateForm = proxy.$refs.relateInfo.$refs.relateInfoForm;
  const searchForm = proxy.$refs.searchInfo.$refs.searchInfoForm;
  const listForm = proxy.$refs.listInfo.$refs.listInfoForm;
  const dialogForm = proxy.$refs.dialogInfo.$refs.dialogInfoForm;
  const detailForm = proxy.$refs.detailInfo.$refs.detailInfoForm;
  const exportForm = proxy.$refs.exportInfo.$refs.exportInfoForm;


  Promise.all([basicForm, genForm, relateForm, searchForm, listForm, dialogForm, detailForm, exportForm].map(getFormPromise)).then(res => {
    const validateResult = res.every(item => !!item);
    if (validateResult) {
      const genTable = Object.assign({}, info.value);
      genTable.columns = columns.value;
      genTable.params = {
        treeCode: info.value.treeCode,
        treeName: info.value.treeName,
        treeParentCode: info.value.treeParentCode,
        parentMenuId: info.value.parentMenuId
      };
      genTable.relates = relates.value;
      genTable.expandJson = JSON.stringify({
        "searchs":searchs.value,
        "lists":lists.value,
        "dialogs":dialogs.value,
        "exports":exports.value,
        "details":details.value,
      });
      updateGenTable(genTable).then(res => {
        proxy.$modal.msgSuccess(res.msg);
        if (res.code === 200) {
          close();
        }
      });
    } else {
      proxy.$modal.msgError("表单校验未通过，请重新检查提交内容");
    }
  });
}

function getFormPromise(form) {
  return new Promise(resolve => {
    form.validate(res => {
      resolve(res);
    });
  });
}

function close() {
  const obj = {path: "/tool/gen", query: {t: Date.now(), pageNum: route.query.pageNum}};
  proxy.$tab.closeOpenPage(obj);
}

// 取消弹窗提示按钮
function cancelDetail() {
  detailOpen.value = false;
}

/** 打开弹窗提示按钮 */
function handleDetail() {
  detailOpen.value = true;
}

function relateTableSelectChange(value) {
  console.log(value)
}

(() => {
  const tableId = route.params && route.params.tableId;

  if (tableId) {
    // 获取表详细信息
    getGenTable(tableId).then(res => {
      console.log(res.data.rows)
      columns.value = res.data.rows;
      info.value = res.data.info;
      tables.value = res.data.tables;
      relates.value = res.data.relates;
      searchs.value = JSON.parse(res.data.info.expandJson).searchs;
      exports.value = JSON.parse(res.data.info.expandJson).exports;
      lists.value = JSON.parse(res.data.info.expandJson).lists;
      dialogs.value = JSON.parse(res.data.info.expandJson).dialogs;
      details.value = JSON.parse(res.data.info.expandJson).details;


    });
    /** 查询字典下拉列表 */
    getDictOptionselect().then(response => {
      dictOptions.value = response.data;
    });
  }
})();
const fullscreen = ref(false);
function zoom(isFull){
  fullscreen.value = !isFull;
}


</script>
