<template>
    <div id="dewPointContainer">
        <Snow/>
        <div id="dewPointTitle">风向</div>
        <img id="dewPointImg" src="@/assets/img/index/Tree.png" alt="">
        <div id="returnIndex" @click="router.push('/')" ><img src="@/assets/img/information/return.svg" alt=""></div>

        <div id="dewPointContent">
          
            <p>
                风向，是指风吹来的方向。一般在测定时有不同的方法。主要分海洋、大陆、高空进行确定。利用风向可以在人们的生活、生产、建厂、农业、交通、军事等各种领域发挥积极作用。
            </p>
            <p>
                气象上把风吹来的方向确定为风的方向。因此，风来自北方叫做北风，风来自南方叫做南风。风向常以八个或十六个方位来表示。我国一般采用八个方位来预报风向的，如在方位337.5°——22.5°间吹来的风叫做北风，22.5°——67.5°间吹来的风叫东北风等等。作大范围的天气预报时，有时也可以听到偏北风、偏西风等名称的，此时是以四个方位来表示风向的，此时315°——45°间吹来的风表示偏北风；45°——135°间吹来的风叫做偏东风；135°——225°间吹来的风叫做偏南风，225°——315°间吹来的风叫做偏西风
            </p>
            <p>
                    测定风向的仪器之一为风向标，它一般离地面10-12米高，如果附近有障碍物，其安置高度至少要高出障碍物6米以上，并且指北的短棒要正对北方。风向箭头指在哪个方向，就表示当时刮什么方向的风。测风器上还有一块长方形的风压板(重型的重800克，轻型的重200克)，风压板旁边装一个弧形框子，框上有长短齿。风压板扬起所过长短齿的数目，表示风力大小。
                风向标是一种应用最广泛的风向测量装置，它有单翼型、双翼型和流线型等。风向标一般是由尾翼、指向杆、平衡器及旋转主轴4部分组成的首尾不对称的平衡装置。其重心在支撑轴的轴心上，整个风向标可以绕垂直轴自由摆动。风向标和气流方向有一定的夹角时，气流对风向标尾翼产生一个压力F。其大小正比于风标几何形状在气流方向垂直面上的投影，风标头部迎风面积小，尾翼迎风面积大，由这个压力差在垂直风标方向上的分力f产生风压力矩使风标绕垂直轴旋转，直到风标与气流平行。从风向标与固定主方位指示杆之间的相对位置就可以很容易观测出风向。
            </p>

        </div>
    </div>
</template>
<script setup lang="ts">
import { ref } from 'vue'
import Snow from '@/components/Scene/Snow.vue'
import { useRouter } from 'vue-router';

// 使用 ref 创建响应式数据
const router = useRouter()
</script>

<style scoped>

#dewPointContainer{
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0%;
    overflow: hidden;
    background-color: rgba(183, 220, 240, 1.0);
}
#dewPointTitle{
    width: 100%;
    height: 20%;
    text-align: center;
    font-size: 45px;
    font-family: '宋体';
    position: absolute;
    top: 2%;
    color: white;
    font-weight: bold;  
}
#leftimg{
    width: 20%;
    height: 20%;
    position: absolute;
    top: 2%;
    left: 2%;
}
#returnIndex{
    width: 4rem;
    height: 4rem;
    /* background-color: white; */
    position: absolute;
    left: 1rem;
    top: 1rem;
}
#returnIndex img{
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    left: 0;
}
#dewPointContent{
    width: 60%;
    height: 70%;
    position: absolute;
    top: 15%;
    left: 20%;
    border-radius: 20px;
    overflow: scroll;
    /* background-color: antiquewhite; */
    background: linear-gradient(rgb(179, 201, 209)20%,rgb(105, 180, 209));
    font-size: 25px;
    font-family: '宋体';
    font-weight: 800;
    color: rgb(16, 27, 34);
    line-height: 200%;
    text-indent: 2rem;
    padding: 2%;
    box-shadow: 5px 5px 5px 5px rgba(0, 0, 0, .5);
}
</style>