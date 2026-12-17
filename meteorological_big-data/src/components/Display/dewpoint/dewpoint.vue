<template>
    <div id="displayContent">
        <div id="displayContent_left">
          <!-- 历年平均温度查询位置 -->
          <div class="NavContent">
            <div class="leftTitle">历年平均温度查询</div>
            <div class="leftContent">
              <div class="leftTitle1" style="width: 100%; text-align: center; font-size: 20px;position: relative; padding-top: 4%;padding-bottom: 4%;">请选择时间范围</div>
              <!-- <el-date-picker
              style="width: 80%;position: relative; left: 10%;top: 15%;"
              v-model="dateRange"
              @change="handleDateRangeChange"
              type="monthrange"
              range-separator="To"
              start-placeholder="请输入年份"
              end-placeholder="请输入年份"
            />
            <el-button
              style="width: 50%; position: relative; left: 25%;top: 30%;"
              type="primary"
              @click="getChart()"
            >查询</el-button> -->

            <el-date-picker
              style="width:60%;position: absolute; left: 20%; top: 20%;" 
                v-model="leftYear"
                type="year"
                placeholder="请输入较小年份"
              />
              <el-date-picker
              style="width:60%;position: absolute; left: 20%; top: 40%;"
                v-model="rightYear"
                type="year"
                placeholder="请输入较大年份"
              />
              <el-button @click="getChart()" style="width:60%;position: absolute; left: 20%; top: 60%;" type="primary">查询</el-button>
            
            </div>
          </div>


          <div class="NavContent">
            <div class="leftTitle">年均露点温度查询</div>
            <div class="leftContent">
              <el-input style="width:60%;position: absolute; left: 20%; top: 30%;" v-model="BigDataInput" placeholder="请输入年份" />
              
              <el-button style="width:60%;position: absolute; left: 20%; top: 60%;" type="primary">查询</el-button>
            </div>
          </div>
          <div class="NavContent">
            <div class="leftTitle">露点温度对比查询</div>
            <div class="leftContent">
              <el-date-picker
              style="width:60%;position: absolute; left: 20%; top: 20%;" 
                v-model="OneYear"
                type="year"
                placeholder="请输入较小年份"
              />
              <el-date-picker
              style="width:60%;position: absolute; left: 20%; top: 40%;"
                v-model="TwoYear"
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
        <div id="displayContent_right">
            <div id="displayPage1" class="displayPage">
                <div id="DewPointEcharts">
                    <LargerEchart/>
                </div>
            </div>
            <div id="displayPage2" class="displayPage">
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
                :typeurl="'bar'"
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
						<lineVue :seriesList="tempList"/>
					</div>
					<div id="leftMap2" class="smallMap">
						<leftAndNow :DataItem="DataItem"/>
					</div>
					<div id="rightMap1" class="smallMap">
						<roseEchart/>
					</div>
					<div id="rightMap2" class="smallMap">
						<wordCloud/>
					</div>
            </div>
        </div>
        <div id="displayNav">
			<a href="#displayPage1"><div class="Nav">1</div></a>
			<a href="#displayPage2"><div class="Nav">2</div></a>
		</div>
		<div id="returnIndex" @click="router.push('/display/index')" >X</div>
    </div>
    <div id="Whiteback" style="width: 100%; height: 100%; background-color: #fff; opacity: 0; position: absolute; z-index: -999; transition: all 0.5s linear;   overflow: hidden;">
    <div id="LoddingText" style="width: 100%; text-align: center; font-size: 5rem;padding-top: 25rem; font-family: '宋体';color: #7bb8cf;">加载数据中...</div>
    <div id="LoddingImg" style="width: 620px; height: 620px; position: absolute; left: 32.5%; top: 40%;"><img src="@/assets/img/home/lodding/lodding.gif" style="width: 100%; height: 100%;position: absolute;"></div>
  </div>
</template>
<script setup lang="ts">
import * as echarts from 'echarts'
import { ref, onMounted,onUnmounted,reactive } from 'vue'
import { useRouter } from 'vue-router';
import LargerEchart from '@/components/Echart/TQ/dewPoint/sangsheng.vue'
import leftAndNow from '@/components/Echart/TQ/dewPoint/leftAndNow.vue'
import roseEchart from '@/components/Echart/TQ/dewPoint/rose.vue'
import MapContent from '@/components/Echart/Map/ChangeMap.vue'
import wordCloud from '@/components/Echart/TQ/dewPoint/wordCloud.vue'
import lineVue from '@/components/Echart/TQ/dewPoint/line.vue'
import html2canvas from 'html2canvas';
import jsPDF from 'jspdf';
import gsap from 'gsap';
import axios from 'axios';
const APIBaseUrl=ref('http://localhost:8099')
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
//  ----------------------------------------------获取大地图表-----------------------------

const BigDataInput=ref<string>('')

function getMapChina(){
  axios.post(APIBaseUrl.value+'/Qx/Dewpoint_Temperature/getEcharsAnnulAverageForEachProvince').then(res => {
    const result = res.data.result;
    const newData = ref<chinaPopulation[]>([]);
    // 遍历返回的数据对象
    for (const [name, value] of Object.entries(result)) {
      chinaPopulationData.value.push({ name: name, value: value as number });
    }
    getCompareData()

  }).catch(error => {
    console.error('Error fetching data:', error);
  });
}


// ------------------------获取露点温度对比查询 对比表-------------------------------------
interface DataItem {
    name: string;
    data: number[];
}
const OneYear = ref<string>('');
const TwoYear = ref<string>('');
const DataItem= ref<DataItem[]>([
  {
      name: OneYear.value,
      data: [100,0,0,0,0,0,0,0,0,0,0,0],
    },
    {
      name: TwoYear.value,
      data: [327,1776,507,1200,800,482,204,1390,1001,951,381,220,],
    },
]);


function getCompareData() {
  axios.post(APIBaseUrl.value+'/Qx/Dewpoint_Temperature/getEcharsAverageMouthlyDewPointTemperature').then(res => {
    DataItem.value[0].data=[res.data.result[0],res.data.result[1],res.data.result[2],res.data.result[3],res.data.result[4],res.data.result[5],res.data.result[6],
    res.data.result[7],res.data.result[8],res.data.result[9],res.data.result[10],res.data.result[11],res.data.result[12],]
    DataItem.value[1].data=[res.data.result1[0],res.data.result1[1],res.data.result1[2],res.data.result1[3],res.data.result1[4],res.data.result1[5],res.data.result1[6]
    ,res.data.result1[7],res.data.result1[8],res.data.result1[9],res.data.result1[10],res.data.result1[11],res.data.result1[12]
  ]

  gsap.to('#Whiteback', { x: 0, y:0,opacity:0, zIndex:-999, duration: 1, scale:1});
  }).catch(error => {
    console.error('Error fetching data:', error);
  });
      
}








// --------------------------------------------获取大地图表--------------------------------
// 使用 ref 创建响应式数据
const router = useRouter()
interface chinaPopulation{
  name:string,
  value:number
}

var chinaPopulationData = ref<chinaPopulation[]>([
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

// -----------------------------------------------季度平均温度表查询--------------------------------------------------------------------
const leftYear = ref('');
const rightYear = ref('');

interface SimplifiedSeriesData {
  name: string;
  data: number[];
}


let tempList: SimplifiedSeriesData[] = [
];


const Temapi=ref(APIBaseUrl.value+'/Qx/Dewpoint_Temperature/getEcharsQuarterlyAverageOverTheYear')
function getChart() {
    
  axios.post(Temapi.value, 
  {
    date_left:leftYear.value,
    date_right:rightYear.value
    },
     {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }
).then((res) => {
    const response = res.data.result;
    console.log(response);
    getMapChina()
    const tempListValue = Object.entries(response).map(([year, seasons]) => {
      const typedSeasons = seasons as { [key: string]: number };
      return {
        name: year,
        data: [typedSeasons['春'] || 0, typedSeasons['夏'] || 0, typedSeasons['秋'] || 0, typedSeasons['冬'] || 0]
      };
    });
    tempList = tempListValue;
    // console.log(tempList);
  });
}


function echartInit(){
  gsap.to('#Whiteback', { x: 0, y:0,opacity:1, zIndex:999, duration: 1, scale:1});
  console.log('echartInit')
  getChart()
  console.log('echartInit1')
}
onMounted(()=>{
  echartInit()
})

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
        overflow: scroll;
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


/* -------------结果保存CSS------------------------------------------------------------------------- */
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
/* --------------------------------------------------------------------------------------------------------------------------- */

    .Nav{
		width:3rem;
		height: 3rem; 
		position: relative;
		left: 0.8rem;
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
    #DewPointEcharts{
        width: 90%;
        height: 100%;
        position: absolute;
        left: 10%;
        top: 0%;
        /* background-color: rgba(255, 0, 0, 0.623) */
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
		top: 5%;
		left: 25%;
		/* background-color: rgb(255, 119, 119); */
	}
#leftMap1{
	left: 1rem;
	top: 1rem;
}
#leftMap2{
    width: 80rem;
	left: 1rem;
	bottom: 1rem;
}
#rightMap1{
	right: 1rem;
	top: 1rem;
}
#rightMap2{
    height: 40rem;
	right: 1rem;
	bottom: 1rem;
}
</style>