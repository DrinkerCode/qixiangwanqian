<template>
    <div id="dewPointContainer">
        <Snow/>
        <div id="dewPointTitle">风速</div>
        <img id="dewPointImg" src="@/assets/img/index/Tree.png" alt="">
        <div id="returnIndex" @click="router.push('/')" ><img src="@/assets/img/information/return.svg" alt=""></div>

        <div id="dewPointContent">
          
            <p>
                风速，是指空气相对于地球某一固定地点的运动速率，常用单位是m/s，1m/s=3.6km/h。风速没有等级，风力才有等级，风速是风力等级划分的依据。一般来讲，风速越大，风力等级越高，风的破坏性越大。风速是气候学研究的主要参数之一，大气中风的测量对于全球气候变化研究、航天事业以及军事应用等方面都具有重要作用和意义
            </p>
            <p>
                风既有大小，又有方向，因此，风的预报包括风速和风向两项。风速的大小常用风级来表示。风的级别是根据风对地面物体的影响程度而确定的。在气象上，一般按风力大小划分为十七个等级。
在天气预报中，常听到如“北风4到5级”之类的用语，此时所指的风力是平均风力；如听到“阵风7级”之类的用语，其阵风是指风速忽大忽小的风，此时的风力是指大时的风力。
其实，在自然界，风力有时是会超过12级的。像强台风中心的风力，或龙卷风的风力，都可能比12级大得多，只是12级以上的大风比较少见，一般就不具体规定级数了。
            </p>
            <p>
                飓风约翰是中太平洋有纪录以来的第三个五级飓风，并创下该海域最高的风速纪录，达280公里/小时。自1994年起，只有飓风伊欧凯在中太平洋达到五级飓风的强度，它与吉尔玛一样，拥有比约翰更低的气压但较慢的风速。台风温黛横过本港时的强度相当于美国国家飓风中心热带气旋分级中的二级台风，当时维多利亚港一度录得的平均风力达133公里/小时，最高阵风259公里/小时，而大老山亦录得时速284公里/小时的阵风纪录。台风泰培是地球纪录上最强的热带气旋台风。最高风速的热带气旋是2013年西北太平洋的台风海燕，平均风速达每小时315公里。地球表面最快的“正常的”风速达到372公里/小时，这是1934年4月12日在美国新罕布尔什州的华盛顿山记录的，但是1999年5月在俄克拉荷马州发生的一次龙卷风中，研究人员测到的最快风速达到了513公里/小时。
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