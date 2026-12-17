<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
</template>
<script setup lang="ts">
import { ref, onMounted, defineProps,onBeforeUnmount } from 'vue';
import * as echarts from 'echarts';
let chart: echarts.ECharts | null = null;
onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
const chartContainer = ref<HTMLDivElement | null>(null);
// 占比表数据
// Array<{name:string,value:Array<number>}>
const EchartData =ref([
    {
        name:'福建',
        value: [63,63.1,66,66.8,65.1]
    },
    {
        name:'江西',
        value: [55.9,58.3,60,61.2,61.2]
    },
    {
        name:'广西',
        value: [41.4,52.7,56.5,60.2,60.2]
    },
    {
        name:'浙江',
        value: [54.4,57.4,59.1,59.4,59.4]
    },
    {
        name:'海南',
        value: [48.9,52,55.4,57.4,57.4]
    }

])
async function initChart() {
  // 确保DOM元素已加载
  if (!chartContainer.value) return;

  // 初始化ECharts实例
  const chart = echarts.init(chartContainer.value);

  // 定义表格数据与配置

  // 表头数据
  const options: any = {
    title: {
    text: '森林覆盖率',
    // https://d.qianzhan.com/xdata/xsearch?q=%E6%A3%AE%E6%9E%97%E8%A6%86%E7%9B%96%E7%8E%87
    subtext: '数据来源：中经数据',
    left: '5%',
    top: 'top'
  },
    tooltip: {
    trigger: 'axis',
    axisPointer: {
      // Use axis to trigger tooltip
      type: 'shadow', // 'shadow' as default; can also be 'line' or 'shadow'
      formatTooltip: function (params: any) {
        return params.seriesName + ': ' + params.value + '%';
      }
    }
  },
  legend: {},
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  },
  xAxis: {
    type: 'value'
  },
  yAxis: {
    type: 'category',
    data: ['2000','2010','2015','2020','2023']
  },
  series: EchartData.value.map((province) => ({
  name: province.name,
  type: 'bar',
  stack: 'total',
  label: {
    show: true
  },
  emphasis: {
    focus: 'series'
  },
  data: province.value
}))
  };

  // 加载图表配置
  chart.setOption(options);
}

onMounted(() => {
  initChart(); 
});
</script>