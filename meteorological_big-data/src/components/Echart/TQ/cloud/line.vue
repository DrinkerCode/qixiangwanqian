<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount } from 'vue';
  import * as echarts from 'echarts';
  import 'echarts-gl'; // 引入 3D 扩展包
import { data } from 'jquery';
  const chartContainer = ref<HTMLDivElement | null>(null);
    let chart: echarts.ECharts | null = null;
onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});

const EchartData = 
  {
    year:2023,
    city:'北京',
    Value:[  {
    name: '晴',
    data:[120, 132, 101, 134, 90, 230, 210,32,231,231,23,56]
    },
    {
    name: '阴',
    data:[220, 182, 191, 234, 290, 330, 31,32,19,231,23,56]
    }, {
    name: '多云',
    data:[150, 232, 201, 154, 190, 130, 10,32,91,231,23,56]
    },]
}

  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    
    // 定义表格数据与配置

    // 表头数据
    const options: any = {
        title: {
      text: EchartData.year+'年'+EchartData.city+'天气状况'
  },
  tooltip: {
    trigger: 'axis'
  },
  legend: {
    data: ['Step Start', 'Step Middle', 'Step End']
  },
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  },
  toolbox: {
    feature: {
      saveAsImage: {}
    }
  },
  xAxis: {
    type: 'category',
    data: ['一月','二月','三月','四月','五月','六月','七月','八月','九月','十月','十一月','十二月']
  },
  yAxis: {
    type: 'value'
  },
  series: [
    {
      name: EchartData.Value[0].name,
      type: 'line',
      step: 'start',
      data: EchartData.Value[0].data
    },
    {
      name: EchartData.Value[1].name,
      type: 'line',
      step: 'middle',
      data: EchartData.Value[1].data
    },
    {
      name: EchartData.Value[2].name,
      type: 'line',
      step: 'end',
      data: EchartData.Value[2].data
    }
  ]
    };
  
    // 加载图表配置
    chart.setOption(options);
    
  }
  
  onMounted(() => {
    initChart(); // 传递 smooth、boundaryGap 和 areaStyle 参数
  });
  </script>