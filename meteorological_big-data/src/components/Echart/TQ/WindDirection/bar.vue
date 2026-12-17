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
const Echart = [
  {
    name:'正北',
    data:[320, 332, 301, 334, 390, 330, 320]
  },
  {
    name:'正东',
    data:[220, 182, 191, 234, 290, 330, 310]
  }
  ,
  {
    name:'正南',
    data:[820, 932, 901, 934, 1290, 1330, 1320]
  },
  {
    name:'正西',
    data:[120, 132, 101, 134, 90, 230, 210]
  },
  {
    name:'东北',
    data:[123, 122, 111, 123, 43, 270, 410]
  },
  {
    name:'东南',
    data:[220, 332, 201, 194, 10, 239, 220]
  },
  {
    name:'西南',
    data:[123, 232, 131, 114, 190, 30, 230]
  },
  {
    name:'西北',
    data:[130, 232, 121, 136, 92, 20, 110]
 }
]

  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    // 表头数据
    const options: any = {
        tooltip: {
    trigger: 'axis',
    axisPointer: {
      type: 'shadow'
    }
  },
//   legend: {},
  grid: {
    left: '3%',
    right: '4%',
    bottom: '3%',
    containLabel: true
  },
  xAxis: [
    {
      type: 'category',
      data: ['2017','2018', '2019', '2020', '2021', '2022', '2023']
    }
  ],
  yAxis: [
    {
      type: 'value'
    }
  ],
  series: [
    {
      name: Echart[0].name,
      type: 'bar',
      emphasis: {
        focus: 'series'
      },
      data:  Echart[0].data
    },
    {
      name: Echart[1].name,
      type: 'bar',
      stack: 'Ad',
      emphasis: {
        focus: 'series'
      },
      data: Echart[1].data
    },
    {
      name:  Echart[2].name,
      type: 'bar',
      stack: 'Ad',
      emphasis: {
        focus: 'series'
      },
      data: Echart[2].data
    },
    {
      name: Echart[3].name,
      type: 'bar',
      stack: 'Ad',
      emphasis: {
        focus: 'series'
      },
      data:Echart[3].data
    },
    {
      name: Echart[4].name,
      type: 'bar',
      data: Echart[4].data,
      emphasis: {
        focus: 'series'
      },
      markLine: {
        lineStyle: {
          type: 'dashed'
        },
        data: [[{ type: 'min' }, { type: 'max' }]]
      }
    },
    {
      name: Echart[5].name,
      type: 'bar',
      barWidth: 5,
      stack: 'Search Engine',
      emphasis: {
        focus: 'series'
      },
      data: Echart[5].data
    },
    {
      name:Echart[6].name,
      type: 'bar',
      stack: 'Search Engine',
      emphasis: {
        focus: 'series'
      },
      data: Echart[6].data
    },
    {
      name: Echart[7].name,
      type: 'bar',
      stack: 'Search Engine',
      emphasis: {
        focus: 'series'
      },
      data: Echart[7].data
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