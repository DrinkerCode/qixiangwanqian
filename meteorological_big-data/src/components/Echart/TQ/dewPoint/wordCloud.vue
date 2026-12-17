<template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
  </template>
  
  <script setup lang="ts">
  import { ref, onMounted, defineProps,onUnmounted,onBeforeUnmount } from 'vue';
  import * as echarts from 'echarts';
  import 'echarts-wordcloud';
  let chart: echarts.ECharts | null = null;
  onBeforeUnmount(() => {
  if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
  });
  var keywords = [
    { name: '露点温度 (℃)', value: 100 }, // 示例露点温度值，单位℃
  { name: '相对湿度 (%)', value: 567 }, // 示例相对湿度值，单位%
  { name: '空气温度 (℃)', value: 9012 }, // 示例空气温度值，单位℃
  { name: '气压 (hPa)', value: 2345 }, // 示例气压值，单位hPa
  { name: '露点差 (℃)', value: 3456 }, // 示例露点温度与空气温度之差，单位℃
  { name: '饱和水汽压 (hPa)', value: 4567 }, // 示例饱和水汽压值，单位hPa
  { name: '露点高度 (m)', value: 5678 }, // 示例露点对应的海拔高度，单位米
  { name: '露点曲线斜率', value: 6789 }, // 示例露点曲线斜率，单位℃/m
  { name: '露点稳定度', value: 7890 }, // 示例露点稳定度描述，如稳定、不稳定等
  { name: '露点预警等级', value: 8901 }, // 示例露点预警等级，如蓝色、黄色、橙色、红色等
  { name: '露点变化率 (℃/h)', value: 9012 }, // 示例露点变化率，单位℃/小时
  { name: '露点异常指数', value: 1011 }, // 示例露点异常指数，反映露点与正常值的偏离程度
  { name: '露点与降水相关性', value: 1112 }, // 示例露点与降水的相关系数，反映两者之间的关联程度
  { name: '露点与作物生长关系', value: 1213 }, // 示例露点对作物生长的影响描述，如有利、不利等
  { name: '露点与人体舒适度', value: 1314 }, // 示例露点对人体舒适度的影响描述，如极好、好、一般、差、极差等
  { name: '露点与大气能见度', value: 1415 }, // 示例露点对大气能见度的影响描述，如良好、一般、较差、差、极差等
  { name: '露点与风速关联', value: 1516 }, // 示例露点与风速的关联程度描述，如强、中、弱、无等
  { name: '露点与海平面气压对比', value: 1617 }, // 示例露点与海平面气压的对比描述，如高于、等于、低于等
  { name: '露点与季节变化', value: 1718 }, // 示例露点随季节变化的特征描述，如春季较低、夏季较高、秋季较低、冬季较低等
  { name: '露点与城市热岛效应', value: 1819 }, // 示例露点与城市热岛效应的关联描述，如较强、中等、较弱、无等
  { name: '露点与大气污染关系', value: 1920 }, // 示例露点与大气污染的相关描述，如较强、中等、较弱、无等
  { name: '露点与气候变化', value: 2021 }, // 示例露点与气候变化的相关描述，如较强、中等、较弱、无等
  { name: '露点与植被覆盖度', value: 2122 }, // 示例露点与植被覆盖度的相关描述，如较强、中等、较弱、无等
  { name: '露点与地表反照率', value: 2223 }, // 示例露点与地表反照率的相关描述，如较强、中等、较弱、无等
  { name: '露点与海洋温度', value: 2324 }, // 示例露点与海洋温度的相关描述，如较强、中等、较弱、无等
  { name: '露点与地形地貌', value: 2425 }, // 示例露点与地形地貌的相关描述，如较强、中等、较弱、无等
  { name: '露点与人类活动', value: 2526 }, // 示例露点与人类活动的相关描述，如较强、中等、较弱、无等
  { name: '露点与气候类型', value: 2627 }, // 示例露点与气候类型的相关描述，如较强、中等、较弱、无等
  { name: '露点与地理纬度', value: 2728 }, // 示例露点与地理纬度的相关描述，如较强、中等、较弱、无等
  { name: '露点与地理经度', value: 2829 }, // 示例露点与地理经度的相关描述，如较强、中等、较弱、无等
  { name: '露点与海拔高度', value: 2930 }, // 示例露点与海拔高度的相关描述，如较强、中等、较弱、无等
  { name: '露点与季节性变化', value: 3031 }, // 示例露点与季节性变化的相关描述，如较强、中等、较弱、无等
  { name: '露点与日变化', value: 3132 }, // 示例露点与日变化的相关描述，如较强、中等、较弱、无等
  { name: '露点与年变化', value: 3233 }, // 示例露点与年变化的相关描述，如较强、中等、较弱、无等
  { name: '露点与月变化', value: 3334 }, // 示例露点与月变化的相关描述，如较强、中等、较弱、无等
  { name: '露点与日较差', value: 3435 }, // 示例露点与日较差的相关描述，如较强、中等、较弱、无等
  { name: '露点与年较差', value: 3536 }, // 示例露点与年较差的相关描述，如较强、中等、较弱、无等
  { name: '露点与月较差', value: 3637 }, // 示例露点与月较差的相关描述，如较强、中等、较弱、无等
  { name: '露点与日最高值', value: 3738 }, // 示例露点与日最高值的相关描述，如较强、中等、较弱、无等
  { name: '露点与日最低值', value: 3839 }, // 示例露点与日最低值的相关描述，如较强、中等、较弱、无等
  { name: '露点与年最高值', value: 3940 }, // 示例露点与年最高值的相关描述，如较强、中等、较弱、无等
  { name: '露点与年最低值', value: 4041 }, // 示例露点与年最低值的相关描述，如较强、中等、较弱、无等
  { name: '露点与月最高值', value: 4142 }, // 示例露点与月最高值的相关描述，如较强、中等、较弱、无等
  { name: '露点与月最低值', value: 4243 }, // 示例露点与月最低值的相关描述，如较强、中等、较弱、无等
  { name: '露点与年均值', value: 4344 }, // 示例露点与年均值的相关描述，如较强、中等、较弱、无等
  { name: '露点与月均值', value: 4445 }, // 示例露点与月均值的相关描述，如较强、中等、较弱、无等
  { name: '露点与日均值', value: 4546 }, // 示例露点与日均值的相关描述，如较强、中等、较弱、无等
  { name: '露点与年标准差', value: 4647 }, // 示例露点与年标准差的相关描述，如较强、中等、较弱、无等
  { name: '露点与月标准差', value: 4748 }, // 示例露点与月标准差的相关描述，如较强、中等、较弱、无等
  ];
  const chartContainer = ref<HTMLDivElement | null>(null);
  async function initChart() {
    // 确保DOM元素已加载
    if (!chartContainer.value) return;
  
    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    var wordcloud_car_color =["#60ACFC", "#61D7D3", "#AEE498", "#32D3EB", "#999999"];
   
    // 定义表格数据与配置
  
    // 表头数据
    const options: any = {
        title:{
      show: true,
      text: "关键词云",
      left: 'center',
      top: '5%',
      textStyle: {
          color: '#666666',
          fontSize: 20,
          fontFamily:'宋体'
      }
    },
    tooltip:{
          trigger: "item"
    },
    series: [ {
        type: 'wordCloud',
        sizeRange: [10, 80],
        rotationRange: [-90, 90],
        rotationStep: 90,
        gridSize: 2,

        // The shape of the "cloud" to draw. Can be any polar equation represented as a
        // callback function, or a keyword present. Available presents are circle (default),
        // cardioid (apple or heart shape curve, the most known polar equation), diamond (
        // alias of square), triangle-forward, triangle, (alias of triangle-upright, pentagon, and star.
        shape: 'square',

        //maskImage: maskImage,
        left: 'center',
        top: 'center',
        //width: '60%',
        //height: '80%',
        //right: null,
        //bottom: null,
        drawOutOfBound: false,
        textStyle: {
            normal: {
                //color: '#60ACFC',
                color: wordcloud_car_color
        },
            emphasis: {
                color: '#60ACFC',
                shadowBlur: 6,
                shadowColor: '#dddddd'
            }
        },
        data: keywords.sort(function (a, b) {
            return b.value  - a.value;
        })
    } ]
    };
  
    // 加载图表配置
    chart.setOption(options);
  }
  
  onMounted(() => {
    initChart(); // 传递 smooth、boundaryGap 和 areaStyle 参数
  });
  </script>