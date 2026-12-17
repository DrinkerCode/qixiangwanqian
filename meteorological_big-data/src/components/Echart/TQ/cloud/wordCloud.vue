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
  { name: '总云量', value: 2345 }, // 关键程度：2345
  { name: '低云量', value: 3789 }, // 关键程度：6789
  { name: '中云量', value: 1212 }, // 关键程度：10112
  { name: '高云量', value: 3456 }, // 关键程度：3456
  { name: '云底高度', value: 2890 }, // 关键程度：7890
  { name: '云顶高度', value: 1567 }, // 关键程度：4567
  { name: '云层厚度', value: 3901 }, // 关键程度：8901
  { name: '云层类型', value: 2678 }, // 关键程度：5678
  { name: '云层覆盖范围', value: 2012 }, // 关键程度：9012
  { name: '云层移动速度', value: 3789 }, // 关键程度：6789
  { name: '云层发展强度', value: 3456 }, // 关键程度：3456
  { name: '云层降水概率', value: 2890 }, // 关键程度：7890
  { name: '云层对地表辐射影响', value: 3567 }, // 关键程度：4567
  { name: '云层对气温影响', value: 2901 }, // 关键程度：8901
  { name: '云层对地表光照影响', value: 3678 }, // 关键程度：5678
  { name: '云层对能见度影响', value: 2012 }, // 关键程度：9012
  { name: '云层对航空飞行影响', value: 3789 }, // 关键程度：6789
  { name: '云层对大气稳定度影响', value: 3456 }, // 关键程度：3456
  { name: '云层对气候变化影响', value: 3890 }, // 关键程度：7890
  { name: '云层对天气预报准确性影响', value: 2567 }, // 关键程度：4567
  { name: '云层对卫星遥感观测影响', value: 3901 }, // 关键程度：8901
  { name: '云层对地表水文循环影响', value: 2678 }, // 关键程度：5678
  { name: '云层对生态系统生产力影响', value: 3012 }, // 关键程度：9012
  { name: '云层对太阳能利用影响', value: 2789 }, // 关键程度：6789
  { name: '云层对城市热岛效应影响', value: 3456 }, // 关键程度：3456
  { name: '云层对大气污染物扩散影响', value: 1890 }, // 关键程度：7890
  { name: '云层对农业产量影响', value: 3567 }, // 关键程度：4567
  { name: '云层对海陆风强度影响', value: 2901 }, // 关键程度：8901
  { name: '云层对大气电场强度影响', value: 3678 }, // 关键程度：5678
  { name: '云层对雷暴活动影响', value: 2012 }, // 关键程度：9012
  { name: '云层对气候变化适应策略制定影响', value: 3789 }, // 关键程度：6789
  { name: '云层对气候模型验证影响', value: 3456 }, // 关键程度：3456
  { name: '云层对大气科学研究影响', value: 1890 }, // 关键程度：7890
  { name: '云层对极端天气事件影响', value: 1234 }, // 关键程度：1234
  { name: '云层对气候敏感区影响', value: 2678 }, // 关键程度：5678
  { name: '云层对区域气候模式影响', value: 3012 }, // 关键程度：9012
  { name: '云层对气候变化检测与归因研究影响', value: 3456 }, // 关键程度：3456
  { name: '云层对全球气候变化谈判影响', value: 3890 }, // 关键程度：7890
  { name: '云层对气候政策制定影响', value: 2567 }, // 关键程度：4567
  { name: '云层对能源消耗影响', value: 2901 }, // 关键程度：8901
  { name: '云层对建筑能耗影响', value: 3678 }, // 关键程度：5678
  { name: '云层对交通出行影响', value: 2012 }, // 关键程度：9012
  { name: '云层对人类健康影响', value: 3456 } // 关键程度：3456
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