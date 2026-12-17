<template>
	<div id="temperatureContent">
		<div id="Templateleft">
          <!-- 历年平均温度查询位置 -->
          <div class="NavContent">
            <div class="leftTitle">月内日均气温查询</div>
            <div class="leftContent">
              <el-date-picker
              style="width:60%;position: absolute; left: 20%; top: 20%;" 
                v-model="ByDistrict"
                type="year"
                placeholder="请输入年份"
              />
              <el-date-picker
              style="width:60%;position: absolute; left: 20%; top: 40%;"
                v-model="ByDistrict"
                type="month"
                placeholder="请输入月份"
              />
              <el-button style="width:60%;position: absolute; left: 20%; top: 60%;" type="primary">查询</el-button>
            </div>
          </div>


          <div class="NavContent">
            <div class="leftTitle">年均省气温查询</div>
            <div class="leftContent">
              <el-input style="width:60%;position: absolute; left: 20%; top: 30%;" v-model="ByDistrict" placeholder="请输入年份" />
              
              <el-button style="width:60%;position: absolute; left: 20%; top: 60%;" type="primary">查询</el-button>
            </div>
          </div>
          <div class="NavContent">
            <div class="leftTitle">气温变化趋势查询</div>
            <div class="leftContent">
              <el-date-picker
              style="width:60%;position: absolute; left: 20%; top: 20%;" 
                v-model="ByDistrict"
                type="year"
                placeholder="请输入较小年份"
              />
              <el-date-picker
              style="width:60%;position: absolute; left: 20%; top: 40%;"
                v-model="ByDistrict"
                type="year"
                placeholder="请输入较大年份"
              />
              <el-button style="width:60%;position: absolute; left: 20%; top: 60%;" type="primary">查询</el-button>
            </div>
          </div>

          <!-- 结果保存位置 -->
          <div class="NavContent">
            <div id="SelcetBack"></div>
            <div id="SaveTitle">分析结果保存</div>
            <div id="SaveContent">
                <div id="SelcectLi">
                  <el-radio-group v-model="SavePage">
                    <el-radio :label="'displayPage1'"><p style="font-weight: 800;">页面一</p></el-radio>
                    <el-radio :label="'displayPage2'"><p style="font-weight: 800;">页面二</p></el-radio>
                  </el-radio-group>
                </div>
                <div id="SelcectWay">
                  <el-radio-group v-model="SaveWay">
                    <el-radio :label="'PDF'" style="font-weight: 800;">PDF</el-radio>
                    <el-radio :label="'PNG'" style="font-weight: 800;">PNG</el-radio>
                  </el-radio-group>
                </div>
                <div id="SaveButton" @click="save(SaveWay)"><el-button style="width: 70%; position: absolute; left: 15%;" type="primary">保存</el-button></div>
            </div>
          </div>


		</div>
		<div id="Templateright">
			
				<div id="displayPage1">
					<FlameGraph/>
				</div>
				<div id="displayPage2">
					<div id="MiddleMap">
						<MapContent
       :MapUrl="'https://geo.datav.aliyun.com/areas_v3/bound/100000_full.json'" 
	   :ShowUrl="'true'"
      :tooltip="{trigger: 'item',
	  showDelay: 0,
	  transitionDuration: 0.2
	  }"
       :chinaPopulationData="chinaPopulationData" 
       :geo="{
        zoom: 0.3,
       }"
       :typeurl="'line'"
       :colorAnother=" ['#7298d0','#7ca4e1','#4db5e1','#4bafda','#8ecdea','#91d2ef']"
	   
       :visualMap="{
      left: 'right',
	  top:'35%',
      min: 500000,
      max: 38000000,
      inRange: {
        color: ['#7298d0','#7ca4e1','#4db5e1','#4bafda','#8ecdea','#91d2ef']
    },text: ['High', 'Low'],
      calculable: true
      }"
       :series="[{type: 'map',
       animationDurationUpdate: 1000,
             universalTransition: true,
       roam: false,map: 'ChinaMap',emphasis: {label: {show: true}},}]"
  />
					</div>
					<div id="leftMap1" class="smallMap">
						<china/>
					</div>
					<div id="leftMap2" class="smallMap">
						<lineTemperature/>
					</div>
					<div id="rightMap1" class="smallMap">
						<wordCloud/>
					</div>
					<div id="rightMap2" class="smallMap">
						
					</div>
				</div>

		</div>
		<div id="TemplateNav">
			<a href="#displayPage1"><div class="Nav">1</div></a>
			<a href="#displayPage2"><div class="Nav">2</div></a>
		</div>
		<div id="returnIndex" @click="router.push('/display/index')" >X</div>
	</div>
</template>
<script setup lang="ts">
import FlameGraph from '@/components/Echart/TQ/temperature/Flamegraph.vue'
import earthEcharts from '@/components/Echart/TQ/temperature/Earth.vue'
import Echartfour from '@/components/Echart/TQ/temperature/Echartfour.vue'
import china from '@/components/Echart/TQ/temperature/China.vue'
import lineTemperature from '@/components/Echart/line/temperaturemain.vue'
import MapContent from '@/components/Echart/Map/ChangeMap.vue'
import wordCloud from '@/components/Echart/TQ/temperature/wordCloud.vue'

import * as echarts from 'echarts'
import { ref, onMounted,onUnmounted,reactive } from 'vue'
import { useRouter } from 'vue-router';
import html2canvas from 'html2canvas';
import jsPDF from 'jspdf';


const ByDistrict = ref('');
// -----------------------------------------------------数据保存板块------------------------------------------------------------
const SavePage = ref('displayPage1');
const SaveWay = ref('PNG');
function save(way:string){
  console.log(SavePage.value);
  if(way=='PNG'){
    exportPNG(SavePage.value);
  }else{
    exportPDF(SavePage.value);
  }
}


  // 导出png
  const exportPNG = (id:string) => {
	const ele: HTMLElement | null = document.getElementById(id);
	html2canvas(ele as HTMLElement).then((canvas: any) => {
	  const contentWidth = canvas.width;
	  const contentHeight = canvas.height;
    
	  const ctx: any = canvas.getContext('2d');
      // 添加水印
	  ctx.textAlign = 'center';
	  ctx.textBaseline = 'middle';
      ctx.rotate((25 * Math.PI) / 180);
	  ctx.font = '20px Microsoft Yahei';
	  ctx.fillStyle = 'rgba(184, 184, 184, 0.8)';
	  for (let i = contentWidth * -1; i < contentWidth; i += 240) {
        for (let j = contentHeight * -1; j < contentHeight; j += 100) {
          // 填充文字，x 间距, y 间距
          ctx.fillText('', i, j);
        }
      }
	  const imgUrl = canvas.toDataURL('image/png');
	  const tempLink = document.createElement('a'); // 创建一个a标签
	  tempLink.style.display = 'none';
	  tempLink.href = imgUrl;
	  tempLink.setAttribute('download', '气象万千'); // 给a标签添加下载属性
	  if (typeof tempLink.download === 'undefined') {
		tempLink.setAttribute('target', '_blank');
	  }
	  document.body.appendChild(tempLink); // 将a标签添加到body当中
	  tempLink.click(); // 启动下载
	  document.body.removeChild(tempLink); // 下载完毕删除a标签
	  window.URL.revokeObjectURL(imgUrl);
	})
  }

  const exportPDF = (id:string) => {
	const ele: HTMLElement | null = document.getElementById(id);
	html2canvas(ele as HTMLElement,{
	  dpi: 96, // 分辨率
	  scale: 2, // 设置缩放
	  useCORS: true, 
	  bgcolor: '#b7dcf0', 
	  logging: false,
	}).then((canvas) => {
	  const contentWidth = canvas.width;
	  const contentHeight = canvas.height;
	  const pageHeight = (contentWidth / 592.28) * 841.89;
	  let leftHeight = contentHeight;
	  let position = 0;
	  const imgWidth = 595.28;
	  const imgHeight = (595.28 / contentWidth) * contentHeight;
	  const ctx: any = canvas.getContext('2d');
      // 添加水印
      ctx.textAlign = 'center';
	  ctx.textBaseline = 'middle';
      ctx.rotate((25 * Math.PI) / 180);
	  ctx.font = '20px Microsoft Yahei';
	  ctx.fillStyle = 'rgba(184, 184, 184, 0.8)';
      for (let i = contentWidth * -1; i < contentWidth; i += 240) {
        for (let j = contentHeight * -1; j < contentHeight; j += 100) {
          // 填充文字，x 间距, y 间距
          ctx.fillText('', i, j);
        }
      }
	  const pageData = canvas.toDataURL('image/jpeg', 1.0);
	  const pdf = new jsPDF('l', 'pt', 'a4');
	  if (leftHeight < pageHeight) {
		// 在pdf.addImage(pageData, 'JPEG', 左，上，宽度，高度)设置在pdf中显示；
		pdf.addImage(pageData, 'JPEG', 0, 0, imgWidth, imgHeight);
	  } else {
		// 分页
		while (leftHeight > 0) {
		  pdf.addImage(
			pageData,
			'JPEG',
			0,
			position,
			imgWidth,
			imgHeight
		  );
		  leftHeight -= pageHeight;
		  position -= 841.89;
		  // 避免添加空白页
		  if (leftHeight > 0) {
			pdf.addPage();
		  }
		}
	  }
	  // 可动态生成
	  pdf.save(`气象万千.pdf`);
	});
  }
// 使用 ref 创建响应式数据
const router = useRouter()
var chinaPopulationData = reactive([
  { name: '北京市', value: 23600000 },
  { name: '天津市', value: 16800000 },
  { name: '河北省', value: 77500000 },
  { name: '山西省', value: 39600000 },
  { name: '内蒙古自治区', value: 27100000 },
  { name: '辽宁省', value: 43700000 },
  { name: '吉林省', value: 27400000 },
  { name: '黑龙江省', value: 38300000 },
  { name: '上海市', value: 24200000 },
  { name: '江苏省', value: 80700000 },
  { name: '浙江省', value: 57300000 },
  { name: '安徽省', value: 61300000 },
  { name: '福建省', value: 39400000 },
  { name: '江西省', value: 46600000 },
  { name: '山东省', value: 100400000 },
  { name: '河南省', value: 96100000 },
  { name: '湖北省', value: 59200000 },
  { name: '湖南省', value: 68600000 },
  { name: '广东省', value: 113400000 },
  { name: '广西壮族自治区', value: 50100000 },
  { name: '海南省', value: 9440000 },
  { name: '重庆市', value: 31020000 },
  { name: '四川省', value: 83720000 },
  { name: '贵州省', value: 36200000 },
  { name: '云南省', value: 48600000 },
  { name: '西藏自治区', value: 3500000 },
  { name: '陕西省', value: 38760000 },
  { name: '甘肃省', value: 26470000 },
  { name: '青海省', value: 5980000 },
  { name: '宁夏回族自治区', value: 7200000 },
  { name: '新疆维吾尔自治区', value: 24870000 },
  { name: '台湾省', value: 23500000 },
  { name: '香港特别行政区', value: 7500000 },
  { name: '澳门特别行政区', value: 680000 }
]);

</script>
<style scoped>
	*{
		scroll-behavior: smooth;
	}
	#temperatureContent{
		width: 100%;
		height: 100%;
		background-color: rgb(253, 244, 244);
		overflow: hidden;
	}
	#Templateleft{
		width: 20%;
		height: 100%;
		background-color: rgba(197, 168, 168, 0.712);
	}
	#Templateright{
		width: 80%;
		height: 100%;
		position: absolute;
		top: 0;
		left: 20%;
		overflow: hidden;
	}
	#displayPage1{
		width: 100%;
		height: 100%;
		/* background-color: white; */
		position: absolute;
		left: 0%;
		top: 0%;
	}
	#displayPage2{
		width: 100%;
		height: 100%;
		/* background-color: white; */
		position: absolute;
		left: 0%;
		top: 100%;
	}
	#TemplateNav{
		width: 4%;
		height: 10rem;
		position: absolute;
		border: 1px solid black;
		/* background-color: red; */
		top: 45%;
		left: 22%;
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
#returnIndex{
	width: 4rem;
        height: 4rem;
        /* background-color: white; */
        position: absolute;
        left: 28rem;
        top: 27rem;
        font-size: 35PX;
}
#returnIndex img{
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    left: 0;
}
.smallMap{
	width: 22rem;
	height: 22rem;
	position: absolute;
	/* background-color: aqua; */
	/* border: 1px solid black; */
}
#MiddleMap{
		width: 50%;
		height: 60%;
		position: absolute;
		top: 20%;
		left: 25%;
		/* background-color: rgb(255, 119, 119); */
	}
#leftMap1{
	left: 1rem;
	top: 1rem;
}
#leftMap2{
	left: 1rem;
	bottom: 1rem;
}
#rightMap1{
	height: 70rem;
	right: 1rem;
	top: 1rem;
}
#rightMap2{
	right: 1rem;
	bottom: 1rem;
}
.NavContent{
    width: 100%;
    height: 25%;
    position: relative;
    left: 0%;
    top: 0%;
    border-bottom: 1px solid black;
    font-size: 1.5rem;
    font-family: '宋体';
    font-weight: 800;
    /* background-color: red; */
  }
    #SaveContent{
        width: 100%;
        height: 82%;
        position: relative;
        left: 0%;
        top: 0%;
        /* background-color: red; */
    }
    #SelcetBack{
      width: 75%;
      height: 100%;
      background-color: white;
      position: absolute;
      right: 0%;
      position: absolute;
      top: 0%;
    }
    #SelcectLi{
      width: 80%;
      height: 20%;
      right: 0%;
      position: absolute;
      top: 20%;
      text-align: center;
    }
    #SaveTitle{
        width: 15%;
        height: 100%;
        left: 0%;
        font-size: 25px;
        text-align: center;
        position: absolute;
        padding-top: 10%;
        padding-left: 8%;
        font-weight: 800;
    }
    #SelcectWay{
      width: 80%;
      height: 20%;
      right: 0%;
      position: absolute;
      top: 50%;
      text-align: center;
    }
    #SaveButton{
      width: 80%;
      height: 20%;
      right: 0%;
      position: absolute;
      top: 80%;
      text-align: center;
    }
    .leftTitle{
        width: 15%;
        height: 100%;
        left: 0%;
        font-size: 25px;
        text-align: center;
        position: absolute;
        padding-top: 2%;
        padding-left: 8%;
        font-weight: 800;
        /* background-color: rosybrown */
    }
    .leftContent{
      width: 75%;
      height: 100%;
      background-color: white;
      position: absolute;
      right: 0%;
      
    }
</style>