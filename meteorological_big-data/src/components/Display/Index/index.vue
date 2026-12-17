<template>

  <div id="displayContainer">
    <Snow></Snow>

      <div id="MainTitle" ><img src="@/assets/img/index/titile.svg"></div>
    
   
    <div id="MiddleDisplay">
      <MapContent
       :MapUrl="'https://geo.datav.aliyun.com/areas_v3/bound/100000_full.json'" 
      :tooltip="{trigger: 'item',showDelay: 0,transitionDuration: 0.2}"
       :chinaPopulationData="chinaPopulationData" 
       :typeurl="'pie'"
       :colorAnother="['#916d34','#ca9949','#ffc53c','#ffcd4f','#ffeb78','#f8ffa4']"
       :visualMap="{
      left: 'right',
      min: 500000,
      max: 38000000,
      inRange: {
        color: [  '#916d34','#ca9949','#ffc53c','#ffcd4f','#ffeb78','#f8ffa4']
    },text: ['High', 'Low'],
      calculable: true
      }"
       :series="[{type: 'map',
       animationDurationUpdate: 1000,
             universalTransition: true,
       roam: false,map: 'ChinaMap',emphasis: {label: {show: true}},}]"
  />
  </div>
  <div id="IndexNav">
    <!-- color: [  '#916d34','#ca9949','#ffc53c','#ffcd4f','#ffeb78','#f8ffa4'], -->
    <div id="sqf-container">
        <div class="sqf-swiper" id="DewPoint" @click="goPage('#DewPoint')" style="background-color: #699db1">
          露点温度
        </div>
        <div class="sqf-swiper" id="LiquidDeposition" @click="goPage('#LiquidDeposition')" style="background-color: #73abc1">
          降水
        </div>
        <div class="sqf-swiper" id="Pressure" @click="goPage('#Pressure')" style="background-color: #7bb8cf">
          海平面压力
        </div>
        <div class="sqf-swiper" id="Cloud" @click="goPage('#Cloud')" style="background-color: #80bed6;">
          云量
        </div>
        <div class="sqf-swiper" id="Temperature" @click="goPage('#Temperature')" style="background-color: #87c8e3;">
          气温
        </div>
        <div class="sqf-swiper" id="WindDirection" @click="goPage('#WindDirection')" style="background-color: #8dd1ec;">
          风向
        </div>
        <div class="sqf-swiper" id="WindSpeed" @click="goPage('#WindSpeed')" style="background-color: #92d9f5;">
          风速
        </div>
    </div>
  </div>
  <div id="RightDisplay1" class="displaySmall">
    <temperatureMain/>
  </div>
  <div id="RightDisplay2" class="displaySmall">
    <airMain  />
  </div>
  <div id="leftDisplay1" class="displaySmall">
    <TreeMain  />
  </div>
  <div id="leftDisplay2" class="displaySmall">
    <detailofQx  />
  </div>
  <div id="MiddlleSmallBox">
    <div class="middleSmall">
      <QiWenEchart/>
    </div>
  </div>
  <div id="VideoBox" @click="playVideo()" >
          <p style="width: 80%; text-align: center;font-weight: 800; background-color: rgba(255, 255, 255, 0.5);position: absolute;left:-5%;top:-8%">点击向下</p>
    <img src="@/assets/img/register/mogu.png" alt="">
  </div>
  <div id="videoContent" :style="{display:display}">
    <div id="videoMain"><video preload="auto" ref="myVideo" loop  src="@/assets/video/qixiang.mp4"></video></div>
    <div id="close" @click="playVideo()">X</div>
    <div id="VideoNav">
      <div id="Nav-index" class="videoNav" @click="$router.go(-1)">返回</div>
      <RouterLink to="/community"><div id="Nav-community" class="videoNav">社区</div></RouterLink>
      <RouterLink to="/My"><div id="Nav-ChangeMySelf" class="videoNav">我的</div></RouterLink>
      <RouterLink to="/Policy"><div id="Nav-Policy" class="videoNav">政策</div></RouterLink>
      <RouterLink to="/user/login"><div id="Nav-unLogin" class="videoNav">退出登录</div></RouterLink>
    </div>
  </div>
  </div>
  <div id="Whiteback" style="width: 100%; height: 100%; background-color: #fff; opacity: 0; position: absolute; z-index: -1; transition: all 0.5s linear;   overflow: hidden;">
    <div id="LoddingText" style="width: 100%; text-align: center; font-size: 5rem;padding-top: 25rem; font-family: '宋体';color: #7bb8cf;">页面加载中...</div>
    <div id="LoddingImg" style="width: 620px; height: 620px; position: absolute; left: 32.5%; top: 40%;"><img src="@/assets/img/home/lodding/lodding.gif" style="width: 100%; height: 100%;position: absolute;"></div>
  </div>
  
</template>

<script setup lang="ts">
import Snow from '@/components/Scene/Snow.vue'
import MapContent from '@/components/Echart/Map/ChangeMap.vue'
import LineContent from '@/components/Echart/line/Stackedline.vue'
import temperatureMain from '@/components/Echart/line/TotalLine.vue'
import airMain from '@/components/Echart/line/airMain.vue'
import TreeMain from '@/components/Echart/Map/TreeMain.vue'
import detailofQx from '@/components/Echart/line/detailofQx.vue'
import QiWenEchart from '@/components/Echart/TQ/QIWEN.vue'
import { onMounted,ref,reactive,onUnmounted} from 'vue'
import gsap from 'gsap';
	import { ScrollTrigger } from 'gsap/ScrollTrigger';
import * as echarts from 'echarts';
import { useRouter } from "vue-router";
import * as three from 'three';
import axios from 'axios';
import { ElMessage } from 'element-plus';


const router = useRouter();
const myVideo = ref<HTMLVideoElement>();
let VideoStatue=0
onUnmounted(() => {
    // three.TWEEN.removeAll();
		gsap.ticker.remove(gsap.updateRoot);
    // echarts.dispose();
    // echarts.init();
})
onMounted(() => {
  gsap.ticker.add(gsap.updateRoot);
})
// 退出登录
function unlogin(){
  axios.post('http://localhost:8099/Qx/Login/userLoginOut',{
      name:VideoStatue
  },{
    headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
  }
).then((res)=>{
    router.replace('/user/login');
    console.log(res.data);
  }).catch((err)=>{
    // console.log(err.response.data.message);
    ElMessage.error(err.response.data.message);
  })
}


// 跳转子界面函数
function goPage(Object:string){
  console.log(Object);
  goPageAnimation(Object);
  setTimeout(() => {
    if(Object=='#DewPoint'){
      router.replace('/display/DewPoint');
    }
    if(Object=='#LiquidDeposition'){
      router.replace('/display/LiquidDeposition');
    }
    if(Object=='#Pressure'){
      router.replace('/display/seaPressureVue');
    }
    if(Object=='#Cloud'){
      router.replace('/display/cloud');
    }
    if(Object=='#Temperature'){
      router.replace('/display/temperature');
    }
    if(Object=='#WindDirection'){
      router.replace('/display/winddirectionVue');
    }
    if(Object=='#WindSpeed'){
      router.replace('/display/WindSpeed');
    }
  }, 3000);
}
// 跳转子界面动画
function goPageAnimation(ObjectStyle:string) {
  gsap.to(ObjectStyle, { x: 0, y:-1040, duration: 1, scale:1});
  gsap.to('#Whiteback', { x: 0, y:0,opacity:1, zIndex:999, duration: 1, scale:1});
}
// 视频播放函数
function playVideo() {
  if (VideoStatue==0) {
    myVideo.value!.play();
    display.value='block';
    VideoStatue=1;
  }
  else {
    myVideo.value!.pause();
    display.value='none';
    VideoStatue=0;
  }
}
const display = ref('none');
// middel数据
var chinaPopulationData = reactive([
  { name: '北京市', value: 23600000 },
  { name: '天津市', value: 16800000 },
  { name: '河北省', value: 77500000 },
  { name: '山西省', value: 39600000 },
  { name: '内蒙古自治区', value: 27100000 },
  { name: '辽宁省', value: 43700000 },
  { name: '吉林省', value: 27400000 },
  { name: '黑龙江省', value: 38300000 },
  { name: '上海市', value: 24200000 },
  { name: '江苏省', value: 80700000 },
  { name: '浙江省', value: 57300000 },
  { name: '安徽省', value: 61300000 },
  { name: '福建省', value: 39400000 },
  { name: '江西省', value: 46600000 },
  { name: '山东省', value: 100400000 },
  { name: '河南省', value: 96100000 },
  { name: '湖北省', value: 59200000 },
  { name: '湖南省', value: 68600000 },
  { name: '广东省', value: 113400000 },
  { name: '广西壮族自治区', value: 50100000 },
  { name: '海南省', value: 9440000 },
  { name: '重庆市', value: 31020000 },
  { name: '四川省', value: 83720000 },
  { name: '贵州省', value: 36200000 },
  { name: '云南省', value: 48600000 },
  { name: '西藏自治区', value: 3500000 },
  { name: '陕西省', value: 38760000 },
  { name: '甘肃省', value: 26470000 },
  { name: '青海省', value: 5980000 },
  { name: '宁夏回族自治区', value: 7200000 },
  { name: '新疆维吾尔自治区', value: 24870000 },
  { name: '台湾省', value: 23500000 },
  { name: '香港特别行政区', value: 7500000 },
  { name: '澳门特别行政区', value: 680000 }
]);
</script>
<style scoped>
*{
  scroll-behavior: smooth;
}
#displayContainer{
  width: 100%;
  height: 100%;
  /* background-color: #b11919; */
  position: absolute;
  left: 0%;
  top: 0%;
  background-color: rgba(183, 220, 240, 1.0);
  overflow: hidden;
}

#MiddleDisplay{
  width: 50rem;
  height: 40rem;
  position: absolute;
  left: 35rem;
  top: 10rem;
  /* background-color: rgba(255, 255, 255, 0.479); */
  /* background-color: aquamarine */
  /* background-color: rebeccapurple */
}


.displaySmall{
  width: 30rem;
  height: 30rem;
  position: absolute;
  /* background-color: aquamarine */
}


#RightDisplay1{
  left: 88rem;
  top: 2rem;
  /* background-color: rebeccapurple */
}
#RightDisplay2{
  left: 88rem;
  top: 35rem;
  /* background-color: rebeccapurple */
}
#leftDisplay1{
  left: 2rem;
  top: 2rem;
  /* background-color: rebeccapurple */
}
#leftDisplay2{
  width: 60rem;
  height: 15rem;
  left: 2rem;
  top: 50rem;
  /* background-color: rebeccapurple */
}
#MainTitle img{
  width: 100%;
  height: 100%;
  position: absolute;
  top: 0;
  left: 0;
}
#MainTitle{
  width: 50rem;
  height: 20rem;
  position: absolute;
  left: 35rem;
  top: -5rem;
}
.navItem{
  width: 100%;
  height: 2rem;
  position: relative;
  font-size: 1rem;
  color: white;
  text-align: center;
  border-bottom: 2px solid rgba(255, 255, 255, 0.479);
}
.middleSmall{
  width: 15rem;
  height: 20rem;
  /* background-color: rebeccapurple; */
  position: relative;
  float: left;
  margin-left: 4%;
  top:20%;
}
#VideoBox{
  width: 9rem;
  height: 10rem;
  position: absolute;
  left: 110rem;
  bottom: -2rem;
  transition: all ease-in-out 0.8s;
  animation: mymove 3s infinite ;
  /* background-color: rgba(255, 255, 255, 0.479); */
}
#VideoBox:hover{
  width: 10rem;
  height: 11rem;
  left: 109rem;
  bottom: -1rem;
  cursor: pointer;
}
#VideoBox img{
  width: 100%;
  height: 100%;
  position: absolute;
  top: 0;
  left: 0;
  object-fit: fill;
}
#VideoNav{
  width: 20% ;
  height: 60%;
  position: absolute;
  /* background-color: red; */
  left: 72.5%;
  top:13%
}
.videoNav{
  padding-top: 17.5%;
  width: 80%;
  height: 25%;
  position: relative;
  color: white;
  text-align: center;
  font-family: '宋体';
  font-weight: 800;
  font-size: 2rem;
}
.videoNav:hover{
  color: rgba(0, 0, 0, 0.781);
  background-color: rgba(255, 255, 255, 0.479);
  cursor: pointer;
}
#MiddlleSmallBox{
  width: 30rem;
  height: 12rem;
  position: relative;
  float: left;
  margin-left: 1rem;
  left: 60rem;
  top: 47rem;
  /* background-color: aqua; */
}

#videoContent{
  width: 100%;
  height: 100%;
  position: absolute;
  top: 0;
  left: 0;
  background-color: rgba(87, 83, 83, 0.856);
}
#videoMain{
  width: 60%;
  height: 60%;
  position: absolute;
  top: 20%;
  left: 5%;
  background-color: rgba(255, 255, 255, 0.479);
}
#videoMain video{
  width: 100%;
  height: 100%;
  object-fit: fill;
}
#close{
  width: 2rem;
  height: 2rem;
  position: absolute;
  top: 2rem;
  right: 4rem;
  font-size: 3rem;
}
#close:hover{
  color: white
}
#sqf-container {
    width: 100%;
    height: 100%;
    /* background-color: black; */
}

/*  露点
    液体一小时沉积
    液体六小时沉积
    天空云量覆盖情况
    海平面压力
    空间温度
    风速
    风向
*/
.sqf-swiper{
    width: 3.67rem;
    height: 15rem;
    /* border-right: 1px solid black; */
    float: left;
    font-size: 2.0rem;
    text-align: center;
    font-family: '宋体';
    padding-top: 8%;
    font-weight: 800;
    color: rgb(0, 0, 0);
    position: relative;
    clip-path: polygon(0% 15%, 15% 15%, 15% 0%, 85% 0%, 85% 15%, 100% 15%, 100% 85%, 85% 85%, 85% 100%, 15% 100%, 15% 85%, 0% 85%);
    transition: all ease-in-out 1s;
}
.sqf-swiper:hover{
  color: white;
  transform: translateY(-1rem);
    cursor: pointer;
}
#IndexNav{
  width: 30rem;
  height: 15rem;
  position: absolute;
  left: 5rem;
  top: 34rem;
  /* border: 5px solid rgba(255, 255, 255, 0.479); */
  border-radius: 30rpx;
  /* overflow: scroll; */
}

@keyframes mymove {
  0% {
    width: 9rem;
    bottom: -3rem;
  }
  50%{
    width: 12rem;
    bottom: -1rem;
  }
  100% {
    width: 9rem;
    bottom: -3rem;
  }
}
</style>