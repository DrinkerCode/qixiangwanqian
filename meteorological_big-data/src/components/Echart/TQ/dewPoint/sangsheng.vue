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
  
    // 表头数据
    const options: any = {
        title: {
        text: '露点成因权重',
        left:'85%',
        subtext:'原始数据来源:百度百科',
        top:'top',
        textStyle: {
          color: '#666666',
          fontSize: 30,
          fontFamily:'宋体'
        }
        },
    tooltip: {
        trigger: 'item',
        triggerOn: 'mousemove'
    },
    series: {
        type: 'sankey',
        focusNodeAdjacency: 'allEdges',
        itemStyle: {
            borderWidth: 1,
            borderColor: '#aaa'
        },
        lineStyle: {
            color: 'source',
            curveness: 0.5
        }

        ,
        data: [{
                "name": "水汽饱和"
            },
            {
                "name": "相对湿度"
            },
            {
                "name": "冷却过程"
            },
            {
                "name": "水汽凝结"
            },
            {
                "name": "气压"
            },
            {
                "name": "湿度梯度"
            },
            {
                "name": "蒸发与凝结平衡"
            },
            {
                "name": "大气稳定度"
            },
            {
                "name": "海陆分布"
            },
            {
                "name": "地形作用"
            },

            {
                "name": "陆面蒸散发"
            },
            {
                "name": "陆气界面"
            },
            {
                "name": "海洋边界层"
            },
            {
                "name": "海洋混合层"
            },

            {
                "name": "季风气候"
            },
            {
                "name": "海洋环流"
            },

            {
                "name": "植被覆盖"
            },
            {
                "name": "气候因子"
            },


            {
                "name": "地形抬升"
            },
            {
                "name": "地壳抬升"
            },
            {
                "name": "地壳折叠"
            },
            {
                "name": "地形云"
            },
            {
                "name": "  "
            },

            {
                "name": "饱和水汽压"
            },
            {
                "name": "湿球温度"
            },

            {
                "name": "接触冷却"
            },
            {
                "name": "辐射冷却"
            },
            {
                "name": "绝热冷却"
            },
            {
                "name": "湖陆风效应"
            },
            {
                "name": "热传导"
            },

            {
                "name": "露点温度层"
            },
            {
                "name": "饱和比湿层"
            },
            {
                "name": "云底高度"
            },

            {
                "name": "等压面"
            },
            {
                "name": "高度场"
            },

            {
                "name": "层结稳定度指数"
            },

            {
                "name": "潜热交换"
            },


            {
                "name": "地壳均衡"
            },
            {
                "name": "地壳应力"
            },
            {
                "name": "地壳断裂"
            },
            {
                "name": "植物蒸腾"
            },
            {
                "name": "海气交换"
            },
            {
                "name": "海陆风"
            },
            {
                "name": "水文循环"
            },


            {
                "name": "地质隆升"
            },
            {
                "name": "剥蚀作用"
            },
            {
                "name": "构造抬升"
            },
            {
                "name": "山谷风环流"
            },

            {
                "name": "绝对湿度"
            },
            {
                "name": "混合比"
            },
            {
                "name": "比湿"
            },
            {
                "name": "等熵面"
            },
            {
                "name": "布拉修斯稳定度判据"
            },
            {
                "name": "位势温度"
            }
        ],
        links: [{
                "source": "饱和水汽压",
                "target": "水汽饱和",
                "value": 1
            },
            {
                "source": "绝对湿度",
                "target": "水汽饱和",
                "value": 1
            },
            {
                "source": "混合比",
                "target": "水汽饱和",
                "value": 1
            },
            {
                "source": "比湿",
                "target": "水汽饱和",
                "value": 1
            },


            {
                "source": "饱和水汽压",
                "target": "相对湿度",
                "value": 1
            },
            {
                "source": "湿球温度",
                "target": "相对湿度",
                "value": 1
            },

            {
                "source": "接触冷却",
                "target": "冷却过程",
                "value": 1
            },
            {
                "source": "辐射冷却",
                "target": "冷却过程",
                "value": 1
            },
            {
                "source": "绝热冷却",
                "target": "冷却过程",
                "value": 1
            },
            {
                "source": "湖陆风效应",
                "target": "冷却过程",
                "value": 1
            },
            {
                "source": "热传导",
                "target": "冷却过程",
                "value": 1
            },


            {
                "source": "露点温度层",
                "target": "水汽凝结",
                "value": 1
            },
            {
                "source": "饱和比湿层",
                "target": "水汽凝结",
                "value": 1
            },
            {
                "source": "云底高度",
                "target": "水汽凝结",
                "value": 1
            },

            {
                "source": "等压面",
                "target": "气压",
                "value": 1
            },
            {
                "source": "高度场",
                "target": "气压",
                "value": 1
            },


            {
                "source": "层结稳定度指数",
                "target": "湿度梯度",
                "value": 1
            },

            {
                "source": "潜热交换",
                "target": "蒸发与凝结平衡",
                "value": 1
            },

            {
                "source": "位势温度",
                "target": "大气稳定度",
                "value": 1
            },
            {
                "source": "布拉修斯稳定度判据",
                "target": "大气稳定度",
                "value": 1
            },

            {
                "source": "地形抬升",
                "target": "地形作用",
                "value": 1
            },
            {
                "source": "山谷风",
                "target": "地形作用",
                "value": 1
            },
            {
                "source": "地形云",
                "target": "地形作用",
                "value": 1
            },
            {
                "source": "地壳抬升",
                "target": "地形抬升",
                "value": 1
            },
            {
                "source": "构造抬升",
                "target": "地形抬升",
                "value": 1
            },
            {
                "source": "剥蚀作用",
                "target": "地形抬升",
                "value": 1
            },


            {
                "source": "山谷风环流",
                "target": "山谷风",
                "value": 1
            },
            {
                "source": "昼夜温差",
                "target": "山谷风",
                "value": 1
            },

            {
                "source": "地壳均衡",
                "target": "地壳抬升",
                "value": 1
            },
            {
                "source": "地壳应力",
                "target": "地壳抬升",
                "value": 1
            },
            {
                "source": "地质隆升",
                "target": "地壳抬升",
                "value": 1
            },
            {
                "source": "地壳折叠",
                "target": "地壳抬升",
                "value": 1
            },


            {
                "source": "海陆风",
                "target": "海陆分布",
                "value": 1
            },
            {
                "source": "陆面蒸散发",
                "target": "海陆分布",
                "value": 1
            },
            {
                "source": "海洋边界层",
                "target": "海陆分布",
                "value": 1
            },
            {
                "source": "季风气候",
                "target": "海陆分布",
                "value": 1
            },
            {
                "source": "海洋环流",
                "target": "海陆分布",
                "value": 1
            },
            {
                "source": "构造抬升",
                "target": "季风气候",
                "value": 1
            },
            {
                "source": "辐射冷却",
                "target": "季风气候",
                "value": 1
            },
            {
                "source": "地壳均衡",
                "target": "季风气候",
                "value": 1
            },
            {
                "source": "山谷风环流",
                "target": "季风气候",
                "value": 1
            },
            {
                "source": "构造抬升",
                "target": "海洋边界层",
                "value": 1
            },
            {
                "source": "辐射冷却",
                "target": "海洋边界层",
                "value": 1
            },
            {
                "source": "海洋混合层",
                "target": "海洋边界层",
                "value": 1
            },
            {
                "source": "海陆风",
                "target": "海洋混合层",
                "value": 1
            },
            {
                "source": "海气交换",
                "target": "海洋混合层",
                "value": 1
            },
            {
                "source": "山谷风环流",
                "target": "海洋混合层",
                "value": 1
            },
            {
                "source": "饱和水汽压",
                "target": "海洋混合层",
                "value": 1
            },
            {
                "source": "辐射冷却",
                "target": "海洋混合层",
                "value": 1
            },
            {
                "source": "接触冷却",
                "target": "海洋混合层",
                "value": 1
            },
            {
                "source": "构造抬升",
                "target": "海洋混合层",
                "value": 1
            },

            {
                "source": "陆气界面",
                "target": "陆面蒸散发",
                "value": 1
            },
            {
                "source": "气候因子",
                "target": "陆面蒸散发",
                "value": 1
            },
            {
                "source": "水文循环",
                "target": "陆面蒸散发",
                "value": 1
            },
            {
                "source": "海陆风",
                "target": "陆气界面",
                "value": 1
            },
            {
                "source": "海气交换",
                "target": "陆气界面",
                "value": 1
            },
            {
                "source": "植物蒸腾",
                "target": "陆气界面",
                "value": 1
            },
            {
                "source": "水文循环",
                "target": "陆气界面",
                "value": 1
            },
            {
                "source": "植被覆盖",
                "target": "陆气界面",
                "value": 1
            },
            {
                "source": "饱和水汽压",
                "target": "陆气界面",
                "value": 1
            },
            {
                "source": "层结稳定度指数",
                "target": "陆气界面",
                "value": 1
            },
            {
                "source": "高度场",
                "target": "陆气界面",
                "value": 1
            },
            {
                "source": "潜热交换",
                "target": "陆气界面",
                "value": 1
            },


            {
                "source": "地壳均衡",
                "target": "饱和水汽压",
                "value": 1
            },
            {
                "source": "地壳均衡",
                "target": "湿球温度",
                "value": 1
            },
            {
                "source": "地壳均衡",
                "target": "等压面",
                "value": 1
            },
            {
                "source": "地壳均衡",
                "target": "高度场",
                "value": 1
            },
            {
                "source": "地壳均衡",
                "target": "层结稳定度指数",
                "value": 1
            },
            {
                "source": "饱和水汽压",
                "target": "水汽凝结",
                "value": 1
            },

            {
                "source": "地壳断裂",
                "target": "潜热交换",
                "value": 1
            },

            {
                "source": "植物蒸腾",
                "target": "云底高度",
                "value": 1
            },
            {
                "source": "露点温度层",
                "target": "饱和比湿层",
                "value": 1
            },
            {
                "source": "海气交换",
                "target": "露点温度层",
                "value": 1
            },
            {
                "source": "海陆风",
                "target": "露点温度层",
                "value": 1
            },
            {
                "source": "水文循环",
                "target": "露点温度层",
                "value": 1
            },
            {
                "source": "饱和水汽压",
                "target": "露点温度层",
                "value": 1
            },


            {
                "source": "地质隆升",
                "target": "接触冷却",
                "value": 1
            },
            {
                "source": "剥蚀作用",
                "target": "接触冷却",
                "value": 1
            },

            {
                "source": "地壳均衡",
                "target": "辐射冷却",
                "value": 1
            },
            {
                "source": "地壳应力",
                "target": "辐射冷却",
                "value": 1
            },
            {
                "source": "剥蚀作用",
                "target": "辐射冷却",
                "value": 1
            },
            {
                "source": "地质隆升",
                "target": "辐射冷却",
                "value": 1
            },

            {
                "source": "构造抬升",
                "target": "绝热冷却",
                "value": 1
            },
            {
                "source": "地质隆升",
                "target": "绝热冷却",
                "value": 1
            },
            {
                "source": "剥蚀作用",
                "target": "绝热冷却",
                "value": 1
            },

            {
                "source": "地质隆升",
                "target": "湖陆风效应",
                "value": 1
            },
            {
                "source": "地壳均衡",
                "target": "湖陆风效应",
                "value": 1
            },
            {
                "source": "构造抬升",
                "target": "湖陆风效应",
                "value": 1
            },
            {
                "source": "地壳应力",
                "target": "湖陆风效应",
                "value": 1
            },
            {
                "source": "剥蚀作用",
                "target": "湖陆风效应",
                "value": 1
            },
            {
                "source": "山谷风环流",
                "target": "热传导",
                "value": 1
            },


            {
                "source": "等熵面",
                "target": "位势温度",
                "value": 1
            },
            {
                "source": "等熵面",
                "target": "布拉修斯稳定度判据",
                "value": 1
            },

            {
                "source": "地壳应力",
                "target": "饱和水汽压",
                "value": 1
            },
            {
                "source": "地壳应力",
                "target": "高度场",
                "value": 1
            }
        ]
    }
    };
  
    // 加载图表配置
    chart.setOption(options);
  }
  
  onMounted(() => {
    initChart(); // 传递 smooth、boundaryGap 和 areaStyle 参数
  });
  </script>