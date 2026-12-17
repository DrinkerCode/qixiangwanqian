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
  { name: '风向', value: 1234 }, // 专业程度：1234
  { name: '风向观测', value: 2678 }, // 专业程度：5678
  { name: '风向分布', value: 3012 }, // 专业程度：9012
  { name: '风向变化', value: 3456 }, // 专业程度：3456
  { name: '风向波动', value: 2890 }, // 专业程度：7890
  { name: '风向异常', value: 4567 }, // 专业程度：4567
  { name: '风向与气候的关系', value: 2901 }, // 专业程度：8901
  { name: '风向与气温的关系', value: 3678 }, // 专业程度：5678
  { name: '风向与降水的关系', value: 2012 }, // 专业程度：9012
  { name: '风向与海洋环流的关系', value: 3456 }, // 专业程度：3456
  { name: '风向与风暴潮的关系', value: 3890 }, // 专业程度：7890
  { name: '风向与洪水的关系', value: 2567 }, // 专业程度：4567
  { name: '风向与海平面上升的关系', value: 2901 }, // 专业程度：8901
  { name: '风向与气候变化的关系', value: 3678 }, // 专业程度：5678
  { name: '风向与大气污染的关系', value: 2012 }, // 专业程度：9012
  { name: '风向与航空运输的关系', value: 3456 }, // 专业程度：3456
  { name: '风向与航海安全的关系', value: 3890 }, // 专业程度：7890
  { name: '风向与渔业生产的关系', value: 2567 }, // 专业程度：4567
  { name: '风向与海洋生物多样性关系', value: 3901 }, // 专业程度：8901
  { name: '风向与海岸带保护的关系', value: 2678 }, // 专业程度：5678
  { name: '风向与能源开采的关系', value: 1012 }, // 专业程度：9012
  { name: '风向与国防安全的关系', value: 3456 }, // 专业程度：3456
  { name: '风向与旅游休闲的关系', value: 2890 }, // 专业程度：7890
  { name: '风向与城市规划的关系', value: 3567 }, // 专业程度：4567
  { name: '风向与灾害风险管理的关系', value: 2901 }, // 专业程度：8901
  { name: '风向与公众健康的关系', value: 3678 }, // 专业程度：5678
  { name: '风向与环境影响评价的关系', value: 2012 }, // 专业程度：9012
  { name: '风向与生态系统响应', value: 3456 }, // 专业程度：3456
  { name: '风向与生物地球化学过程', value: 1890 }, // 专业程度：7890
  { name: '风向与生物多样性变化', value: 2567 }, // 专业程度：4567
  { name: '风向与冰川融化', value: 3901 }, // 专业程度：8901
  { name: '风向与农业生产', value: 2678 }, // 专业程度：5678
  { name: '风向与森林生态系统', value: 1012 }, // 专业程度：9012
  { name: '风向与水文循环', value: 3456 }, // 专业程度：3456
  { name: '风向与气候变化适应', value: 2890 }, // 专业程度：7890
  { name: '风向与气候模型', value: 3567 }, // 专业程度：4567
  { name: '风向与气候预测', value: 2901 }, // 专业程度：8901
  { name: '风向与气候政策', value: 1678 }, // 专业程度：5678
  { name: '风向与气候教育', value: 2012 }, // 专业程度：9012
  { name: '风向与风能利用', value: 3456 }, // 专业程度：3456
  { name: '风向与风灾防治', value: 2890 }, // 专业程度：7890
  { name: '风向与风蚀防治', value: 1567 }, // 专业程度：4567
  { name: '风向与风能发电', value: 3901 }, // 专业程度：8901
  { name: '风向与风能资源评估', value: 2678 }, // 专业程度：5678
  { name: '风向与风力工程', value: 1012 }, // 专业程度：9012
  { name: '风向与风洞实验', value: 3456 },
  { name: '风向观测', value: 3678 }, // 专业程度：5678
  { name: '风向分布', value: 1012 }, // 专业程度：9012
  { name: '风向变化', value: 3456 }, // 专业程度：3456
  { name: '风向波动', value: 2890 }, // 专业程度：7890
  { name: '风向异常', value: 3567 }, // 专业程度：4567
  { name: '风向与气候的关系', value: 2901 }, // 专业程度：8901
  { name: '风向与气温的关系', value: 1678 }, // 专业程度：5678
  { name: '风向与降水的关系', value: 3012 }, // 专业程度：9012
  { name: '风向与海洋环流的关系', value: 3456 }, // 专业程度：3456
  { name: '风向与风暴潮的关系', value: 2890 }, // 专业程度：7890
  { name: '风向与洪水的关系', value: 2567 }, // 专业程度：4567
  { name: '风向与海平面上升的关系', value: 3901 }, // 专业程度：8901
  { name: '风向与气候变化的关系', value: 3678 }, // 专业程度：5678
  { name: '风向与大气污染的关系', value: 2012 }, // 专业程度：9012
  { name: '风向与航空运输的关系', value: 1456 }, // 专业程度：3456
  { name: '风向与航海安全的关系', value: 3890 }, // 专业程度：7890
  { name: '风向与渔业生产的关系', value: 2567 }, // 专业程度：4567
  { name: '风向与海洋生物多样性关系', value: 3901 }, // 专业程度：8901
  { name: '风向与海岸带保护的关系', value: 2678 }, // 专业程度：5678
  { name: '风向与能源开采的关系', value: 3012 }, // 专业程度：9012
  { name: '风向与国防安全的关系', value: 3456 }, // 专业程度：3456
  { name: '风向与旅游休闲的关系', value: 2890 }, // 专业程度：7890
  { name: '风向与城市规划的关系', value: 2567 }, // 专业程度：4567
  { name: '风向与灾害风险管理的关系', value: 1901 }, // 专业程度：8901
  { name: '风向与公众健康的关系', value: 2678 }, // 专业程度：5678
  { name: '风向与环境影响评价的关系', value: 2012 }, // 专业程度：9012
  { name: '风向与生态系统响应', value: 3456 }, // 专业程度：3456
  { name: '风向与生物地球化学过程', value: 3890 }, // 专业程度：7890
  { name: '风向与生物多样性变化', value: 4567 }, // 专业程度：4567
  { name: '风向与冰川融化', value: 3901 }, // 专业程度：8901
  { name: '风向与农业生产', value: 2678 }, // 专业程度：5678
  { name: '风向与森林生态系统', value: 2012 }, // 专业程度：9012
  { name: '风向与水文循环', value: 3456 }, // 专业程度：3456
  { name: '风向与气候变化适应', value: 3890 }, // 专业程度：7890
  { name: '风向与气候模型', value: 2567 }, // 专业程度：4567
  { name: '风向与气候预测', value: 3901 }, // 专业程度：8901
  { name: '风向与气候政策', value: 2678 }, // 专业程度：5678
  { name: '风向与气候教育', value: 3012 }, // 专业程度：9012
  { name: '风向与风能利用', value: 3456 }, // 专业程度：3456
  { name: '风向与风灾防治', value: 3890 }, // 专业程度：7890
  { name: '风向与风蚀防治', value: 2567 }, // 专业程度：4567
  { name: '风向与风能发电', value: 2901 }, // 专业程度：8901
  { name: '风向与风能资源评估', value: 3678 }, // 专业程度：5678
  { name: '风向与风力工程', value: 2012 }, // 专业程度：9012
  { name: '风向与风洞实验', value: 3456 } // 专业程度：3456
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