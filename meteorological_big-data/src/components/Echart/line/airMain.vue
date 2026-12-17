<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
</template>
<script setup lang="ts">
import { ref, onMounted, defineProps,onBeforeUnmount} from 'vue';
import * as echarts from 'echarts';
import { sub } from 'date-fns';
const chartContainer = ref<HTMLDivElement | null>(null);
  let chart: echarts.ECharts | null = null;
  onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
// 占比表：饼状图
// Map<string,number>
const EchartData =ref([
        { value: 78.08, name: '氮气（N2）' },
        { value: 20.946, name: '氧气（O2））' },
        { value: 0.934, name: '氩气（Ar）' },
        { value: 0.032, name: '二氧化碳（Co2）' },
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
    text: '大气主要成分',
    subtext:'数据来源：百度百科',
    left: 'center',
    top: '90%'
  },
    tooltip: {
    trigger: 'item'
  },
  legend: {
    top: '5%',
    left: 'center'
  },
  series: [
    {
      name: '大气成分：',
      type: 'pie',
      radius: ['40%', '70%'],
      avoidLabelOverlap: false,
      padAngle: 0,
      itemStyle: {
        borderRadius: 10
      },
      label: {
        show: false,
        position: 'center'
      },
      emphasis: {
        label: {
          show: true,
          fontSize: 30,
          fontFamily:'宋体'
        }
      },
      labelLine: {
        show: false
      },
      data: EchartData.value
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