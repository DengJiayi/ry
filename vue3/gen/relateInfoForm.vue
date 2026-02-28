<template>

	  <el-form ref="relateInfoForm" :model="info" :rules="rules" label-width="150px">

	  <h4 class="form-header">关联信息</h4>
	  <div v-for="(relate, index) in relates" :key="index">

	  		 <el-button type="primary" @click="deleteOne(index)">
	  		   删除此行
	  		   <i class="el-icon-arrow-down el-icon--right" ></i>
	  		 </el-button>

	   <el-row>
	  		  <el-col :span="6">
	  		    <el-form-item prop="tplCategoryadad">
	  		      <template #label>关联关系</template>
	  		      <el-select filterable v-model="relate.relateType" >
	  		        <el-option label="一对一" value="1" />
	  		        <el-option label="一对多" value="2" />
	  		        <el-option label="多对多" value="3" />
	  		      </el-select>
	  		    </el-form-item>
	  		  </el-col>

	  		  <el-col :span="6">
	  		    <el-form-item>
	  		      <template #label>
	  		        本表关联的主键
	  		        <el-tooltip content="本表关联的主键， 如：dept_id" placement="top">
	  		          <el-icon><question-filled /></el-icon>
	  		        </el-tooltip>
	  		      </template>
				  {{relate.columnName}} : {{relate.columnComment}}

	  		    </el-form-item>
	  		  </el-col>
	     <el-col :span="6">
	       <el-form-item>
	         <template #label>
	           关联表的表名
	           <el-tooltip content="关联表的表名， 如：sys_user" placement="top">
	             <el-icon><question-filled /></el-icon>
	           </el-tooltip>
	         </template>
	         {{relate.tableName}} : {{relate.tableComment}}
	       </el-form-item>
	     </el-col>
	     <el-col :span="6">
	       <el-form-item>
	         <template #label>
	           关联表的外键名
	           <el-tooltip content="关联表的外键名， 如：user_id" placement="top">
	             <el-icon><question-filled /></el-icon>
	           </el-tooltip>
	         </template>
	         {{relate.relateColumnName}} : {{relate.relateColumnComment}}
	       </el-form-item>
	     </el-col>

	   </el-row>
	   ============================================   分割线   ============================================
	   </div>

	  <h4 class="form-header">新增信息</h4>


	  <el-row>
		  <el-col :span="6">
		    <el-form-item prop="tplCategoryadad">
		      <template #label>关联关系</template>
		      <el-select filterable v-model="info.relateType" >
		        <el-option label="一对一" value="1" />
		        <el-option label="一对多" value="2" />
		        <el-option label="多对多" value="3" />
		      </el-select>
		    </el-form-item>
		  </el-col>

		  <el-col :span="6">
		    <el-form-item>
		      <template #label>
		        本表关联的主键
		        <el-tooltip content="本表关联的主键， 如：dept_id" placement="top">
		          <el-icon><question-filled /></el-icon>
		        </el-tooltip>
		      </template>
		      <el-select filterable v-model="info.columnId" placeholder="请选择">
		        <el-option
		          v-for="(column, index) in info.columns"
		          :key="index"
		          :label="column.columnName + '：' + column.columnComment"
		          :value="column.columnId"
		        ></el-option>
		      </el-select>
		    </el-form-item>
		  </el-col>
	    <el-col :span="6">
	      <el-form-item>
	        <template #label>
	          关联表的表名
	          <el-tooltip content="关联表的表名， 如：sys_user" placement="top">
	            <el-icon><question-filled /></el-icon>
	          </el-tooltip>
	        </template>
	        <el-select filterable v-model="info.subTableNameaaaaaaa" placeholder="请选择" >
	          <el-option
	            v-for="(table, index) in tables"
	            :key="index"
	            :label="table.tableName + '：' + table.tableComment"
	            :value="table.tableId"
	          ></el-option>
	        </el-select>
	      </el-form-item>
	    </el-col>
	    <el-col :span="6">
	      <el-form-item>
	        <template #label>
	          关联表的外键名
	          <el-tooltip content="关联表的外键名， 如：user_id" placement="top">
	            <el-icon><question-filled /></el-icon>
	          </el-tooltip>
	        </template>
	        <el-select filterable v-model="info.relateColumnId" placeholder="请选择">
	          <el-option
	            v-for="(column, index) in subColumns"
	            :key="index"
	            :label="column.columnName + '：' + column.columnComment"
	            :value="column.columnId"
	          ></el-option>
	        </el-select>
	      </el-form-item>
	    </el-col>

	  </el-row>
	  </el-form>

   <el-button type="primary" @click="addOne()">
     保存新的表关系
     <i class="el-icon-arrow-down el-icon--right" ></i>
   </el-button>
</template>

<script setup>
const props = defineProps({
  info: {
    type: Object,
    default: null
  },
  relates: {
    type: Array,
    default: null
  },
  tables: {
    type: Array,
    default: null
  }
});
const subColumns = ref([]);
// 表单校验
// 表单校验
const rules = ref({
  tplCategory: [{ required: true, message: "请选择生成模板", trigger: "blur" }],
  packageName: [{ required: true, message: "请输入java包路径", trigger: "blur" }],
  moduleName: [{ required: true, message: "请输入模块名", trigger: "blur" }],
  businessName: [{ required: true, message: "请输入业务名", trigger: "blur" }],
  functionName: [{ required: true, message: "请输入生成功能名", trigger: "blur" }]
});

function setSubTableColumns(value) {
  for (var item in props.tables) {
    const name = props.tables[item].tableId;
    if (value === name) {
      subColumns.value = props.tables[item].columns;
      break;
    }
  }
}


watch(() => props.info.subTableNameaaaaaaa, val => {
  setSubTableColumns(val);
});

/** 添加一行 */
function addOne() {
	props.relates.push({
		'relateType':props.info.relateType,
		'columnId':props.info.columnId,
		'relateTableId':props.info.subTableNameaaaaaaa,
		'relateColumnId':props.info.relateColumnId
	    });

}
function deleteOne(index){
	props.relates.splice(index,1);
}

</script>
