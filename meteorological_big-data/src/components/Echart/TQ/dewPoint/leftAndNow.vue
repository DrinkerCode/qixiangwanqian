<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps, onUnmounted, onBeforeUnmount, watchEffect } from 'vue';
  import * as echarts from 'echarts';
  import 'echarts-gl'; // 引入 3D 扩展包
  const chartContainer = ref<HTMLDivElement | null>(null);
  let chart: echarts.ECharts | null = null;
  interface DataItem {
    name: string;
    data: number[];
  }
const props = defineProps<{
    DataItem: DataItem[];
}>();


const localData = ref(props.DataItem);
watchEffect(() => {
 initChart(localData.value);
}); 
  // 计算总数据
  const totalData = localData.value.reduce(
    (acc, curr) => acc.map((val, index) => val + curr.data[index]),
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0]
  );
  
  onBeforeUnmount(() => {
    if (chart) {
      chart.dispose(); // 调用dispose方法卸载ECharts实例
      chart = null; // 清空引用，避免内存泄漏
    }
  });
  
function initChart(Data: DataItem[]) {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    
    // 定义表格数据与配置
    // 表头数据
    const options: any = {
        // backgroundColor: "#344b58",
    "title": {
        "text": Data[0].name+"-"+Data[1].name+"露点温度对比",
        "subtext":'数据来源:NCDC',
        x: "4%",

        textStyle: {
            fontSize: '22',
            fontFamily:'宋体'
        },
        subtextStyle: {
            fontSize: '12',
            fontFamily:'宋体'

        },
    },
    "toolbox": {
      feature: {
        dataZoom: {
          yAxisIndex: 'none'
        },
        restore: {},
        saveAsImage: {},
        dataZoomReset: {} // 添加刷新工具
      }
    },
    "tooltip": {
        "trigger": "axis",
        "axisPointer": {
            "type": "shadow",
            textStyle: {
                color: "#fff"
            }

        },
    },
    "grid": {
        "borderWidth": 0,
        "top": 110,
        "bottom": 95,
        textStyle: {
            color: "#fff"
        }
    },
    "legend": {
        left:'center',
        top: '8%',
        textStyle: {
            color: '#90979c',
        },
        "data": [Data[0].name,Data[1].name]
    },
     

    "calculable": true,
    "xAxis": [{
        "type": "category",
        "axisLine": {
            lineStyle: {
                color: '#90979c'
            }
        },
        "splitLine": {
            "show": false
        },
        "axisTick": {
            "show": false
        },
        "splitArea": {
            "show": false
        },
        "axisLabel": {
            "interval": 0,

        },
        "data": ["1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"],
    }],
    "yAxis": [{
        "type": "value",
        "splitLine": {
            "show": false
        },
        "axisLine": {
            lineStyle: {
                color: '#90979c'
            }
        },
        "axisTick": {
            "show": false
        },
        "axisLabel": {
            "interval": 0,

        },
        "splitArea": {
            "show": false
        },

    }],
    "dataZoom": [{
        "show": true,
        "height": 30,
        "xAxisIndex": [
            0
        ],
        bottom: 30,
        "start": 10,
        "end": 80,
        handleIcon: 'path://M306.1,413c0,2.2-1.8,4-4,4h-59.8c-2.2,0-4-1.8-4-4V200.8c0-2.2,1.8-4,4-4h59.8c2.2,0,4,1.8,4,4V413z',
        handleSize: '110%',
        handleStyle:{
            color:"#d3dee5",
            
        },
           textStyle:{
            color:"#fff"},
           borderColor:"#90979c"
        
        
    }, {
        "type": "inside",
        "show": true,
        "height": 15,
        "start": 1,
        "end": 35
    }],
    "series": Data.map((series) => ({
      ...series,
      type: 'bar', // 添加类型
      stack: '总量', // 添加堆叠属性
      itemStyle: {
        normal: {
          label: {
            show: true,
            position: 'inside',
            formatter: function (p:any) {
              return p.value > 0 ? p.value : '';
            },
          },
        },
      },
    }))
    
    };
  
    // 加载图表配置
    chart.setOption(options);
  }
  
  onMounted(() => {
    initChart(localData.value); // 传递 smooth、boundaryGap 和 areaStyle 参数
  });
  </script>