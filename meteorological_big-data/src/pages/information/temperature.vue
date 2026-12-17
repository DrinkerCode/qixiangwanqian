<template>
    <div id="dewPointContainer">
        <Snow/>
        <div id="dewPointTitle">气温</div>
        <img id="dewPointImg" src="@/assets/img/index/Tree.png" alt="">
        <div id="returnIndex" @click="router.push('/')" ><img src="@/assets/img/information/return.svg" alt=""></div>

        <div id="dewPointContent">
          
            <p>
                气象学上把表示空气冷热程度的物理量称为空气温度，简称气温（air temperature）。国际上标准气温度量单位是摄氏度（℃）。
天气预报中所说的气温，指在野外空气流通、不受太阳直射下测得的空气温度（一般在百叶箱内测定）。最高气温是一日内气温的最高值，一般出现在14—15时；最低气温是一日内气温的最低值，一般出现日出前。
            </p>
            <p>
                天气预报中所说的气温，是在观测场中离地面1.5米高的百叶箱中的温度表上测得的，由于温度表保持了良好的通风性并避免了阳光直接照射，因而具有较好的代表性。气温的差异是造成自然景观和我们生存环境差异的主要因素之一，与我们的生活关系非常密切。
空气温度记录可以表征一个地方的热状况特征，无论在理论研究上，还是在国防、经济建设的应用上都是不可缺少的。气温是地面气象观测中的所要测定的常规要素之一。气温有定时气温（基本站每日观测4次，分别为02、08、14、20四个时次；部分测站根据实际情况，一天观测3次，分别为08、14、20三个时次。基准站每日观测24次），日最高、日最低气温。
通常人们用大气温度数值的大小，反映大气的冷热程度。我国用摄氏温标，以℃表示，读做摄氏度
            </p>
            <p>
                气温变化分日变化和年变化。
日变化，最高气温是午后2时左右，最低气温是日出前后。年变化，北半球陆地上7月份最热1月最冷，海洋上8月份最热2月份最冷；南半球与北半球相反。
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