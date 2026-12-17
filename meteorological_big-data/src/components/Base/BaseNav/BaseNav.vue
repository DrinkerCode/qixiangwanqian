<template>
    <SunScene></SunScene>
    <div id="NavContent"  @mousedown.prevent="startDrag($event)" @mousemove.prevent="onDrag($event)" @mouseup.prevent="endDrag">
        <RouterLink to="/display/index">
        <div id="NavBar"  :color="Bavcolor">
            数据展示
        </div>
        </RouterLink>
        <div id="TextAroundWay">
        <div id="NavOne" @click="goDewPoint" class="Nav"><div id="NavDewPointPaper" class="NavPaper"><WindPaper :containerId="'NavDewPointCanvas'" :imageUrl="'/src/assets/img/Nav/ludian.png'"></WindPaper></div><div class="NavPaperText"><p><br><br><br><br><br><br><br>露点温度</p></div></div>
        <div id="Navtwo" @click="goLiqiuOne" class="Nav" ><div id="NavLiqiuOnePaper" class="NavPaper"><WindPaper :containerId="'NavLiqiuOneCanvas'" :imageUrl="'/src/assets/img/Nav/jiangshui1.png'"></WindPaper></div><div class="NavPaperText"><p>一小时液体沉淀深度尺寸</p></div></div>
        <div id="Navthree" @click="goWind_Direction" class="Nav"><div id="NavWind_DirectionPaper" class="NavPaper"><WindPaper :containerId="'NavWind_DirectionCanvas'" :imageUrl="'/src/assets/img/Nav/fengxiang.png'"></WindPaper></div><div class="NavPaperText"><p><br><br><br><br><br><br><br><br><br>风向</p></div></div>
        <div id="Navfour" @click="goObservation" class="Nav"><div id="NavObservationPaper" class="NavPaper"><WindPaper :containerId="'NavObservationCanvas'" :imageUrl="'/src/assets/img/Nav/guancedian.png'"></WindPaper></div><div class="NavPaperText"><p><br><br><br><br><br><br><br>观测站点</p></div></div>
        <div id="Navfive" @click="goPressure" class="Nav"><div id="NavPressurePaper" class="NavPaper"><WindPaper :containerId="'NavPressureCanvas'" :imageUrl="'/src/assets/img/Nav/haipingmianqiya.png'"></WindPaper></div><div class="NavPaperText"><p><br><br><br><br><br><br>海平面气压</p></div></div>
        <div id="Navsix" @click="goSky" class="Nav"><div id="NavSkyPaper" class="NavPaper"><WindPaper :containerId="'NavSkyCanvas'" :imageUrl="'/src/assets/img/Nav/yunliang.png'"></WindPaper></div><div class="NavPaperText"><p><br><br><br><br><br>云量覆盖状况</p></div></div>
        <div id="Navseven" @click="goTemperature" class="Nav"><div id="NavTemperaturePaper" class="NavPaper"><WindPaper :containerId="'NavTemperatureCanvas'" :imageUrl="'/src/assets/img/Nav/wendu.png'"></WindPaper></div><div class="NavPaperText"><p><br><br><br><br><br><br><br>空间温度</p></div></div>
        <div id="Naveight" @click="goStation_Id_Mapping" class="Nav"><div id="NavStation_Id_MappingPaper" class="NavPaper"><WindPaper :containerId="'NavStation_Id_MappingCanvas'" :imageUrl="'/src/assets/img/Nav/zhandianduiying.png'"></WindPaper><div class="NavPaperText"></div><p><br><br><br><br><br>站点关系对应</p></div></div>
        <div id="Navnine" @click="goWind_Speed" class="Nav"><div id="NavWind_SpeedPaper" class="NavPaper"><WindPaper :containerId="'NavWind_SpeedCanvas'" :imageUrl="'/src/assets/img/Nav/fengsu.png'"></WindPaper></div><div class="NavPaperText"><p><br><br><br><br><br><br><br><br><br>风速</p></div></div>
        <div id="Navten" @click="goLiqiuSix" class="Nav"><div id="NavLiqiuSixPaper" class="NavPaper"><WindPaper :containerId="'NavSixqiuOneCanvas'" :imageUrl="'/src/assets/img/Nav/fengxiang.png'"></WindPaper></div><div class="NavPaperText"><p>六小时液体沉淀深度尺寸</p></div></div>
        </div>
        <div id="NavChange"  @click="clickNav"></div>
    </div>
    <div id="NavBanner"></div>
</template>
<script setup lang="ts">
import WindPaper from '@/components/Scene/WindPaper.vue';
import SunScene from '@/components/Scene/Sun.vue'
import { ref, onMounted ,onBeforeUnmount} from 'vue'
import gsap from "gsap";
import { useRouter } from "vue-router";
import { color } from 'echarts';
const Bavcolor = ref('#bd4d15');
const router = useRouter();
const ContentAngle = ref(0);
let isDragging=ref(false);
let startMouseX = 0;
let isClick = ref(false);
function init (){
    gsap.to("#TextAroundWay", { rotation: 0, y: 0, duration: 2, scale: 1 });
    gsap.to("#NavBanner", { zIndex: -100, duration: 2, scale: 1, opacity: 0 });
    ContentAngle.value = 0;
    isClick.value = false;
    clearInterval(timer as unknown as number);
    timer = null;
}

//
function Gowork(navid:String){
    if(isClick.value == true){
        ContentAngle.value+=1440;
        gsap.to("#TextAroundWay", { rotation: ContentAngle.value, y:-1040, duration: 3, scale:0.25 });
        gsap.to("#NavBanner", {zIndex:9,duration:0, scale:1});
        gsap.to("#NavBanner", {duration:2, scale:1, opacity:1,});
        gsap.to("#NavChange", {y:-555,duration:3,scale:0.25});
        gsap.to("#NavChange", {rotation: ContentAngle.value, opacity:0,duration: 3});
        console.log(ContentAngle.value);
        ContentAngle.value-=360;
        isClick.value = false;
        clearInterval(timer as unknown as number); 
        timer = null; 
    }
    else{
        // 向上移动50px
        gsap.to(navid, {y:-2040, duration: 2, scale:0.01 });
        gsap.to("#NavBanner", {zIndex:9,duration:0, scale:1});
        gsap.to("#NavBanner", {duration:2, scale:1, opacity:1,});
        isClick.value = false;
        clearInterval(timer as unknown as number); 
        timer = null; 
    }
}

function goDewPoint(){
    Gowork("#NavDewPointPaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Dewpoint')
    }, 2000);

}
function goLiqiuOne(){
    Gowork("#NavLiqiuOnePaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Liquid_Precipitation_One_Hour')
    }, 2000);
}
function goLiqiuSix(){
    Gowork("#NavLiqiuSixPaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Liquid_Precipitation_Six_Hour')
    }, 2000);
}

function goObservation(){
    Gowork("#NavObservationPaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Observation_Station')
    }, 2000);
}

function goPressure(){
    Gowork("#NavPressurePaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Sea_Level_Pressure')
    }, 2000);
}
function goSky(){
    Gowork("#NavSkyPaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Sky_Condition_Code')
    }, 2000);
}
function goTemperature(){
    Gowork("#NavTemperaturePaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Spatial_Temperature')
    }, 2000);
}
function goStation_Id_Mapping(){
    Gowork("#NavStation_Id_MappingPaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Station_Id_Mapping')
    }, 2000);
}
function goWind_Direction(){
    Gowork("#NavWind_DirectionPaper");
    setTimeout(() => {
        router.push('/QxWorkSpace/Wind_Direction')
    }, 2000);
}
function goWind_Speed(){
    Gowork("#NavWind_SpeedPaper" );
    setTimeout(() => {
        router.push('/QxWorkSpace/Wind_Speed')
    }, 2000);
}
// 拖拽开始时记录初始鼠标位置
function startDrag(event: MouseEvent) {
    // alert("startDrag");
    isDragging.value = true;
    startMouseX = event.clientX;
    
}

// 拖拽过程中计算旋转角度
function onDrag(event: MouseEvent) {
    if (isDragging.value && !isClick.value) {
        const delta = event.clientX - startMouseX;
        const angleDelta = delta / 50;
        ContentAngle.value =ContentAngle.value+angleDelta; // 直接更新角度值
        startMouseX = event.clientX;
        document.getElementById("TextAroundWay")!.style.transform = `rotate(${ContentAngle.value}deg)`;
    }
}

let timer: ReturnType<typeof setInterval> | null = null;

    function clickNav() {
    if(!isClick.value){
        gsap.to("#NavChange", {duration:2,opacity:0});
        ContentAngle.value+=360;
        // 获取所有.nav类的元素，并把它的overflow属性设置为visible
        document.querySelectorAll<HTMLElement>(".NavPaperText").forEach((el) => {
            el.style.overflow = "visible";
        });
        gsap.to("#TextAroundWay", { rotation: ContentAngle.value,x:400, y:-1040, duration: 2, scale:0.4 });
        isClick.value = true;
        setTimeout(() => {
            gsap.to(".NavPaper", { opacity:0,y:0, scale:1,duration: 0 });
            gsap.to(".NavPaperText p", { opacity:1,y:0, duration: 2, scale:1 });
            gsap.to("#NavChange", {x:400, y:-540,duration:0,scale:0.3});
            gsap.to("#NavChange", {duration:1,opacity:1});
        }, 2000);
        const timer = setInterval(() => {
            ContentAngle.value += 36; 
            gsap.to("#TextAroundWay", { rotation: ContentAngle.value,x:400, y:-1040, duration: 2, scale:0.4 });
        }, 2000);

    }

}
// 拖拽结束
function endDrag() {
    isDragging.value = false;
}
onBeforeUnmount(() => {
    gsap.ticker.remove(gsap.updateRoot);
})
// 拖拽控制角度
onMounted(() => {
    ContentAngle.value+=360;
    gsap.ticker.add(gsap.updateRoot);
    gsap.fromTo("#TextAroundWay", { rotation: 360, y:-1040, duration: 2, scale:1 }, { rotation: 0, y: 0, duration: 2, scale: 1 });
    gsap.fromTo("#NavChange", {y:96,scale:1, opacity:0,duration: 2,}, {y:0,scale:1, duration: 2,opacity:1});
    
})
</script>
<style scoped>
body{
    width:120rem;
    height:67.5rem;
    overflow:hidden;
}
#NavChange{
    width:12rem;
    height:12rem;
    position:absolute;
    bottom:-6rem;
    left:54rem;
    background:white;
    border-radius:100%;
    text-align:center;
    border:2px double rgb(50,50,50);
}
#NavChange:hover{
    cursor:pointer;
}
#NavBar{
    width:10%;
    /* height: 30%; */
    color: #491805;
    font-size: 40px;
    -webkit-text-stroke: 1px white;
    font-weight: 800;
    font-family: '宋体';
    position: absolute;
    left: 2%;
    top: 2%;
    /* background-color: rebeccapurple */
}
#NavBar:hover{
    color: white;
    cursor:pointer;
}
.NavPaper{
    width:100%;
    height:100%;
    position:absolute;
    /* background:rgba(255, 255, 255, 1); */
    transition: all ease-in-out 1s;

}
.Nav:hover .NavPaper{
    transform: translateX(-1rem) translateY(-1rem);
}
#NavContent{
    width: 120rem;
    height: 67.5rem;
    position: absolute;
    top:0;
    left: 0%;
    overflow:hidden;
}
.NavPaperText{
    width: 100%;
    height:100%;
    position:absolute;
    overflow: hidden;
}
#NavBanner{
    width: 100%;
    height: 100%;
    background:rgba(255, 255, 255, 1);
    position:absolute;
    z-index: -100;
    top:0;
    opacity:0;
    transition : all  1s linear;
}
#BigAround{
    width: 140rem;
    height: 140rem;
    border-radius: 100%;
    position:absolute;
    top:50%;
}
.Nav{
    height:14.75rem;
    width:12.25rem;
    position:absolute;
    /* overflow:hidden; */
    /* background:red;
    border:1px solid #fff; */
    transform:rotate(36deg);
    border-radius:0 0 -100% -100%;
    /* box-shadow: 0px 0px 10px 10px rgba(255, 255, 255, .8); */
}
.Nav p{
    width:80%;
    /* border:1px solid white; */
    position:absolute;
    left:10%;
    text-align:center;
    font-size:88px;
    font-family:'宋体';
    color:white;
    font-weight:800;
    opacity:0;
    /* padding-bottom:20%;
    border-bottom:2px solid rgba(255, 255, 255,1); */
}
.Nav p:hover{
    color:#0C3C6E;
    cursor:pointer;
}
.NavPaper img{
    width:100%;
    height:100%;
    position: absolute;
    top: 0%;
}
/* 露点 */
#NavOne{
    right:17.3rem;
    top:-1.77rem

}
#Navten{
    left:17.3rem;
    bottom:-1.77rem;
    transform:rotate(216deg);
}
#Navtwo{
    right:-10rem;
    top:35rem;
    transform:rotate(72deg);
}
#Navnine{
    left:-10rem;
    bottom:35rem;
    transform:rotate(252deg);
}
#Navthree{
    left:60rem;
    top:-14.8rem;
    transform:rotate(0deg);
}
#Naveight{
    right:60rem;
    bottom:-14.8rem;
    transform:rotate(180deg);
}
#Navfour{
    left:-10rem;
    top:35rem;
    transform:rotate(-72deg);
}
#Navseven{
    right:-10rem;
    bottom:35rem;
    transform:rotate(108deg);
}
#Navfive{
    left:17.3rem;
    top:-1.77rem;
    transform:rotate(-36deg);
}
#Navsix{
    right:17.3rem;
    bottom:-1.77rem;
    transform:rotate(144deg);
}
#TextAroundWay{
    width: 130rem;
    height: 130rem;
    border-radius: 100%;
    position:absolute;
    top:50%;
    left:-5rem;
    /* border: 1px solid #fff; */
    /* transform:rotate(180deg); */
}
</style>
