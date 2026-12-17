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
// Array<{name:string,data:Array<number>}>
    const seriesData = [
  {
    name: '福建',
    data: [120, 132, 101, 134, 90, 230, 210]
  },
  {
    name: '浙江',
    data: [220, 182, 191, 234, 290, 330, 310]
  },
  {
    name: '江苏',
    data: [150, 232, 201, 154, 190, 330, 410]
  },
  {
    name: '广东',
    data: [320, 332, 301, 334, 390, 330, 320]
  },
  {
    name: '江西',
    data: [820, 932, 901, 934, 1290, 1330, 1320]
  }
];
async function initChart() {
  // 确保DOM元素已加载
  if (!chartContainer.value) return;

  // 初始化ECharts实例
  const chart = echarts.init(chartContainer.value);

  // 定义表格数据与配置

  // 表头数据
  const options: any = {
    title: {
    text: '历年气温变化趋势',
    left:'center',
    textStyle: {
          color: '#666666',
          fontSize: 20,
          fontFamily:'宋体'
      }
  },
  tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      label: {
        backgroundColor: '#6a7985'
      }
    }
  },
  toolbox: {
    feature: {
      saveAsImage: {}
    }
  },
  grid: {
    left: '0%',
    right: '0%',
    bottom: '0%',
    containLabel: true
  },
  xAxis: [
    {
      type: 'category',
      boundaryGap: false,
      data: ['2008', '2009', '2010', '2011', '2012', '2013', '2014']
    }
  ],
  yAxis: [
    {
      type: 'value'
    }
  ],
  series: seriesData.map((serie) => ({
  name: serie.name,
  type: 'line',
  stack: 'Total',
  areaStyle: {},
  emphasis: {
    focus: 'series'
  },
  data: serie.data
}))
  };

  // 加载图表配置
  chart.setOption(options);
}

onMounted(() => {
  initChart(); 
});
</script>