<template>
    <div id="dewPointContainer">
        <Snow/>
        <div id="dewPointTitle">海平面气压</div>
        <img id="dewPointImg" src="@/assets/img/index/Tree.png" alt="">
        <div id="returnIndex" @click="router.push('/')" ><img src="@/assets/img/information/return.svg" alt=""></div>

        <div id="dewPointContent">
          
            <p>
                海平面气压指的是单位面积上从海平面到大气上界空气柱的重量。平均海平面气压资料是气候及天气分析研究中的一项基本资料 。
                通常情况下是温度15摄氏度（59华氏度）条件下，29.92”英寸汞柱（1013.2hPa）由本站气压推算到平均海平面上的气压值。
            </p>
            <br>
            <p>气压变化呈现周期性，冬季气压总体呈纬向分布，北高南低；夏季气压呈经向分布，东高西低。春、秋季是气压经向、纬向型变化的过渡时期。
                冬季、夏季月平均气压形势稳定，秋季、春季月平均气压形势活跃，变化较快。
                北部海域纬向气压梯度全年变化平稳，中、南部海域纬向气压梯度呈现明显季节变化，冬季纬向气压梯度达到最大值，夏季达到最小值，春季、秋季纬向气压梯度变化较快，为气压变化的过渡期。
                北部、中部、南部海域全年经向气压梯度曲线走势非常相似，经向气压梯度随时间变化的规律性较强。1～6月份经向气压梯度总体呈现递减走势；6～8月份气压梯度变化相对平稳；8～12月份经向气压梯度总体呈现递增走势。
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