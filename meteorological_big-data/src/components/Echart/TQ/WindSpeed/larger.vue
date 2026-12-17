<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount } from 'vue';
  import * as echarts from 'echarts';
  const chartContainer = ref<HTMLDivElement | null>(null);
    let chart: echarts.ECharts | null = null;
onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
  function generateRandomData() {
    const place = '北京';
    const numDates = Math.floor(Math.random() * 2970) + 30; // 生成30到3000个日期
    const dates = [];
    const data = [];

    for (let i = 0; i < numDates; i++) {
        const randomYear = 2010 + Math.floor(Math.random() * 10); // 随机生成2025到2034年之间的年份
        dates.push(randomYear.toString());
        data.push(Math.floor(Math.random() * (100 - 20 + 1)) + 20); // 随机生成20到100之间的数据
    }

    return {
        Place: place,
        date: dates,
        data: data
    };
}

const EChartsData = generateRandomData();
console.log(EChartsData);

  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    // 表头数据
    const options: any = {
        tooltip: {
    trigger: 'axis',
  position: function (pt: any[]) {
      return [pt[0], '10%'];
  }
  },
  title: {
    left: 'center',
    text: EChartsData.Place+EChartsData.date[0]+'-'+EChartsData.date[EChartsData.date.length-1]+'风速表'
  },
  toolbox: {
    feature: {
      dataZoom: {
        yAxisIndex: 'none'
      },
      restore: {},
      saveAsImage: {}
    }
  },
  xAxis: {
    type: 'category',
    boundaryGap: false,
    data: EChartsData.date,
  },
  yAxis: {
    type: 'value',
    boundaryGap: [0, '100%']
  },
  dataZoom: [
    {
      type: 'inside',
      start: 0,
      end: 10
    },
    {
      start: 0,
      end: 10
    }
  ],
  series: [
    {
      name: '当日风速',
      type: 'line',
      symbol: 'none',
      sampling: 'lttb',
      itemStyle: {
        color: 'rgb(255, 70, 131)'
      },
      areaStyle: {
        color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
          {
            offset: 0,
            color: 'rgb(255, 158, 68)'
          },
          {
            offset: 1,
            color: 'rgb(255, 70, 131)'
          }
        ])
      },
      data: EChartsData.data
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