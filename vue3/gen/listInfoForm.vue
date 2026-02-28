<template>

  <el-form ref="listInfoForm" :model="info" :rules="rules" label-width="150px">
    <div style="">
      <el-table :data="lists">
        <el-table-column fixed="left" label="名称" align="left" header-align="left" prop="columnComment" width="130"/>
        <el-table-column fixed="right" label="操作" align="center" class-name="small-padding fixed-width" width="150">
          <template #default="scope">
            <el-button link type="primary" @click="setQueryDel(scope.$index)">删除</el-button>
            <el-button link type="primary" @click="moveTop(scope.$index)">上移</el-button>
            <el-button link type="primary" @click="moveBottom(scope.$index)">下移</el-button>
          </template>
        </el-table-column>
      </el-table>

    </div>
    <h4 class="form-header"></h4>
    <div>点击按钮添加至末尾，若什么都不选，则按默认顺序</div>
    <div style="">
      <div v-for="(column, index) in columns" :key="index">

        <div v-if="column.isList==1">
          <el-button style="margin-left: 20px;" @click="setQueryIndex(column)">{{ column.columnComment }}</el-button>
        </div>
      </div>
    </div>


  </el-form>
</template>

<script setup>

const props = defineProps({
  info: {
    type: Object,
    default: null
  },
  columns: {
    type: Array,
    default: null
  },
  lists: {
    type: Array,
    default: null
  },
  tables: {
    type: Array,
    default: null
  }
});
// 表单校验
const rules = ref({});


function setQueryDel(index) {
  props.lists.splice(index, 1)
}

function moveTop(index) {
  if (index !== 0) {

    var aa = props.lists[index];
    var bb = props.lists[index - 1];
    props.lists[index] = bb;
    props.lists[index - 1] = aa;
  }
}

function moveBottom(index) {
  if (index !== props.lists.length) {
    var aa = props.lists[index];
    var bb = props.lists[index + 1];
    props.lists[index] = bb;
    props.lists[index + 1] = aa;
  }
}

function setQueryIndex(column) {
  var have = false;
  for (var i = 0; i < props.lists.length; i++) {
    if (props.lists[i].columnId == column.columnId) {
      have = true;
      break;
    }
  }
  if (!have) {
    props.lists.push(column);
  }

}

</script>
