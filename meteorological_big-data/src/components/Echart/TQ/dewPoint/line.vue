<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount, watchEffect, onUpdated } from 'vue';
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
// 定义 props，但在 setup 区域外部
const props = defineProps<{
  seriesList: SimplifiedSeriesData[];
}>();
    // 定义表格数据与配置
interface SimplifiedSeriesData {
  name: string;
  data: number[];
}
const localData = ref(props.seriesList);
// 监听 localData.value 的变化，重新初始化图表
watchEffect(() => {
  console.log('localData.value', localData.value);
  localData.value=props.seriesList;
  initChart();
});

  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    



const xAxisData = ['春','夏', '秋', '冬']
    // 表头数据
    const options: any = {
        title: {
    text: '季度平均露点温度对比',
    "subtext":'数据来源:NCDC',
        x: "4%",

        textStyle: {
            fontSize: '22',
            fontFamily:'宋体'
        },
        subtextStyle: {
            fontSize: '12',
            fontFamily:'宋体'

        },
  },
  tooltip: {
    trigger: 'axis'
  },
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  },
  xAxis: {
    type: 'category',
    boundaryGap: false,
    data: xAxisData
  },
  yAxis: {
    type: 'value'
  },
  series: localData.value.map((series) => ({
      ...series,
      type: 'line', // 添加固定type
      stack: 'Total', // 添加固定stack
    }))
    };
  
    // 加载图表配置
    chart.setOption(options);
    
  }
  
  onMounted(() => {
    initChart(); // 传递 smooth、boundaryGap 和 areaStyle 参数
  });
  </script>