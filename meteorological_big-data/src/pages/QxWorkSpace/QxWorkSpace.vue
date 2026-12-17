<template>
    <div id="BackBody">
      <Snow/>
      <div @click="$router.go(-1)" style="width: 100%; font-size: 40px; padding-left: 3%;color: white; position: absolute; z-index: 999;"><<<<<</div>
     <img src="@/assets/img/skyCode/haibaotitle.png"  id="QXmage">
     <img src="@/assets/img/skyCode/biaoti.png"  id="QXTitle">
    
     <div id="QxWorkSpace">
      <!-- <BaseController></BaseController> -->
      <RouterView></RouterView>
    </div>
   </div>
   </template>
   <script setup lang="ts">
     import { RouterView} from 'vue-router';
    import BaseController from '@/components/Base/Controller/Controller.vue';
   import Snow from '@/components/Scene/Snow.vue';
     import SnowScene from '@/components/Scene/Snow.vue'
      import {useRouter} from 'vue-router'
      const router = useRouter()
   </script>
   <style scoped>
   #BackBody {
    background-color: rgba(183, 220, 240, 1.0);
     width: 100%;
     height: 100%;
     position: absolute;
     top: 0;
     overflow: hidden;
   }
   #QXImage{
     height: 100%;
     position: absolute;
     left: 0;
     top: 0;
   }
   
   #QXTitle{
     height: 100%;
     position: absolute;
     right: 0;
     top: 0;
   }
   #QxWorkSpace{
     width: 70%;
     height: 80%;
     position: absolute;
     left: 15%;
     top: 10%;
     background: linear-gradient(rgba(255, 255, 255, 0.8),rgba(255, 255, 255, 0.5));
     backdrop-filter: blur(10px);
     border-radius: 40px;
   }
   </style>