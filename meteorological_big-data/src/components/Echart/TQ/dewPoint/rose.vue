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
  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    
    // 定义表格数据与配置
        var weekDay = 0;
    var data = [{
        name: '温度（℃）',
        value: [-19, -16, -11.1, -13.8, -15.4, -19.5, -19]
    }, {
        name: '大气压力（+1000Pa）',
        value: [46.1, 46.3, 45, 45.6, 47.3, 44.8, 43.9]
    }, {
        name: '露点温度（℃）',
        value: [-21.4, -18.1, -15.9, -17.4, -17.5, -22.1, -21.6]
    }]

    // 表头数据
    const options: any = {
    title:{
        text: '露点影响因子样例',
        subtext: '数据来源：2023年NCDC',
        left: 'right',
        top: '89%',
        textStyle: {
            fontSize: 12
        }
    },
    tooltip: {
        trigger: 'item',
        padding: 10,
        backgroundColor: '#222',
        borderColor: '#777',
        borderWidth: 1

    },
    angleAxis: {
        type: 'category',
        show:false,
        z: 10
    },
    polar: {
        center: ['50%', '50%'],
        radius: 130,
    },
    radiusAxis: {},
    series: [{
        type: 'line',
        data: [
            data["0"].value["0"],
            data["0"].value["1"],
            data["0"].value["2"],
            data["0"].value["3"],
            data["0"].value["4"],
            data["0"].value["5"],
            data["0"].value["6"],
        ],
        coordinateSystem: 'polar',
        name: data["0"].name,
        // stack: 'a',
        itemStyle: {
            normal: {
                borderWidth: 4,
                borderColor: '#ffffff',
            },
            emphasis: {
                borderWidth: 0,
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
            }
        }
    }, {
        type: 'bar',
        data: [
            data["1"].value["0"],
            data["1"].value["1"],
            data["1"].value["2"],
            data["1"].value["3"],
            data["1"].value["4"],
            data["1"].value["5"],
            data["1"].value["6"],
        ],
        coordinateSystem: 'polar',
        name: data["1"].name,
        stack: 'a',
        itemStyle: {
            normal: {
                borderWidth: 4,
                borderColor: '#ffffff',
            },
            emphasis: {
                borderWidth: 0,
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
            }
        }
    }, {
        type: 'bar',
        data: [
            data["2"].value["0"],
            data["2"].value["1"],
            data["2"].value["2"],
            data["2"].value["3"],
            data["2"].value["4"],
            data["2"].value["5"],
            data["2"].value["6"],
        ],
        coordinateSystem: 'polar',
        name: data["2"].name,
        stack: 'a',
        itemStyle: {
            normal: {
                borderWidth: 3,
                borderColor: '#ffffff',
            },
            emphasis: {
                borderWidth: 3,
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
            }
        }
    }, {
        name: '影响因子',
        type: 'pie',
        radius: ['90%', '95%'],
        avoidLabelOverlap: false,
        label: {
            normal: {
                show: false,
                position: 'outside',
                formatter: '{b} : {c} ({d}%)'

            },
            emphasis: {
                show: false,
                textStyle: {
                    fontSize: '15',
                    fontWeight: 'normal'
                }
            }
        },
        labelLine: {
            normal: {
                show: false
            }
        },
        data: [{
            value: data["0"].value["0"],
            name: data["0"].name
        }, {
            value: data["1"].value["0"],
            name: data["1"].name
        }, {
            value: data["2"].value["0"],
            name: data["2"].name
        }],
        legend: {
            show: true,
            orient: 'vertical',
            x: 'right',
            y: 'top',
            data: [data["0"].name, data["1"].name, data["2"].name, ]
        },
        itemStyle: {
            normal: {
                borderWidth: 3,
                borderColor: '#ffffff',
            },
            emphasis: {
                borderWidth: 3,
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
            }
        }
    }]
    };
  
    // 加载图表配置
    chart.setOption(options);
    
  }
  
  onMounted(() => {
    initChart(); // 传递 smooth、boundaryGap 和 areaStyle 参数
  });
  </script>