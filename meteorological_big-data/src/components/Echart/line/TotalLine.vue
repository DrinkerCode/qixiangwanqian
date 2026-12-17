<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
</template>
<script setup lang="ts">
import { ref, onMounted, defineProps,onBeforeUnmount} from 'vue';
import * as echarts from 'echarts';
import axios from 'axios';
import { reactive } from 'vue';
import { Refresh } from '@element-plus/icons-vue';
let chart: echarts.ECharts | null = null;
onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});


const chartContainer = ref<HTMLDivElement | null>(null);
  interface Props {
    city:string,
    date:string,
    cater:string[]
    dateList:Array<
    {
      week:string,
      nighttemp:string,
      temp:string,
      power:string
    }>
  };
let props = ref<Props>();
  const params = reactive({
    key:'34e18b4a23212301125b233ae3a5d1b9',
    city:0,
    extensions:'all'
});
const params1 = reactive({
    key:'34e18b4a23212301125b233ae3a5d1b9',
    city:320100,
    extensions:'base'
});

async function initChart() {
const cityname=ref<string>('');
const date=ref<string>('');
const category = ref<string[]>([]);
const dataList=ref<Array<{
      week:string,
      nighttemp:string,
      temp:string,
      power:string
    }>>();
var weatherRes;
try {
    const cityRes = await axios.get('http://restapi.amap.com/v3/weather/weatherInfo', { params: params1 });
    params.city = cityRes.data.lives[0].city;
    cityname.value=cityRes.data.lives[0].province+cityRes.data.lives[0].city;
    date.value=cityRes.data.lives[0].reporttime;
    // 现在可以安全地使用更新后的 params.city 发起另一个请求
    weatherRes = await axios.get('http://restapi.amap.com/v3/weather/weatherInfo', { params });

    category.value=weatherRes.data.forecasts[0].casts.map((item:any)=>item.date);
    dataList.value=weatherRes.data.forecasts[0].casts.map((item:any)=>{
      return {
        week:item.week,
        nighttemp:item.nighttemp,
        temp:item.daytemp,
        power:item.daypower
      }
    });
    
  } catch (error) {
    console.error('Error fetching data:', error);
  }
  // 确保DOM元素已加载
  if (!chartContainer.value) return;

  // 初始化ECharts实例
  const chart = echarts.init(chartContainer.value);

  // 定义表格数据与配置

  // 表头数据
  const options: any = {
    title: {
    text: cityname.value+' '+date.value.split(' ')[0]+' 天气预测',
    subtext: '数据来源：高德地图',
    left: 'center',
    top: '0%'
  },
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'shadow'
    }
  },
  legend: {
    data: ['夜间温度', '日间温度','风力'],
    left: 'right',
    bottom:'bottom'
  },
  grid: {
    left: 100
  },
  toolbox: {
    show: true
  },
  xAxis: {
    type: 'value',
    name: 'Days',
    show: false,
  },
  yAxis: {
    type: 'category',
    inverse: true,
    name:'日期',
    data: category.value,
    axisLabel: {
      margin: 20,
      rich: {
        value: {
          lineHeight: 30,
          align: 'center'
        },
        Sunny: {
          height: 40,
          align: 'center',
        },
        Cloudy: {
          height: 40,
          align: 'center',

        },
        Showers: {
          height: 40,
          align: 'center',
        }
      }
    }
  },
  series: [
    {
      name: '夜间温度',
      type: 'bar',
      data: dataList.value?.map((item:any)=>{
        return {
          value:item.nighttemp
        }
      }),
      markPoint: {
        symbolSize: 1,
        symbolOffset: [0, '50%'],
        label: {
          formatter: '{a|{a}\n}{b|{b} }{c|{c}}',
          backgroundColor: 'rgb(242,242,242)',
          borderColor: '#aaa',
          borderWidth: 1,
          borderRadius: 4,
          padding: [4, 10],
          lineHeight: 26,
          position: 'right',
          distance: 20,
          rich: {
            a: {
              align: 'center',
              color: '#fff',
              fontSize: 18,
              textShadowBlur: 2,
              textShadowColor: '#000',
              textShadowOffsetX: 0,
              textShadowOffsetY: 1,
              textBorderColor: '#333',
              textBorderWidth: 2
            },
            b: {
              color: '#333'
            },
            c: {
              color: '#ff8811',
              textBorderColor: '#000',
              textBorderWidth: 1,
              fontSize: 22
            }
          }
        },

      }
    },
    {
      name: '日间温度',
      type: 'bar',
      color: '#9d0000',
      data: dataList.value?.map((item:any)=>{
        return {
          value:item.temp
        }
      }),
    },
    {
      name: '风力',
      type: 'bar',
      data: dataList.value?.map((item:any)=>{
        return {
          value:item.power.split('-')[1]

        }
      }),
    }
  ]
  };

  // 加载图表配置
  chart.setOption(options);
}

onMounted(() => {
  initChart(); 
});
</script>