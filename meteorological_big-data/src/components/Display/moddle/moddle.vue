<template>
    <div id="displayContent">
        <div id="displayContent_left">
        </div>
        <div id="displayContent_right">
            <div id="displayPage1" class="displayPage">1</div>
            <div id="displayPage2" class="displayPage">2</div>
        </div>
        <div id="displayNav">
			<a href="#displayPage1"><div class="Nav">1</div></a>
			<a href="#displayPage2"><div class="Nav">2</div></a>
		</div>
		<div id="returnIndex" @click="router.push('/display/index')" ><img src="@/assets/img/information/return.svg" alt=""></div>
    </div>
</template>
<script setup lang="ts">
import * as echarts from 'echarts'
import { ref, onMounted,onUnmounted,reactive } from 'vue'
import { useRouter } from 'vue-router';
// 使用 ref 创建响应式数据
const router = useRouter()
</script>
<style scoped>
	*{
		scroll-behavior: smooth;
	}
    #displayContent{
        width: 100%;
        height: 100%;
        overflow: hidden;
        position: absolute;
        left: 0%;
        top: 0%;
        background-color: rgb(240, 250, 255);
        overflow: hidden;
    }
    #displayContent_left{
        width: 20%;
        height: 100%;
        float: left;
        position: absolute;
        left: 0%;
        top: 0%;
        background-color: rgba(151, 211, 245, 0.39);
    }
    #displayContent_right{
        width: 80%;
        height: 100%;
        float: left;
        position: absolute;
        left: 20%;
        top: 0%;
        overflow: hidden;
    }
    .displayPage{
        width: 100%;
        height: 100%;
        position: relative;
        left: 0%;
        top: 0%;
        /* background-color: rebeccapurple; */
    }
    .Nav{
		width:3rem;
		height: 3rem; 
		position: relative;
		left: 0.9rem;
		border: 1px solid black;
		background-color: rgba(255, 255, 255, 0.623);
		margin-top: 33%;
		font-size: 25px;
		text-align: center;
		padding-top: 10%;
	}
	.Nav:hover{
		background-color: rgba(255, 209, 209, 0.801);
	}
    #displayNav{
        width: 4%;
		height: 10rem;
		position: absolute;
		border: 1px solid black;
		/* background-color: red; */
		top: 45%;
		left: 22%;
    }
    #displayPage1{
        width: 100%;
        height: 100%;
        /* background-color: rgba(255, 16, 16, 0.623); */
    }
    #returnIndex{
    width: 4rem;
    height: 4rem;
    /* background-color: white; */
    position: absolute;
    left: 1rem;
    top: 1rem;
	/* z-index: 999; */
}
#returnIndex img{
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    left: 0;
}

</style>