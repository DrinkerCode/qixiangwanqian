<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount ,reactive } from 'vue';
  import axios from 'axios';
  import * as echarts from 'echarts';
  const chartContainer = ref<HTMLDivElement | null>(null);
    let chart: echarts.ECharts | null = null;
  const EchartData={
    year: 2023,
    value: 1000.23
  }
;
onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    
    // 定义表格数据与配置

    // 表头数据
    const options: any = {
      title: {
        text: EchartData.year+'全国平均海平面压力',
        subtext: '数据来源：NCDC',
        left: 'center',
        textStyle: {
          color: 'black',
          fontSize: 20
        }
      },
     series: [
    {
      type: 'gauge',
      min: 0,
      max: 2000,
      splitNumber: 5,
      radius: '40%',
      axisLine: {
        lineStyle: {
          color: [[1, 'black']],
          width: 1
        }
      },
      splitLine: {
        distance: -18,
        length: 9,
        lineStyle: {
          color: 'black'
        }
      },
      axisTick: {
        distance: -12,
        length: 5,
        lineStyle: {
          color: 'black'
        }
      },
      axisLabel: {
        distance: -50,
        color: 'black',
        fontSize: 12
      },
      anchor: {
        show: true,
        size: 10,
        itemStyle: {
          borderColor: '#000',
          borderWidth: 1
        }
      },
      pointer: {
        offsetCenter: [0, '10%'],
        icon: 'path://M2090.36389,615.30999 L2090.36389,615.30999 C2091.48372,615.30999 2092.40383,616.194028 2092.44859,617.312956 L2096.90698,728.755929 C2097.05155,732.369577 2094.2393,735.416212 2090.62566,735.56078 C2090.53845,735.564269 2090.45117,735.566014 2090.36389,735.566014 L2090.36389,735.566014 C2086.74736,735.566014 2083.81557,732.63423 2083.81557,729.017692 C2083.81557,728.930412 2083.81732,728.84314 2083.82081,728.755929 L2088.2792,617.312956 C2088.32396,616.194028 2089.24407,615.30999 2090.36389,615.30999 Z',
        length: '115%',
        itemStyle: {
          color: '#000'
        }
      },
      detail: {
        valueAnimation: true,
        precision: 1
      },
      title: {
        offsetCenter: [0, '-50%']
      },
      data: [
        {
          value: EchartData.value,
          name: 'PLP',
        }
      ]
    },
    {
      type: 'gauge',
      min: 0,
      max: 60,
      splitNumber: 6,
      axisLine: {
        lineStyle: {
          color: [[1, '#000']],
          width: 1
        }
      },
      splitLine: {
        distance: -3,
        length: 9,
        lineStyle: {
          color: '#000'
        }
      },
      axisTick: {
        distance: 0,
        length: 5,
        lineStyle: {
          color: '#000'
        }
      },
      axisLabel: {
        distance: 10,
        fontSize: 12,
        color: '#000'
      },
      pointer: {
        show: false
      },
      title: {
        show: false
      },
      anchor: {
        show: true,
        size: 7,
        itemStyle: {
          color: '#000'
        }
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