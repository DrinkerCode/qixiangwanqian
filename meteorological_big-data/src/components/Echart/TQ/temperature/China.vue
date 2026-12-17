<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount} from 'vue';
  import * as echarts from 'echarts';
  let chart: echarts.ECharts | null = null;
  onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
const chartContainer = ref<HTMLDivElement | null>(null);
  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    
    // 定义表格数据与配置
  
    // 表头数据
    const options: any = {
    title:{
        text: '热源来源比例',
        left: 'center',
        top:"2%",
        textStyle: {
            fontSize: 18,
            fontFamily: '宋体'
        }
    },

  series: [
    {
      name: 'Access From',
      type: 'pie',
      selectedMode: 'single',
      radius: [0, '30%'],
      labelLine: {
        show: false
      },
      data: [
        { value: 7, name: '紫外线' },
        { value: 50, name: '可见光' },
        { value: 43, name: '红外线', selected: true }
      ]
    },
    {
      name: 'Access From',
      type: 'pie',
      radius: ['45%', '60%'],
      data: [
        { value: 6, name: 'UVA（长波紫外线）' },
        { value: 0.8, name: 'UVB（中波紫外线）' },
        { value: 0.2, name: 'UVC（短波紫外线）' },
        { value: 5, name: '红光' },
        { value: 2.5, name: '橙光' },
        { value: 2.5, name: '黄光' },
        { value: 15, name: '绿光' },
        { value: 43, name: '红外线' }
      ]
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