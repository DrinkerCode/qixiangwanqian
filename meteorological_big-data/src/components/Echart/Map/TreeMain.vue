<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
</template>
<script setup lang="ts">
import { ref, onMounted, defineProps,onBeforeUnmount} from 'vue';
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
    title: {
    text: '历年年均降雨量与年均温度',
    subtext:'数据来源：中国气候公报',
    textStyle:{
      fontSize:13
    },
    left: '15%',
    top: 'top',
    
  },
  tooltip: {
    trigger: 'item',
    formatter: '{a} <br/>{b}年 : {c}'
  },
  toolbox: {
    show: true,
    orient: 'vertical',
    top: 'center',
    feature: {
      dataView: { readOnly: false },
      restore: {},
      saveAsImage: {}
    }
  },
  legend: {
    orient: 'vertical',
    left: 'left',
    data: ['2019', '2020', '2021', '2022', '2023']
  },
  series: [
    {
      name: '降雨量/mm',
      type: 'funnel',
      width: '40%',
      height: '45%',
      left: '20%',
      top: '50%',
      funnelAlign: 'right',
      data: [
        { value: 615.0, name: '2023' },
        { value: 606.1, name: '2022' },
        { value: 672.1, name: '2021' },
        { value: 695.0, name: '2020' },
        { value: 645.5, name: '2019' }
      ]
    },
    {
      name: '温度/°C',
      type: 'funnel',
      width: '40%',
      height: '44%',
      left: '20%',
      top: '6%',
      sort: 'ascending',
      funnelAlign: 'right',
      data: [
        { value: 10.71, name: '2023' },
        { value: 10.51, name: '2022' },
        { value: 10.50, name: '2021' },
        { value: 10.25, name: '2020' },
        { value: 10.34, name: '2019' }
      ]
    },
  ]
  };

  // 加载图表配置
  chart.setOption(options);
}

onMounted(() => {
  initChart(); 
});
</script>