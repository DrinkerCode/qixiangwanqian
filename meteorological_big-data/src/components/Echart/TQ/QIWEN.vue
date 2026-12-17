<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
</template>
<script setup lang="ts">
import { ref, onMounted, defineProps,reactive,onUnmounted,onBeforeUnmount} from 'vue';
import * as echarts from 'echarts';
import axios from 'axios';

let chart: echarts.ECharts | null = null;
  onBeforeUnmount(() => {
  if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
  });
const chartContainer = ref<HTMLDivElement | null>(null);
const abccode=ref<number>(0);
const params = reactive({
    key:'34e18b4a23212301125b233ae3a5d1b9',
    city:abccode.value,
    extensions:'base'
});
const cityname=ref<string>('');
const todayTemp = ref<number>(0);
async function getTianQI() {
  try {
    const res = await axios.get('https://restapi.amap.com/v3/ip', { params });
    params.city = res.data.adcode;
    // console.log('Updated city:', params.city);

    // 现在可以安全地使用更新后的 params.city 发起另一个请求
    const weatherRes = await axios.get('http://restapi.amap.com/v3/weather/weatherInfo', { params });
    todayTemp.value=weatherRes.data.lives[0].temperature;
    cityname.value=weatherRes.data.lives[0].city;
  } catch (error) {
    console.error('Error fetching data:', error);
  }
}
async function initChart(todayTemp?: number,cityname?:string) {
  // 确保DOM元素已加载
  if (!chartContainer.value) return;

  // 初始化ECharts实例
  const chart = echarts.init(chartContainer?.value);

  // 定义表格数据与配置

  // 表头数据
  const options: any = {
    title: {
      text: cityname+'今日气温',
      left: 'center',
      textStyle: {
        color: '#ee6666',
        fontSize: 15
      }
    },
    series: [
    {
      type: 'gauge',
      center: ['50%', '60%'],
      startAngle: 200,
      endAngle: -20,
      min: 0,
      max: 60,
      splitNumber: 12,
      itemStyle: {
        Size: 20,
        color: '#ee6666'
      },
      progress: {
        show: true,
        width: 30
      },
      pointer: {
        show: false
      },
      axisLine: {
        lineStyle: {
          width: 30
        }
      },
      axisTick: {
        distance: -45,
        splitNumber: 5,
        lineStyle: {
          width: 2,
          color: '#999'
        }
      },
      splitLine: {
        distance: -52,
        length: 14,
        lineStyle: {
          width: 3,
          color: '#blue'
        }
      },
      axisLabel: {
        distance: -20,
        color: '#999',
        fontSize: 20
      },
      anchor: {
        show: false
      },
      title: {
        show: false
      },
      detail: {
        valueAnimation: true,
        width: '60%',
        lineHeight: 40,
        borderRadius: 8,
        offsetCenter: [0, '-15%'],
        fontSize: 15,
        fontWeight: 'bolder',
        formatter: '{value} °C',
        color: 'inherit'
      },
      data: [
        {
          value: todayTemp
        }
      ]
    },
    {
      type: 'gauge',
      center: ['50%', '60%'],
      startAngle: 200,
      endAngle: -20,
      min: 0,
      max: 60,
      itemStyle: {
        color: '#white'
      },
      progress: {
        show: true,
        width: 8
      },
      pointer: {
        show: false
      },
      axisLine: {
        show: false
      },
      axisTick: {
        show: false
      },
      splitLine: {
        show: false
      },
      axisLabel: {
        show: false
      },
      detail: {
        show: false
      },
      data: [
        {
          value: todayTemp
        }
      ]
    }
  ]
  };

  // 加载图表配置
  chart.setOption(options);
}

onMounted(async () => {
  await getTianQI(); 
  initChart(todayTemp.value,cityname.value);
});
</script>