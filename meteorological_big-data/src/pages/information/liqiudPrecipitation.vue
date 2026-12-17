<template>
    <div id="dewPointContainer">
        <Snow/>
        <div id="dewPointTitle">降水</div>
        <img id="dewPointImg" src="@/assets/img/index/Tree.png" alt="">
        <div id="returnIndex" @click="router.push('/')" ><img src="@/assets/img/information/return.svg" alt=""></div>

        <div id="dewPointContent">
          
            <p>降水（precipitation），是指地面从大气中获得的水汽凝结物，自然界中发生的雨、雪、露、霜、霰、雹等现象等都属于降水的范畴。它是受地理位置、大气环流、天气系统条件等因素综合影响的产物，是水循环过程的最基本环节，又是水量平衡方程中的基本参数。
降水是自然界中发生的雨、雪、露、霜、霰、雹等现象的统称。降水是地表径流的本源，亦是地下水的主要补给来源。降水在空间分布上的不均匀与时间变化上的不稳定性又是引起洪、涝、旱灾的直接原因。城市化是影响降水的重要因子
            </p>
            <p>
                降水是云中的水分以液态或固态的形式降落到地面的现象，它包括雨、雪、雨夹雪、米雪、霜、冰雹、冰粒和冰针等降水形式。形成降水的条件有三个：①要有充足的水汽；②要使气块能够抬升并冷却凝结；③要有较多的凝结核。
当大量的暖湿空气源源不断地输入雨区，如果这里存在使地面空气强烈上升的机制，如暴雨天气系统，使暖湿空气迅速抬升，上升的空气因膨胀做功消耗内能而冷却，当温度低于露点后，水汽凝结成愈来愈大的云滴，云滴凝结增大，合并碰撞增大，相互吸引增大，上升气流不能浮托时，便造成降水。地面暖湿空气→抬升冷却→凝结为大量的云滴→降落成雨。 
人工降水就是根据自然降水形成的原理，人为补充某些形成降水的必需条件。促进云滴迅速凝结并与其他云滴碰撞合并而增大形成降水。对于不同的云，需采用不同的催化方法。
            </p>
            <p>
                中国的降水主要是由东南季风带来的，东南季风为我国带来海洋的水汽，我国东南沿海地区会最先得到东南季风带来的水汽，形成丰富的降水，也就成为了我国年降水量最为丰富的地区。西南季风也为我国带来降水，可影响到我国华南一带；当西南季风发展强盛时，也可深入到长江流域。由于我国的降水主要是由东南季风带来海洋的水汽而形成，受夏季风的影响，降水自东南沿海向西北内陆逐渐减少。我国北方的华北、东北地区相对于西北地区较近海洋，在每年7月下旬至8月上旬会进入全年中降水较多的雨季。而我国北方的西北地区由于深居内陆，距海洋遥远，成为我国年降水量最少的干旱地区。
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