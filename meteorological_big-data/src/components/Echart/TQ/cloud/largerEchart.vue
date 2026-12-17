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
const EchartData=[
  {
    yearsList:['2018','2019','2020','2021'],
    FIVEName:['阴天','晴','多云','阵雨','雷阵雨'],
    value:[
      [100, 8, 0.4, -80, 2000],
      [60, 5, 0.3, -100, 1500],
      [120, 118, 130, 100, 99,],
      [100, 93, 50, 90, 70]]
  }
]
  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    
    // 定义表格数据与配置

    // 表头数据
    const options: any = {
  color: ['#67F9D8', '#FFE434', '#56A3F1', '#FF917C'],
  title: {
    text: EchartData[0].yearsList[0]+"-"+EchartData[0].yearsList[EchartData[0].yearsList.length-1]+'云量覆盖状况统计'
  },
  legend: {},
  radar: [
    {
      indicator: [
        { text: EchartData[0].FIVEName[0] },
        { text: EchartData[0].FIVEName[1] },
        { text: EchartData[0].FIVEName[2] },
        { text: EchartData[0].FIVEName[3] },
        { text: EchartData[0].FIVEName[4] }
      ],
      center: ['25%', '50%'],
      radius: 200,
      startAngle: 90,
      splitNumber: 4,
      shape: 'circle',
      axisName: {
        formatter: '【{value}】',
        color: '#428BD4'
      },
      splitArea: {
        areaStyle: {
          color: ['#77EADF', '#26C3BE', '#64AFE9', '#428BD4'],
          shadowColor: 'rgba(0, 0, 0, 0.2)',
          shadowBlur: 10
        }
      },
      axisLine: {
        lineStyle: {
          color: 'rgba(211, 253, 250, 0.8)'
        }
      },
      splitLine: {
        lineStyle: {
          color: 'rgba(211, 253, 250, 0.8)'
        }
      }
    },
    {
      indicator: [
        { text: EchartData[0].FIVEName[0], max: 150 },
        { text: EchartData[0].FIVEName[1], max: 150 },
        { text: EchartData[0].FIVEName[2], max: 150 },
        { text: EchartData[0].FIVEName[3], max: 120 },
        { text: EchartData[0].FIVEName[4], max: 108 },
      ],
      center: ['75%', '50%'],
      radius: 200,
      axisName: {
        color: '#fff',
        backgroundColor: '#666',
        borderRadius: 3,
        padding: [3, 5]
      }
    }
  ],
  series: [
    {
      type: 'radar',
      emphasis: {
        lineStyle: {
          width: 4
        }
      },
      data: [
        {
          value: EchartData[0].value[0],
          name: 'Data A'
        },
        {
          value: EchartData[0].value[1],
          name: 'Data B',
          areaStyle: {
            color: 'rgba(255, 228, 52, 0.6)'
          }
        }
      ]
    },
    {
      type: 'radar',
      radarIndex: 1,
      data: [
        {
          value:EchartData[0].value[2],
          name: 'Data C',
          symbol: 'rect',
          symbolSize: 12,
          lineStyle: {
            type: 'dashed'
          },
          label: {
            show: true,
            formatter: function (params: any) {
              return params.value as string;
            }
          }
        },
        {
          value: EchartData[0].value[3],
          name: 'Data D',
        }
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