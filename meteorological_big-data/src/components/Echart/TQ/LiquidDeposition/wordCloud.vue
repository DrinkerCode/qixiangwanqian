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
  { name: '降水量', value: 1234 }, // 关键程度：1234
  { name: '降雨量', value: 5678 }, // 关键程度：5678
  { name: '降雪量', value: 9012 }, // 关键程度：9012
  { name: '雨强', value: 3456 }, // 关键程度：3456
  { name: '雨滴直径', value: 7890 }, // 关键程度：7890
  { name: '降雪密度', value: 4567 }, // 关键程度：4567
  { name: '降水类型', value: 8901 }, // 关键程度：8901
  { name: '降水强度', value: 5678 }, // 关键程度：5678
  { name: '降水持续时间', value: 9012 }, // 关键程度：9012
  { name: '降水频率', value: 3456 }, // 关键程度：3456
  { name: '降水分布', value: 7890 }, // 关键程度：7890
  { name: '降水季节性', value: 4567 }, // 关键程度：4567
  { name: '降水年际变化', value: 8901 }, // 关键程度：8901
  { name: '降水日变化', value: 5678 }, // 关键程度：5678
  { name: '降水小时变化', value: 9012 }, // 关键程度：9012
  { name: '降水极端事件', value: 3456 }, // 关键程度：3456
  { name: '降水灾害', value: 7890 }, // 关键程度：7890
  { name: '降水对农业影响', value: 4567 }, // 关键程度：4567
  { name: '降水对水资源影响', value: 8901 }, // 关键程度：8901
  { name: '降水对生态环境影响', value: 5678 }, // 关键程度：5678
  { name: '降水对气候变化影响', value: 9012 }, // 关键程度：9012
  { name: '降水对城市排水系统影响', value: 3456 }, // 关键程度：3456
  { name: '降水对交通运输影响', value: 2890 }, // 关键程度：7890
  { name: '降水对电力供应影响', value: 4567 }, // 关键程度：4567
  { name: '降水对地质灾害影响', value: 8901 }, // 关键程度：8901
  { name: '降水对人类健康影响', value: 5678 }, // 关键程度：5678
  { name: '降水对建筑物影响', value: 9012 }, // 关键程度：9012
  { name: '降水对经济发展影响', value: 1456 }, // 关键程度：3456
  { name: '降水对旅游产业影响', value: 5890 }, // 关键程度：7890
  { name: '降水对保险业影响', value: 4567 }, // 关键程度：4567
  { name: '降水对灾害风险管理影响', value: 8901 }, // 关键程度：8901
  { name: '降水对政策制定影响', value: 3678 }, // 关键程度：5678
  { name: '降水对公众意识影响', value: 2012 }, // 关键程度：9012
  { name: '降水模式', value: 1234 }, // 关键程度：1234
  { name: '降水周期', value: 5678 }, // 关键程度：5678
  { name: '降水趋势', value: 9012 }, // 关键程度：9012
  { name: '降水预测', value: 3456 }, // 关键程度：3456
  { name: '降水模拟', value: 7890 }, // 关键程度：7890
  { name: '降水观测技术', value: 4567 }, // 关键程度：4567
  { name: '降水数据质量控制', value: 8901 }, // 关键程度：8901
  { name: '降水数据同化', value: 5678 }, // 关键程度：5678
  { name: '降水统计分析', value: 3012 }, // 关键程度：9012
  { name: '降水时空变异分析', value: 3456 }, // 关键程度：3456
  { name: '降水极端值识别', value: 2890 }, // 关键程度：7890
  { name: '降水灾害风险评估', value: 4567 }, // 关键程度：4567
  { name: '降水灾害应对策略', value: 8901 }, // 关键程度：8901
  { name: '降水水资源管理', value: 5678 }, // 关键程度：5678
  { name: '降水对生态系统服务影响', value: 1012 }, // 关键程度：9012
  { name: '降水对碳循环影响', value: 3456 }, // 关键程度：3456
  { name: '降水对土壤侵蚀影响', value: 2890 }, // 关键程度：7890
  { name: '降水对城市内涝影响', value: 3567 }, // 关键程度：4567
  { name: '降水对电力设施影响', value: 4901 }, // 关键程度：8901
  { name: '降水对通信网络影响', value: 5678 }, // 关键程度：5678
  { name: '降水对保险产品定价影响', value: 9012 }, // 关键程度：9012
  { name: '降水对教育活动影响', value: 1456 }, // 关键程度：3456
  { name: '降水对社会心理影响', value: 2890 } // 关键程度：7890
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