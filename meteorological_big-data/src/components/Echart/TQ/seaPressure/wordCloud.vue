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
  { name: '海平面气压', value: 1234 }, // 专业程度：1234
  { name: '海平面气压测量', value: 5678 }, // 专业程度：5678
  { name: '海平面气压分布', value: 9012 }, // 专业程度：9012
  { name: '海平面气压变化', value: 3456 }, // 专业程度：3456
  { name: '海平面气压波动', value: 7890 }, // 专业程度：7890
  { name: '海平面气压异常', value: 4567 }, // 专业程度：4567
  { name: '海平面气压与气候的关系', value: 8901 }, // 专业程度：8901
  { name: '海平面气压与风的关系', value: 5678 }, // 专业程度：5678
  { name: '海平面气压与温度的关系', value: 9012 }, // 专业程度：9012
  { name: '海平面气压与降水的关系', value: 3456 }, // 专业程度：3456
  { name: '海平面气压与海洋环流的关系', value: 7890 }, // 专业程度：7890
  { name: '海平面气压与风暴潮的关系', value: 4567 }, // 专业程度：4567
  { name: '海平面气压与洪水的关系', value: 8901 }, // 专业程度：8901
  { name: '海平面气压与海平面上升的关系', value: 5678 }, // 专业程度：5678
  { name: '海平面气压与气候变化的关系', value: 9012 }, // 专业程度：9012
  { name: '海平面气压与大气污染的关系', value: 3456 }, // 专业程度：3456
  { name: '海平面气压与航空运输的关系', value: 7890 }, // 专业程度：7890
  { name: '海平面气压与航海安全的关系', value: 4567 }, // 专业程度：4567
  { name: '海平面气压与渔业生产的关系', value: 8901 }, // 专业程度：8901
  { name: '海平面气压与海洋生物多样性关系', value: 5678 }, // 专业程度：5678
  { name: '海平面气压与海岸带保护的关系', value: 9012 }, // 专业程度：9012
  { name: '海平面气压与能源开采的关系', value: 3456 }, // 专业程度：3456
  { name: '海平面气压与国防安全的关系', value: 7890 }, // 专业程度：7890
  { name: '海平面气压与旅游休闲的关系', value: 4567 }, // 专业程度：4567
  { name: '海平面气压与城市规划的关系', value: 8901 }, // 专业程度：8901
  { name: '海平面气压与灾害风险管理的关系', value: 5678 }, // 专业程度：5678
  { name: '海平面气压与公众健康的关系', value: 9012 }, // 专业程度：9012
  { name: '海平面气压与环境影响评价的关系', value: 3456 }, // 专业程度：3456
  { name: '海平面气压与海洋生态系统的响应', value: 7890 }, // 专业程度：7890
  { name: '海平面气压与海洋酸化的关系', value: 4567 }, // 专业程度：4567
  { name: '海平面气压与海洋沉积物分布的关系', value: 8901 }, // 专业程度：8901
  { name: '海平面气压与海洋声学传播的关系', value: 5678 }, // 专业程度：5678
  { name: '海平面气压与海洋生物生产力的关系', value: 9012 }, // 专业程度：9012
  { name: '海平面气压与海洋生态系统服务的关系', value: 3456 }, // 专业程度：3456
  { name: '海平面气压与海洋资源开发的关系', value: 7890 }, // 专业程度：7890
  { name: '海平面气压与海洋环境监测的关系', value: 4567 }, // 专业程度：4567
  { name: '海平面气压与海洋环境保护的关系', value: 8901 }, // 专业程度：8901
  { name: '海平面气压与海洋科学研究的关系', value: 5678 }, // 专业程度：5678
  { name: '海平面气压与海洋政策制定的关系', value: 9012 }, // 专业程度：9012
  { name: '海平面气压与海洋经济发展的关系', value: 3456 }, // 专业程度：3456
  { name: '海平面气压与海洋教育科普的关系', value: 7890 } // 专业程度：7890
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