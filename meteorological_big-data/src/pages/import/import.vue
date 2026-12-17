<template>
  <el-upload
    drag
    action="http://127.0.0.1:8099/Qx/Import/upImportData_allFile"
    multiple
    :before-upload="handleBeforeUpload"
>
    <el-icon class="el-icon--upload"><upload-filled /></el-icon>
    <div class="el-upload__text">
      Drop file here or <em>click to upload</em>
    </div>
    <template #tip>
      <div class="el-upload__tip">
        jpg/png files with a size less than 500kb
      </div>
    </template>
  </el-upload>
  <div id="SubmitFile">    
  <el-button type="primary" @click="SumitForm">
    Upload<el-icon class="el-icon--right"><Upload /></el-icon>
  </el-button>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { UploadFilled } from '@element-plus/icons-vue'
import axios from 'axios'
const fileListRef = ref<File[]>([])
// 文件更新队列方法
function handleBeforeUpload(file: File) {
  fileListRef.value.push(file)
  return false
}
//文件上传方法
function SumitForm() {
  const formData = new FormData()
  for (const file of fileListRef.value) {
    formData.append('file', file)
  }
  for (let i = 0; i < fileListRef.value.length; i++) {
    formData.append('fileList', fileListRef.value[i], fileListRef.value[i].name)
  }

  axios.post('http://127.0.0.1:8099/Qx/Import/upImportData_allFile', formData).then((response) => {
    // 处理响应数据...
  }).catch((error) => {
    console.log(error);
  });
}
</script>