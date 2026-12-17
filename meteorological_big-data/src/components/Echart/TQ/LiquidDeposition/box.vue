<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps, onUnmounted, onBeforeUnmount } from 'vue';
  import * as echarts from 'echarts';
  let chart: echarts.ECharts | null = null;
  
  onBeforeUnmount(() => {
    if (chart) {
      chart.dispose();
      chart = null;
    }
  });
  
  const rainfallData = [
    [10, 25, 3, 55, 80,], 
    [20, 30, 2, 3, 100],
    [15, 28, 4, 5, 90],
    [18, 22, 6, 7, 85]
  ];
  
  const chartContainer = ref<HTMLDivElement | null>(null);
  
  async function initChart() {
    if (!chartContainer.value) return;
  
    const chart = echarts.init(chartContainer.value);
  
    const options: any = {
      title: {
        text: '降雨量分析',
        x: 'center',
        y: 20,
        textStyle: {
          color: '#3259B8',
          fontSize: 16,
          fontFamily: '宋体',
        },
      },
      tooltip: {
        trigger: 'item',
        axisPointer: {
          type: 'shadow',
        },
      },
      grid: {
        left: '15%',
        right: '10%',
      },
      xAxis: {
        type: 'category',
        data: ['第一季度', '第二季度', '第三季度','第四季度'], // 替换为实际时间段或地点信息
  
        nameTextStyle: {
          color: '#3259B8',
          fontSize: 14,
        },
        axisTick: {
          show: false,
        },
        axisLine: {
          lineStyle: {
            color: '#3259B8',
          },
        },
        splitLine: {
          show: false,
        },
      },
  
      yAxis: {
        type: 'value',
  
        name: '降雨量（毫米）', // 更改 Y 轴名称
        nameTextStyle: {
          color: '#3259B8',
          fontSize: 14,
        },
        axisLabel: {
          formatter: '{value} mm',
        },
        axisTick: {
          show: false,
        },
        axisLine: {
          lineStyle: {
            color: '#3259B8',
          },
        },
        splitLine: {
          lineStyle: {
            color: '#A7BAFA',
          },
        },
      },
      series: [
        {
          name: '降雨量箱线图',
          type: 'boxplot',
          data: rainfallData,
          itemStyle: {
            normal: {
              borderColor: {
                type: 'linear',
                x: 0,
                y: 0,
                x2: 0,
                y2: 1,
                colorStops: [
                  {
                    offset: 0,
                    color: '#F02FC2', // 0% 处的颜色
                  },
                  {
                    offset: 1,
                    color: '#3EACE5', // 100% 处的颜色
                  },
                ],
                globalCoord: false, // 缺省为 false
              },
              borderWidth: 2,
              color: {
                type: 'linear',
                x: 0,
                y: 0,
                x2: 0,
                y2: 1,
                colorStops: [
                  {
                    offset: 0,
                    color: 'rgba(240,47,194,0.7)', // 0% 处的颜色
                  },
                  {
                    offset: 1,
                    color: 'rgba(62,172,299,0.7)', // 100% 处的颜色
                  },
                ],
                globalCoord: false, // 缺省为 false
              },
            },
          },
          tooltip: {
            formatter: function (param: any) {
              return [
                '下四分位数: ' + param.data[5] + ' mm',
                '上四分位数: ' + param.data[4] + ' mm',
                '中位数: ' + param.data[3] + ' mm',
                '最大值: ' + param.data[2] + ' mm',
                '最小值: ' + param.data[1] + ' mm',
              ].join('<br/>');
            },
          },
        },
      ],
    };
  
    chart.setOption(options);
  }
  
  onMounted(() => {
    initChart();
  });
  </script>