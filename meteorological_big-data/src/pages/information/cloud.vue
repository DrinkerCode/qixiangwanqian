<template>
    <div id="dewPointContainer">
        <Snow/>
        <div id="dewPointTitle">云量</div>
        <img id="dewPointImg" src="@/assets/img/index/Tree.png" alt="">
        <div id="returnIndex" @click="router.push('/')" ><img src="@/assets/img/information/return.svg" alt=""></div>

        <div id="dewPointContent">
          
            <p>云量（ cloud amount），是指云遮蔽天空视野的成数。估计云量的地点必须能见全部天空，当天空部分地为障碍物如山、房屋等所遮蔽时，云量应从未被遮蔽的天空部分中估计；如果一部分天空为降水所遮蔽，这部分天空应作为被产生降水的云遮蔽来看待。
云量观测包括总云量、低云量。总云量是指观测时天空被所有的云遮蔽的总成数，低云量是指天空被低云族的云所遮蔽的成数，均记整数。估计云量的地点应尽可能见到全部天空，当部分天空为障碍物（如山、房屋等）所遮蔽时，云量应从未被遮蔽的天空中估计；如果一部分天空为降水所遮蔽，这部分天空应为被产生降水的云所遮蔽。
            </p>
            <p>
                云量，是指云块占据天空的面积，云量观测包括总云量、低云量。总云量是指观测时天空被所有云遮蔽的总成数， 低云量是指天空被低云族的云所遮蔽的成数， 均记整数。
                通常将整个天空划分为10等份，碧空无云或被云遮蔽不到0.5份时，云量为“0” ；云遮盖天空一半时，云量为 “5” 。云量多时，估计露出的蓝天，再推算出云量。
            </p>
            <p>
                城市大气中因凝结核多，低空的热力湍流和机械湍流又比较强，因此其低云量和以低云量为标准的阴天日数（低云量≥8 的日数）远比郊区多。据上海近十年（1980—1989 年）统计，城区平均低云量为4.0，郊区为2.9。城区一年中阴天（低云量≥8）日数为60 天而郊区平均只有31 天，晴天（低云量≤2）则相反，城区为132 天而郊区平均却有178 天。欧美大城市如慕尼黑、布达佩斯和纽约等亦观测到类似的现象。
城市大气中因污染物和低云量多，使日照时数减少，太阳直接辐射（S）大大削弱，而因散射粒子多，其太阳散射辐射（D）却比干洁空气中为强。在以D/S 表示的大气混浊度（又称混浊度因子turbidity foctor）的地区分布上，城区明显大于郊区。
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