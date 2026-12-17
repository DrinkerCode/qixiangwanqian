<template>
    <div id="registerContent">
      <RouterView></RouterView>
    </div>
  </template>
  
  <script lang="ts" setup>
  import { onMounted } from 'vue';
   import { RouterView } from 'vue-router';
  
   onMounted(() => {
    console.log('//-------------用户界面挂载成功------------------');
  });
  </script>
  
  <style scoped>
  #registerContent {
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    background: url('@/assets/img/register/tianqi.png');
    font-family: '宋体';
  }

  </style>