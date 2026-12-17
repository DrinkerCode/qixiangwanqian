<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount } from 'vue';
  import * as echarts from 'echarts'
import { Bottom } from '@element-plus/icons-vue';
import { yearsToDays } from 'date-fns';
  const chartContainer = ref<HTMLDivElement | null>(null);
    let chart: echarts.ECharts | null = null;
onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
const EchartData ={
    Place:'南京',
    year:'2023',
    Temperature:[2.6, 5.9, 9.0, 26.4, 28.7, 70.7, 175.6, 182.2, 48.7, 18.8, 6.0, 2.3],
    WindSpeed:[2.0, 2.2, 3.3, 4.5, 6.3, 10.2, 20.3, 23.4, 23.0, 16.5, 12.0, 6.2],
    Dewpoint:[ 2.0, 4.9, 7.0, 23.2, 25.6, 76.7, 135.6, 162.2, 32.6, 20.0, 6.4, 3.3]
}
  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    // 表头数据
    const options: any = {
    title: {
    text: EchartData.Place+EchartData.year+'天气情况',
        left: 'center',
        bottom:'bottom'
    },
        tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'cross',
      crossStyle: {
        color: '#999'
      }
    }
  },
  toolbox: {
    feature: {
      dataView: { show: true, readOnly: false },
      magicType: { show: true, type: ['line', 'bar'] },
      restore: { show: true },
      saveAsImage: { show: true }
    }
  },
  legend: {
    data: ['露点温度', '风速', '温度']
  },
  xAxis: [
    {
      type: 'category',
      data: ['一月', '二月', '三月', '四月', '五月', '六月', '七月','八月','九月','十月','十一月','十二月'],
      axisPointer: {
        type: 'shadow'
      }
    }
  ],
  yAxis: [
    {
      type: 'value',
      name: '米每秒',
      min: 0,
      max: 200,
      interval: 50,
      axisLabel: {
        formatter: '{value} ms'
      }
    },
    {
      type: 'value',
      name: '摄氏度',

      min: 0,
      max: 25,
      interval: 5,
      axisLabel: {
        formatter: '{value} °C'
      }
    }
  ],
  series: [
    {
      name: '露点温度',
      type: 'bar',
      tooltip: {
        valueFormatter: function (value:any) {
          return value + ' °C';
        }
      },
      data:EchartData.Dewpoint
    },
    {
      name: '温度',
      type: 'bar',
      tooltip: {
        valueFormatter: function (value:any) {
          return value + ' °C';
        }
      },
      data: EchartData.Temperature
    },
    {
      name: '风速',
      type: 'line',
      yAxisIndex: 1,
      color: 'red',
      tooltip: {
        valueFormatter: function (value:any) {
          return value + ' m/s';
        }
      },
      data: EchartData.WindSpeed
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