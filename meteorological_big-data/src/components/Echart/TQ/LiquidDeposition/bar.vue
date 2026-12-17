<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount } from 'vue';
  import * as echarts from 'echarts';
  let chart: echarts.ECharts | null = null;
  onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
const seriesData ={
  dataOne:[2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 6.4, 3.3],
  dataTwo:[2.6, 5.9, 9.0, 26.4, 28.7, 70.7, 175.6, 182.2, 48.7, 18.8, 6.0, 2.3]
}
  
function getMinMax(data: number[]) {
  return {
    max: Math.max(...data),
    min: Math.min(...data),
  };
}
  

const chartContainer = ref<HTMLDivElement | null>(null);
// X轴数据（包含50个随机整数，范围在0到100之间）
  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
  
    // 定义表格数据与配置
    const { max: maxRainfall, min: minRainfall } = getMinMax(seriesData.dataOne);
  const { max: maxEvaporation, min: minEvaporation } = getMinMax(seriesData.dataTwo);

  const maxRainfallMarker = {
    name: 'Max Rainfall',
    value: maxRainfall,
    xAxis: seriesData.dataOne.indexOf(maxRainfall),
    yAxis: maxRainfall,
  };
  const minRainfallMarker = {
    name: 'Min Rainfall',
    value: minRainfall,
    xAxis: seriesData.dataOne.indexOf(minRainfall),
    yAxis: minRainfall,
  };
  const maxEvaporationMarker = {
    name: 'Max Evaporation',
    value: maxEvaporation,
    xAxis: seriesData.dataTwo.indexOf(maxEvaporation),
    yAxis: maxEvaporation,
  };
  const minEvaporationMarker = {
    name: 'Min Evaporation',
    value: minEvaporation,
    xAxis: seriesData.dataTwo.indexOf(minEvaporation),
    yAxis: minEvaporation,
  };
    // 表头数据
    const options: any = {
        title: {
    text: '一小时降雨量与六小时降雨量',
  },
  tooltip: {
    trigger: 'axis'
  },
  legend: {
    data: ['一小时降雨量', '六小时降雨量']
  },
  toolbox: {
    show: true,
    feature: {
      dataView: { show: true, readOnly: false },
      magicType: { show: true, type: ['line', 'bar'] },
      restore: { show: true },
      saveAsImage: { show: true }
    }
  },
  calculable: true,
  xAxis: [
    {
      type: 'category',
      // prettier-ignore
      data: ['1月','2月', '3月', '4月', '5月', '6月', '7月', '8月', '9月', '10月', '11月', '12月']
    }
  ],
  yAxis: [
    {
      type: 'value'
    }
  ],
  series: [
    {
      name: '一小时降雨量',
      type: 'bar',
      data: seriesData.dataOne,
      markPoint: {
          data: [maxRainfallMarker, minRainfallMarker],
        },
        markLine: {
          data: [{ type: 'average', name: 'Avg Rainfall' }],
        },
    },
    {
      name: '六小时降雨量',
      type: 'bar',
      data: seriesData.dataTwo,
      markPoint: {
          data: [maxEvaporationMarker, minEvaporationMarker],
        },
      markLine: {
        data: [{ type: 'average', name: 'Avg' }]
      }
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