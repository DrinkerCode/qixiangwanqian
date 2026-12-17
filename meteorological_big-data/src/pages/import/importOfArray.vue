<template>
  <div class="importContenr">

    <div @click="$router.go(-1)" style="width: 100%; font-size: 40px; padding-left: 3%;color: white;"><<<<<</div>
    <div id="importDisplayFile">
      <el-upload
    class="upload-demo"
    drag
    ref="upload"
    action="http://127.0.0.1:8099/Qx/Import/upImportData_allFile"
    multiple
    style="width: 100%; height: 100%;"
    :auto-upload="true"
    :data="{isExport}"
    :name="'fileList'"
    @success="handleSuccess"
    @error="handleError"
    
    file-list:fileList
    :limit="20"
    :on-exceed="handleChange"
  >
    <el-icon class="el-icon--upload"><upload-filled 
      /></el-icon>
    <div class="el-upload__text">
      向此处拖拽 <em>点击我上传</em>
    </div>
    <template #tip>
      <div class="el-upload__tip">
        仅支持不多于20个文件，且不超过100M
      </div>
    </template>
      </el-upload>
    </div>
    <div id="file-list">
        <div id="file-list-title">文件预览</div>
        <div id="file-list-content">
          <el-table
            :data="tableData"
            style="width: 100%;height: 100%;background-color:rgb(216, 229, 238) ;"
          >
          <el-table-column  prop="observation_date" label="观测时间" />
          <el-table-column prop="observation_day" label="观测日" />
          <el-table-column prop="observation_hour" label="观测小时" />
          <el-table-column prop="observation_month" label="观测月"/>
          <el-table-column prop="observation_year" label="观测年"/>
          <el-table-column    prop="liquid_precipitation_one_hour" label="一小时降雨量" />
          <el-table-column prop="liquid_precipitation_six_hour" label="六小时降雨量" />
          <el-table-column prop="sea_level_pressure" label="海平面压力"/>
          <el-table-column prop="sky_condition_code" label="天空覆盖代码"/>
          <el-table-column prop="spatial_temperature" label="温度"/>
          <el-table-column prop="wind_direction" label="风向"/>
          <el-table-column prop="wind_speed" label="风速"/>
          </el-table>
        </div>
        <el-button @click="submitUpload" style="width: 40%;height: 3rem; position: absolute; left:30%;top:85%" type="primary">提交</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { UploadFilled } from '@element-plus/icons-vue'
import { ref } from 'vue';
import { ElUpload, ElButton, ElMessage } from 'element-plus'; // Import ElMessage
import axios from 'axios';
import { genFileId } from 'element-plus'
import type { UploadInstance, UploadProps, UploadRawFile } from 'element-plus'
let uploadedFilesCount = 0;
const upload = ref<UploadInstance>()
const fileList= ref([]);
const isExport = ref(1); // 设置 isExport 的默认值为 1

const tableData = ref([
]);



const handleChange = () => {
  ElMessage.error('最多上传20个文件');
};

const handleSuccess = async (response: any) => {
  console.log('上传成功:', response);
  tableData.value=response.result.content;
  isExport.value = 0;
  // 处理服务器返回的成功结果
  ElMessage.success('文件上传成功'); // 使用 ElMessage.success 显示成功消息
};

const handleError = (error: Error) => {
  console.error('上传失败:', error);
  // 处理上传错误
  ElMessage.error('文件上传失败，请重试'); // 使用 ElMessage.error 显示错误消息
};


const submitUpload = () => {
  isExport.value = 1;
  console.log(upload.value);
  upload.value?.submit();
  console.log(fileList);
  isExport.value = 0;
};
</script>

<style>
.importContenr{
  width: 100%;
  height: 100%;
  position: absolute;
  background-color: rgb(156, 201, 228);
}
#file-list{
  width: 55%;
  height: 80%;
  position: absolute;
  top: 10%;
  left: 40%;
  background-color: white;
  border-radius:20px;
  box-shadow: 0 0 20px rgba(0,0,0,.5);
}
#importDisplayFile{
  width: 30%;
  height: 80%;
  position: absolute;
  left: 5%;
  top: 10%;
  background-color: rgb(216, 229, 238);
  box-shadow: 0 0 10px rgba(0,0,0,.5);
}
#file-list-content{
  width: 100%;
  height: 70%;
  position: absolute;
  top: 10%;
  background-color: rgb(216, 229, 238);
}
#file-list-title{
  width: 100%;
  font-size: 35px;
  font-family: '宋体';
  position: absolute;
  top: 2%;
  text-align: center;
  font-weight: bold;
}

.upload-demo{
  width: 100%;
  height: 100%;
  overflow: scroll;
}

</style>