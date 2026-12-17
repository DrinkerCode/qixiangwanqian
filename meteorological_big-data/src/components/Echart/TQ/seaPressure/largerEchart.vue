<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount } from 'vue';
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


function generateRandomData(numEntries:number) {
  const provinces = ['上海',  '广东', '浙江', '福建', '海南'];

    const numProvinces = provinces.length;
    const randomData = [];

    for (let i = 0; i < numEntries; i++) {
        const randomDate = new Date(+(new Date()) - Math.floor(Math.random() * numEntries * 24 * 60 * 60 * 1000));
        const formattedDate = randomDate.toISOString().slice(0,10);
        for (let j = 0; j < numProvinces; j++) {
            const randomValue = Math.floor(Math.random() * (50 - 10 + 1)) + 1000;
            randomData.push([formattedDate, randomValue, provinces[j]]);
        }
    }

    return randomData;
}

const EchartData = generateRandomData(24);




  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    
    // 定义表格数据与配置


    // 表头数据
    const options: any = {
      title: {
    text: '站点观测海平面压力',
    subtext: '数据来源NCDC',
    left: 'center'
  },
        tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'line',
      lineStyle: {
        color: 'rgba(0,0,0,0.2)',
        width: 1,
        type: 'solid'
      }
    }
  },


  singleAxis: {
    top: 50,
    bottom: 50,
    axisTick: {},
    axisLabel: {},
    type: 'time',
    axisPointer: {
      animation: true,
      label: {
        show: true
      }
    },
    splitLine: {
      show: true,
      lineStyle: {
        type: 'dashed',
        opacity: 0.2
      }
    }
  },

  series: [
    {
      type: 'themeRiver',
      emphasis: {
        itemStyle: {
          shadowBlur: 20,
          shadowColor: 'rgba(0, 0, 0, 0.8)'
        }
      },
      data: EchartData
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