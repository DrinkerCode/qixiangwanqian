<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount } from 'vue';
  import * as echarts from 'echarts';
  import 'echarts-gl'; // 引入 3D 扩展包
  const chartContainer = ref<HTMLDivElement | null>(null);
    let chart: echarts.ECharts | null = null;
onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
var xAxisData:any[] = [];

const EChartsData={
    year:['2019','2020','2021','2022','2023','2024','2025'],
    Place:'南京',
    data1:[1,2,5,2,23,3,4],
    data2:[23,4,4,5,6,2,2],
}

  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    // 表头数据
    const options: any = {
        title: {
        text: EChartsData.Place  + '上下半年风速对比',
        bottom: 'bottom',
        left:'center'
  },
  legend: {
    data: ['上半年', '下半年']
  },
  toolbox: {
    // y: 'bottom',
    feature: {
      magicType: {
        type: ['stack']
      },
      dataView: {},
      saveAsImage: {
        pixelRatio: 2
      }
    }
  },
  tooltip: {},
  xAxis: {
    data: EChartsData.year,
    splitLine: {
      show: false
    }
  },
  yAxis: {},
  series: [
    {
      name: '上半年',
      type: 'bar',
      data: EChartsData.data1,
      emphasis: {
        focus: 'series'
      },
      animationDelay: function (idx:any) {
        return idx * 10;
      }
    },
    {
      name: '下半年',
      type: 'bar',
      data: EChartsData.data2,
      emphasis: {
        focus: 'series'
      },
      animationDelay: function (idx:any) {
        return idx * 10 + 100;
      }
    }
  ],
  animationEasing: 'elasticOut',
  animationDelayUpdate: function (idx:any) {
    return idx * 5;
  }
    };
  
    // 加载图表配置
    chart.setOption(options);
    
  }
  
  onMounted(() => {
    initChart(); // 传递 smooth、boundaryGap 和 areaStyle 参数
  });
  </script>