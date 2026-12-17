<template>
    <div id="displayContent">
        <div id="displayContent_left">
           <!-- 历年平均温度查询位置 -->
           <div class="NavContent">
            <div class="leftTitle">地理分区降水查询</div>
            <div class="leftContent">
                <el-input style="width:60%;position: absolute; left: 20%; top: 30%;" v-model="ByDistrict" placeholder="请输入年份" />
              
              <el-button style="width:60%;position: absolute; left: 20%; top: 60%;" type="primary">查询</el-button>
            </div>
          </div>


          <div class="NavContent">
            <div class="leftTitle">降雨量分析查询</div>
            <div class="leftContent">
              <el-input style="width:60%;position: absolute; left: 20%; top: 30%;" v-model="ByDistrict" placeholder="请输入年份" />
              
              <el-button style="width:60%;position: absolute; left: 20%; top: 60%;" type="primary">查询</el-button>
            </div>
          </div>

          <div class="NavContent">
            <div class="leftTitle">年降雨量对比查询</div>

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

          <div class="NavContent">
            <div class="leftTitle">降雨量与温度查询</div>
            <div class="leftContent">
              <el-input style="width:60%;position: absolute; left: 20%; top: 30%;" v-model="ByDistrict" placeholder="请输入年份" />
              
              <el-button style="width:60%;position: absolute; left: 20%; top: 60%;" type="primary">查询</el-button>
            </div>
          </div>

          <div class="NavContent">
            <div class="leftTitle">时差雨量对比查询</div>
            <div class="leftContent">
              <el-input style="width:60%;position: absolute; left: 20%; top: 30%;" v-model="ByDistrict" placeholder="请输入年份" />
              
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
                <div id="PageEchart">
                    <LargerEchart/>
                </div>
            </div>
            <div id="displayPage2" class="displayPage">
					<div id="leftMap1" class="smallMap">
                        <boxEchart/>
					</div>
					<div id="leftMap2" class="smallMap">
                        <barEchart/>
					</div>
					<div id="rightMap1" class="smallMap">
                        <RainLineEchart/>
					</div>
					<div id="rightMap2" class="smallMap">
                        <wordCloud/>
					</div>
                    <div id="rightMap3" class="smallMap">
                        <panioEchart/>
					</div>
            </div>
        </div>
        <div id="displayNav">
			<a href="#displayPage1"><div class="Nav">1</div></a>
			<a href="#displayPage2"><div class="Nav">2</div></a>
		</div>
        <div id="returnIndex" @click="router.push('/display/index')" >X</div>
    </div>
</template>
<script setup lang="ts">
import * as echarts from 'echarts'
import { ref, onMounted,onUnmounted,reactive } from 'vue'
import { useRouter } from 'vue-router';
import LargerEchart from '@/components/Echart/TQ/LiquidDeposition/LargerEchart.vue'
import panioEchart from '@/components/Echart/TQ/LiquidDeposition/panio.vue'
import boxEchart from '@/components/Echart/TQ/LiquidDeposition/box.vue'
import barEchart from '@/components/Echart/TQ/LiquidDeposition/bar.vue'
import RainLineEchart from '@/components/Echart/TQ/LiquidDeposition/RainLine.vue'
import wordCloud from '@/components/Echart/TQ/LiquidDeposition/wordCloud.vue'
import html2canvas from 'html2canvas';
import jsPDF from 'jspdf';
import axios from 'axios';
// 使用 ref 创建响应式数据
const SavePage = ref('displayPage1');
const SaveWay = ref('PNG');
onMounted(()=>{
  getEchartsLiquid_PrecipitationrByDistrict()

})
// 定义基本链接API
const APIURL = 'http://localhost:8099/Qx/Liquid_Precipitation_One_Hour';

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
  const router = useRouter()

// --降雨量图表--七大地理分区划分降水量
const ByDistrict = ref('');
// --获取数据
async function getEchartsLiquid_PrecipitationrByDistrict(){
   axios.post(APIURL+'/getEchartsLiquid_PrecipitationrByDistrict',{},{
    headers: {
      'Content-Type': 'application/json;charset=UTF-8'
    }
   }).then(function (response) {
    console.log(response.data);
  });
}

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
        background-color: rgb(240, 255, 250);
        overflow: hidden;
    }
    #displayContent_left{
        width: 20%;
        height: 100%;
        float: left;
        position: absolute;
        left: 0%;
        top: 0%;
        background-color: rgba(165, 245, 211, 0.39);
        overflow: scroll;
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
#PageEchart{
    width: 90%;
    height: 100%;
    position: absolute;
    left: 10%
    /* background-color: red; */
}
.smallMap{
	width: 22rem;
	height: 22rem;
	position: absolute;
	/* background-color: aqua; */
	/* border: 1px solid black; */
}
#leftMap1{
	left: 1rem;
	top: 1rem;
}
#leftMap2{
    width: 65rem;
	left: 1rem;
	top: 44.5rem;
}
#rightMap1{
    width: 65rem;
	right: 1rem;
	top: 1rem;
}
#rightMap2{
    height: 40rem;
	right: 1rem;
	top: 26.5rem;
}
#rightMap3{
    width: 55rem;
    height: 20rem;
	left: 11rem;
	top: 23.5rem;
}
</style>