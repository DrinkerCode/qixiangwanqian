<script lang="ts" setup>
	// 导入模块
	import { onMounted, ref,onUnmounted } from 'vue'
	import gsap from 'gsap';
	import { ScrollTrigger } from 'gsap/ScrollTrigger';
	import Lenis from '@studio-freight/lenis'
	import { useRouter } from 'vue-router';
	
	const router = useRouter()
	
	const lenis = new Lenis()
	function raf(time: any) {
	    lenis.raf(Number(time));
	    requestAnimationFrame(raf);
	  }
	onMounted(() => {
		// 挂载
		// lenis.on('scroll', ScrollTrigger.update)
		gsap.registerPlugin(ScrollTrigger);
		// lenis.start()
	})
	onUnmounted(() => {
		gsap.ticker.remove(gsap.updateRoot);
	    lenis.destroy()
	// 卸载
		console.log('组件卸载')
	})
	requestAnimationFrame(raf)
	// lenis.on('scroll', ScrollTrigger.update)
	// 在组件挂载完成后设置动画
	onMounted(() => {
		gsap.ticker.add(gsap.updateRoot);
		// 云1
		 gsap.fromTo('#BackCloud1', { x:1300,y: 0, opacity: 1,scale: 1}, {x:0,y: 200, opacity: 1, duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 0%',  scrub: 6 } });
		// 云2
		 gsap.fromTo('#BackCloud2', { x:-400,y: 0, opacity: 1,scale: 1}, {x:0,y: 200, opacity: 0.6, duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 10%', scrub: 2 } });
		//云3
		 gsap.fromTo('#BackCloud3', { x:0,y: 0, opacity: 1,scale: 1}, {x:-500,y: 100, opacity: 0.8, scale: 1.3,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 20%', scrub: 4 } });
		//水雾
		 gsap.fromTo('#BackWaterpul', { x:0,y: 0, opacity: 1,scale: 1}, {x:0,y: 500, opacity: 0.8, scale: 1.8,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 90%', scrub: 4 } });
		//鸟
		 gsap.fromTo('#Backbird', { x:-600,y: 500, opacity: 1,scale: 1}, {x:400,y: 0, opacity: 1, scale: 1,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 2%', scrub: 4 } });
		//鸟2
		//  gsap.fromTo('#Backbird2', { x:1800,y: 500, opacity: 1,scale: 1}, {x:0,y: 0, opacity: 1, scale: 1,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 45%', scrub: 4 } });
		//鸟3
		//鸟4
		gsap.fromTo('#Backbird4', { x:0,y: 500, opacity: 0.6,scale: 1}, {x:-2000,y: 800, opacity: 0.6, scale: 0.5,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 50%', scrub: 7 } });
		//鸟5
		gsap.fromTo('#Backbird5', { x:0,y: 0, opacity: 0.6,scale: 1}, {x:2000,y: -1000,opacity: 0.6, scale: 0.8,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 0%', scrub: 1 } });
		


		// 导航界面
		gsap.fromTo('#NavDewPoint', { x:-500,y: -400, opacity: 1,scale: 1}, {x:0,y: 0, opacity: 1, scale: 1,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 0%', scrub: 1 } });
		gsap.fromTo('#NavLiquid', { x:-300,y: 200, opacity: 1,scale: 1}, {x:0,y: 0, opacity: 1, scale: 1.3,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 0%', scrub: 5 } });
		// gsap.fromTo('#NavPressure', { x:-200,y: -200, opacity: 1,scale: 1}, {x:0,y: 0, opacity: 1, scale: 1.2,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 0%', scrub: 2 } });
		gsap.fromTo('#NavPressure2', { x:300,y: -200, opacity: 1,scale: 1}, {x:0,y: 0, opacity: 1, scale: 0.8,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 0%', scrub: 3 } });
		gsap.fromTo('#NavWind', { x:300,y: 200, opacity: 1,scale: 1}, {x:0,y: 0, opacity: 1, scale: 1.1,duration: 1, scrollTrigger: { trigger: '#indexContent', start: 'top 0%', scrub: 4 } });
		// gsap.fromTo('#NavWind2', { x:300,y: -400, opacity: 1,scale: 1}, {x:-200,y: 0, opacity: 1, scale: 0.8,duration: 0.3, scrollTrigger: { trigger: '#indexContent', start: 'top 0%', scrub: 5 } });
	});
		
	function goLogin() {
		router.replace('/User/Login')
	}

</script>
<template>
<div id="indexContent">
	<div id="BackBoxTree">
		<img id="BackGround" src="@/assets/img/index/diban.png" alt="">

		<img id="BackTree" src="@/assets/img/index/Tree.png" alt="">
		
		<img id='BackWaterpul' src="@/assets/img/index/shuiwu.png" alt="">
		<img id="BackSomeFlower" src="@/assets/img/index/huacon.png" alt="">
		<img id="BackCloud1" src="@/assets/img/index/yun1.png" alt="">
		<img id="BackCloud2" src="@/assets/img/index/yun2.png" alt="">
		<img id="BackCloud3" src="@/assets/img/index/yun3.png" alt="">
		<img id="Backbird" src="@/assets/img/index/bird-L.gif" alt="">
		<!-- <img id="BackTitle" src="@/assets/img/index/title.png" alt=""> -->

		<!-- <img id="Backbird3" src="@/assets/img/index/bird-L2.gif" alt=""> -->
		<img id="Backbird4" src="@/assets/img/index/bird-R.gif" alt="">
		<img id="Backbird5" src="@/assets/img/index/bird-L.gif" alt="">
	</div>
	<div id="QxIndexBox">
		<div id="firstPage" class="QxPage">
			<div id="QXindexFirstText"><img src="@/assets/img/index/titile.svg" alt=""></div>
		</div>
		<div id="SecondPage" class="QxPage">
			<div id="QXindexSecondText" class="indexText">
				<div id="QXindexSecondTitle"><img src="@/assets/img/index/jianjieTitle.png" alt=""></div>
				<p>	气象，通常是指发生在地球大气层中的各种物理现象和过程。这些现象包括云、雨、雪、风、雷电、气温和气压等，它们共同构成了我们所熟知的天气。它通常用来描述短期的大气变化，比如今天的气候或者明天的天气。气象学是一门研究大气现象及其规律的科学，它深入探究大气的物理性质、化学成分以及运动规律等方面。
					气象学的研究范围广泛，涉及大气圈的各个方面。这包括但不限于对大气温度、湿度、气压、风速和风向等参数的测量和分析；对降水、雾、霾、冰雹等现象的观测和研究；对大气环流、气候变化以及极端气候事件的预测和预警等等。
				</p>
			</div>
		</div>
		<div id="ThirdPage" class="QxPage">
			<!-- 露点温度 -->
			<RouterLink to="/dewpointinformation">
				<div id="NavDewPoint" class="NavLi">
				<div id="NavDewPointContent">
					<img src="@/assets/img/index/bird-L.gif" alt="">
				</div>
				<div id="NavDewPointTitle" class="NavTitle">露点温度</div>
			</div>
			</RouterLink>
			<!--液体沉淀深度 -->
			<RouterLink to="/liqiudPrecipitationInformationVue">
			<div id="NavLiquid" class="NavLi">
				<div id="NavLiquidContent">
					<img src="@/assets/img/index/bird-L.gif" alt="">
				</div>
				<div id="NavLiquidTitle" class="NavTitle">降水</div>
			</div>
			</RouterLink>
			<!-- 海平面气压 -->
			<RouterLink to="/seaPressureInformationVue">
			<div id="NavPressure" class="NavLi">
				<div id="NavPressureTitle" class="NavTitle">海平面压力</div>
				<div id="NavPressureContent">
					<img src="@/assets/img/index/bird-sl.gif" alt="">
				</div>

			</div>
			</RouterLink>
			<!-- 云量 -->
			<RouterLink to="/cloudVue">
			<div id="NavPressure2" class="NavLi">
				<div id="NavPressure2Content">
					<img src="@/assets/img/index/bird-R.gif" alt="">
				</div>
				<div id="NavPressure2Title" class="NavTitle">云量</div>
			</div>
			</RouterLink>
			<!-- 风向 -->
			<RouterLink to="/winddirectionInformationVue">
			<div id="NavWind" class="NavLi">
				<div id="NavWindContent">
					<img src="@/assets/img/index/bird-R.gif" alt="">
				</div>
				<div id="NavWindTitle" class="NavTitle">风向</div>
			</div>
			</RouterLink>
			<!-- 风速 -->
			<RouterLink to="/windspeedInformationVue">
			<div id="NavWind2" class="NavLi">
				<div id="NavWind2Title" class="NavTitle">风速</div>
				<div id="NavWind2Content">
					<img src="@/assets/img/index/bird-s.gif" alt="">
			</div>
			
			</div>
			</RouterLink>
			<RouterLink to="/temperatureInformationVue">
			<div id="NavTemplate" class="NavLi">
				<div id="NavTemplateTitle" class="NavTitle">气温</div>
				<div id="NavTemplateContent">
					<img src="@/assets/img/index/bird-sl.gif" alt="">
				</div>
			</div>
			</RouterLink>
		</div>
		<div id="FourthPage" class="QxPage">
			<div id="GoLogin" @click="goLogin">
				<img src="@/assets/img/index/xiaomogu.png" alt="">
				<p style="width: 100%; text-align: center;color: white;font-size: 50px;font-weight: 800;font-family: '宋体'">登录</p>
			</div>
		</div>
	</div>
</div>

</template>
<style scoped>
.NavLi{
	width:11.75rem;
	height:11.75rem;
	font-size: 28px;
	text-align: center;
	font-family: '宋体';
	font-weight: 700;
	z-index: 9;
	/* background-color: rebeccapurple; */
}
.NavLi:hover{
	cursor: pointer;
}

#NavDewPoint{
	position: absolute;
	top: 50%;
	left: 8%;
}
#NavLiquid{
	position: absolute;
	top: 70%;
	left: 25%;
}
#NavPressure{
	position: absolute;
	top: 15%;
	left: 15%;
	z-index: 9;
}
#GoLogin{
	width: 30rem;
	height: 40rem;
	position: absolute;
	left: 25%;
	bottom: 45%;
	z-index: 9;
	transition: all 1s linear;
	/* background-color: rebeccapurple; */
}
#GoLogin :hover{ 
	width: 31rem;
	height: 41rem;
	left: 24%;
	bottom: 44%;
	cursor: pointer;
}
#GoLogin img{
	width: 100%;
	height: 100%;
	transition: all 1s linear;
}
#NavPressure2{
	position: absolute;
	top: 80%;
	left: 55%;
}
#NavWind{
	position: absolute;
	top: 70%;
	left: 70%;
}
#NavWind2{
	position: absolute;
	top: 37%;
	left: 85%;
}
#NavTemplate{
	position: absolute;
	top: 20%;
	left: 75%;
}
.NavTitle{
	width: 100%;
	/* background-color: red; */
}
.indexText{
	text-align: center;
	font-size: 28px;
	font-family: '宋体';
	color: rgb(0, 0, 0);
	line-height: 180%;
	/* 首行缩进 */
	text-indent: 2em;
	/* text-align: left; */
	font-weight: 1000;
}
#QXindexSecondTitle{
	width: 23%;
	height: 70%;
	/* background-color: red; */
	padding-top: 20%;
	font-size: 75px;
	position: absolute;
	left: 2%;
	top: 15%;
}
#QXindexFirstText{
	width: 80%;
	height: 50%;
	position: absolute;
	top: 25%;
	left: 10%;
	z-index: 9;
	/* background-color: red; */
}
#QXindexFirstText img{
	width: 100%;
	height: 100%;
	position: absolute;
	top: 0%;
	left: 0%;
}
#QXindexSecondTitle img{
	width: 100%;
	height: 100%;
	position: absolute;
	top: 0%;
	left: 0%;
}
#QXindexSecondText{
	width: 50%;
	height: 60%;
	position: absolute;
	top: 20%;
	left: 25%;
	border: 1px solid rgb(125, 191, 218);
	border-radius: 20px;
	background: linear-gradient(rgb(179, 201, 209)20%,rgb(105, 180, 209));
	z-index:9;
	box-shadow: 5px 5px 5px 5px rgba(0, 0, 0, .5);
}
.QxPage{
	width: 100%;
	height: 25%;
	/* border: 1px solid black; */
	position: relative;
}
.indexText p{
	width: 70%;
	height: 80%;
	position: absolute;
	left: 25%;
	top: 5%;
}
#QxIndexBox{
	width: 100%;
	height:100%;
	/* background-color: red; */
	position: absolute;
	top: 0%;
}
#QXtitle{
	width: 100%;
	text-align: center;
	font-size: 250px;
	font-family: '宋体';
	/* color: rgb(63, 75, 80); */
}
#BackTitle{
	width: 21.75rem;
	position: absolute;
	top: 11%;
	right: 2%;
}
#indexContent{
	width: 100%;
	height: 4320px;
	position: absolute;
	top: 0%;
	background: rgb(185, 224, 239);
	overflow: hidden;
}
#BackGround{
	width: 100%;
	position: absolute;
	bottom: 0;
	z-index: 1;
}
#BackSomeFlower{
	width: 100%;
	position: absolute;
	bottom: -5%;
	z-index: 3;
}
#BackWaterpul{
	width: 100%;
	position: absolute;
	bottom: 0;
	z-index: 0;
	transform: translate3d(0, 0, 0);
}
#BackTree{
	width: 100%;
	height: 100%;
	position: absolute;
	bottom: 3%;
	z-index: 1;
}
#BackCloud2{
	width: 50%;
	position: absolute;
	top: 15%;
	left: 2%;
	transform: translate3d(0, 0, 0);
}
#BackCloud3{
	width: 20%;
	position: absolute;
	top: 25%;
	right: 2%;
	transform: translate3d(0, 0, 0);
}
#Backbird{
	width: 10%;
	position: absolute;
	top: 20%;
	left: 40%;
	position: absolute;
	z-index: 2;
}
#Backbird2{
	width: 10%;
	position: absolute;
	top: 60%;
	right: 80%;
	position: absolute;
	z-index: 2;
}
#Backbird3{
	width: 6%;
	height: 2%;
	position: absolute;
	top: 60%;
	left: 20%;
	position: absolute;
	z-index: 0;
	opacity: 0.8;
}
#Backbird3 img{
	width: 100%;
	height: 100%;

}
#Backbird4{
	width: 6%;
	height: 2%;
	position: absolute;
	top: 40%;
	right: 0%;
	position: absolute;
	z-index: 0;
	opacity: 0.6;
}
#Backbird4 img{
	width: 100%;
	height: 100%;
	opacity: 0.6;
}
#Backbird5{
	width: 6%;
	height: 2%;
	position: absolute;
	top: 55%;
	left: 0%;
	

}
</style>