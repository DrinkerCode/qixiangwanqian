<template>
    <div id="dewPointContainer">
        <Snow/>
        <div id="dewPointTitle">露点温度</div>
        <img id="dewPointImg" src="@/assets/img/index/Tree.png" alt="">
        <div id="returnIndex" @click="router.push('/')" ><img src="@/assets/img/information/return.svg" alt=""></div>

        <div id="dewPointContent">
          
            <p>露点会被用作计算引擎结冰以及出现雾的可能性，因此，对机师而言露点是一项重要数据 。
                在高露点时，一般人都会感到不适。由于高露点时气温一般都会较高、而导致人体出汗；而高露点有时亦伴随着高相对湿度、汗水挥发受阻，从而使人体过热而感到不适。
                另一方面，低露点时气温或者相对湿度会较低，任何一项都可令人体有效地散热，因而比较舒适。
                在内陆居住的人一般都会在露点到达15℃至20℃时开始感到不适；而当露点越过21℃时更会感到闷热。
                有纪录以来最高的露点是35℃，于2003年7月8日下午三时在沙特阿拉伯宰赫兰所录得。当时的气温为42.2℃，使得酷热指数高达77.7℃。
            </p>
            <img src="@/assets/img/information/dewPoint/gongsi.svg" style="width: 100%; padding-top: 2%;position: relative; right: 1%; padding: 2%; border: 1px solid black; overflow: hidden;">
            <p>“露点/露点温度Td，在空气中水汽含量不变， 保持气压一定的情况下， 
                使空气冷却达到饱和时的温度称露点温度，简称露点，单位用℃或℉表示。
                实际上也就是水蒸气与水达到平衡状态的温度。实际温度（t）与露点温度（Td）之差表示空气距离饱和的程度。
                当t>Td时，表示空气未饱和，当t=Td时，已饱和，当t小于Td时为过饱和”
            </p>
            <p>
                在空气中水汽含量不变， 保持气压一定的情况下， 使空气冷却达到饱和时的温度称露点温度， 简称露点， 其单位与气温相同。一般把0℃以上称为“露点”，把0℃以下称为“霜点”。
            </p>
            <p>
                我国空气中的温度和相对湿度的测量相当普遍，采用水银/酒精温度计测量空气温度及最低、最高温度，利用毛发湿度计测量相对湿度。而相对于这两个量的测量，露点温度的测量就有难度，虽然有露点仪可以测量，但露点仪在低温时精度和灵敏度急剧降低，而露点仪是一个比较精密复杂的仪器，对观测人员的技术水平要求很高，一旦出现操作失误和维护不当，如镜面上和空气导管内严重污染、光电探测系统灵敏度降低等，都将对测量结果带来很大的误差 。
                基于以上原因，我国台站的露点温度一般采用公式反算的形式，按照2004年版的《地面气象观测规范》，露点温度的测量是利用马格拉斯公式的转换形式。
                由于露点温度没有直接计算公式，露点温度是通过饱和水汽压公式直接反算得到的。马格拉斯公式是戈夫-格雷奇(Goff Gratch)公式的近似求解，也是一个经验公式。在此仅列出一种计算饱和水汽压的公式。
                世界气象组织( WMO) 推荐的戈夫 -格雷奇( Goff-Gratch) 公式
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