<template>
  <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
</template>

<script setup lang="ts">
import { ref, onMounted, defineProps,onBeforeUnmount } from 'vue';
import * as echarts from 'echarts';
let chart: echarts.ECharts | null = null;
const chartContainer = ref<HTMLDivElement | null>(null);
  onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
});
interface Props {
  xData: string[];
  yData: number[];
  smooth?: boolean; // 可选参数：是否启用光滑曲线，默认为false
  boundaryGap?: boolean; // 可选参数：是否在条形统计图中留白，默认为false
  areaStyle?: { // 可选参数：设置条形统计图与坐标轴的填充
    backgroundColor?: string; // 背景颜色
    foregroundColor?: string; // 前景颜色
    color?: string; // 颜色数组，默认不存在
    opacity?: number; // 区域填充的全局透明度，取值范围为0到1之间
    shadowBlur?: number; // 阴影模糊度，数值越大，阴影越模糊
    shadowColor?: string; // 阴影颜色
    shadowOffsetX?: number; // 阴影在水平方向上的偏移距离
    shadowOffsetY?: number; // 阴影在垂直方向上的偏移距离
    borderColor?: string; // 区域边框颜色
    borderWidth?: number; // 区域边框宽度
  };
}

const props = defineProps<Props>();

async function initChart(x: string[], y: number[], smooth?: boolean, boundaryGap?: boolean, areaStyle?: Props['areaStyle']) {
  // 确保DOM元素已加载
  if (!chartContainer.value) return;

  // 初始化ECharts实例
  const chart = echarts.init(chartContainer.value);

  // 定义表格数据与配置

  // 表头数据
  const options: any = {
    xAxis: {
      type: 'category',
      data: x,
      boundaryGap: boundaryGap ?? false
    },
    yAxis: {
      type: 'value'
    },
    series: [
      {
        data: y,
        type: 'line',
        smooth: smooth ?? false, // 使用传入的 smooth 参数或默认为 false
        areaStyle: {
          ...areaStyle, // 将 areaStyle 参数直接合并到 series.areaStyle 中
          color: areaStyle?.color || undefined, 
        }
      }
    ]
  };

  // 加载图表配置
  chart.setOption(options);
}

onMounted(() => {
  initChart(props.xData, props.yData, props.smooth, props.boundaryGap, props.areaStyle); // 传递 smooth、boundaryGap 和 areaStyle 参数
});
</script>