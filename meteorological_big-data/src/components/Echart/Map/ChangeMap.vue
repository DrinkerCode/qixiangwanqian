<!-- 参数说明 -->
<!-- 
    1.可选参数标题title参数：默认可不存在 对象类型，内置参数，text:标题文本内容
    2.可选提示框参数tooltip：默认可不存在 对象类型 内置参数，
        2.1 trigger：触发类型，
            2.1.1 'item'：悬浮数据点触发，主要在散点图，饼图等无类目轴的图表中使用。
            2.1.2 'axis'：悬停在坐标轴或者其刻度标签上时触发，主要在柱状图，折线图等会使用类目轴的图表中使用。
            2.1.3 'none'：什么都不触发。
        2.2 axisPointer：坐标轴指示器，
            2.2.1 type：指示器类型，
            2.2.2 cross：是否显示十字准星指示器
            2.2.3 label：坐标轴指示器提示框标签，
                2.2.3.1 show：是否显示，
                2.2.3.2 formatter：格式化提示框标签文本。
                2.2.3.3 color：标签文本的颜色。
                2.2.3.4 backgroundColor：标签的背景颜色。
    3.可选图例参数legend：默认可不存在 对象类型，内置参数，
        3.1 show：是否显示图例组件，
        3.2 type：图例类型，
            3.2.1 'plain'：普通图例。
            3.2.2 'scroll'：可滚动翻页的图例。
        3.3 orient：图例列表的布局朝向，
            3.3.1 'horizontal'：水平布局，默认。
        3.4 data：图例数据，
    4.可选图例样式参数grid：默认可不存在 对象类型，内置参数，
        4.1 show：是否显示直角坐标系网格，
        4.2 left：组件离容器左侧的距离，
        4.3 right：组件离容器右侧的距离，
        4.4 bottom：组件离容器下侧的距离，
        4.5 top：组件离容器上侧的距离，
        4.6 containLabel：是否包含坐标轴的刻度标签，
    5.可选工具参数 toolbox：默认可不存在 对象类型，内置参数，
        5.1 show：是否显示工具栏组件，
        5.2 feature：工具栏功能，
            5.2.1 dataView：数据视图工具
                5.2.1.1 show：是否显示数据视图工具，
                5.2.1.2 readOnly：是否只读，
                5.2.1.2 optionToContent：将数据视图转换成其他内容，
                5.2.1.3 contentToOption：将内容转换成数据视图。
                5.2.1.4 iconStyle：数据视图工具图标的样式。
                5.2.1.5 emphasis：数据视图工具图标高亮时的样式。
                5.2.1.6 textStyle：数据视图工具文本的样式。
                5.2.1.7 title：数据视图工具文本。
                5.2.1.8 iconStyle：数据视图工具图标的样式。
            5.2.2 magicType：动态类型切换工具，
            5.2.3 restore：还原工具，
            5.2.4 saveAsImage：保存为图片工具，
            5.2.5 dataZoom：数据区域缩放工具，
                5.2.5.1 type：缩放类型，
                5.2.5.2 yAxisIndex：缩放的轴的 index，如果值为 'all'，则同时缩放所有轴。
                5.2.5.3 iconStyle：缩放按钮的样式。
                5.2.5.4 emphasis：缩放按钮高亮时的样式。
                5.2.5.5 textStyle：缩放按钮文本的样式。
    6.横坐标文字样例参数 xAxis：默认可不存在 对象类型，内置参数，
        6.1 type：坐标轴类型，
            6.1.1 'category'：类目轴，适用于离散数据，例如月份、日期、 lato、cq等。
            6.1.2 'value'：数值轴，适用于连续数据，例如 QQ、销量等。
            6.1.3 'time'：时间轴，适用于连续数据，例如时间戳、日期等。
        6.2 data：类目数据，
        6.3 boundaryGap：类目间柱子间距，
        6.4 show:是否显示坐标轴刻度标签，
        6.5 axisLabel：坐标轴刻度标签的相关设置。
    7.纵坐标数据样例参数：yAxis：默认可不存在 对象类型，内置参数，
        7.1 type：坐标轴类型，
            7.1.1 'category'：类目轴，适用于离散数据，例如月份、日期、 lato、cq等。
            7.1.2 'value'：数值轴，适用于连续数据，例如 QQ、销量等。
            7.1.3 'time'：时间轴，适用于连续数据，例如时间戳、日期等。
    8.数据系列样例参数：series：默认可不存在 对象类型，内置参数，
        8.1 name：系列名称，
        8.2 type：系列类型，
            8.2.1 'line'：折线图。
            8.2.2 'bar'：柱状图。
        8.3 stack：堆叠名称，
        8.4 data：系列数据，
        8.5 symbolSize：标记的大小，
        8.6 itemStyle：图形样式，
        8.7 emphasis:高亮样式
            8.7.1 focus : 高亮图形是否仅展示当前项
            8.7.2 color : 高亮颜色
        8.8 color : 图形颜色
        8.9 label : 图形标签
            8.9.1 show : 标签是否显示
            8.9.2 formatter : 标签文本内容
            8.9.2 color : 标签文本颜色
            8.9.2 backgroundColor : 标签背景颜色
        8.10 smooth : 是否平滑曲线显示
        8.11 map : 地图
        8.12 universalTransition : 统一过渡
    9. visualMap : 可视化映射
        9.1 type : 可视化映射类型
        9.2 min : 可视化映射最小值
        9.3 max : 可视化映射最大值
        9.4 inRange : 可视化映射范围
        9.5 outOfRange : 超出范围
        9.6 show : 是否显示
        9.7 dimension : 维度
        9.8 controller : 控制器
        9.9 seriesIndex : 系列索引
        9.10 pieces : 分段
            9.10.1 gt : 大于
            9.10.2 lt : 小于
            9.10.3 color : 颜色
    10. dataset : 数据集
        10.1 id : 数据集ID
        10.2 source : 数据集源
        10.3 dimensions : 数据集维度
        10.4 transform : 数据集转换
            10.4.1 type : 转换类型
            10.4.2 config : 转换配置
                10.4.3 and : 逻辑与
                    10.4.3.1 dimension : 维度
                    10.4.3.2 value : 值
                    10.4.3.3 gte : 大于等于
                    10.4.3.4 lte : 小于等于
                    10.4.3.5 gt : 大于
                    10.4.3.5 lt : 小于
                    10.4.3.6 = : 等于
                10.4.3 or : 逻辑或
                10.4.3 value : 值

 -->
 <template>
    <div ref="chartContainer" style="width: 100%; height: 100%;"></div>
</template>
<script setup lang="ts">
import { ref, onMounted, defineProps, onBeforeUnmount} from 'vue';
import * as echarts from 'echarts';
import axios from 'axios';
let chart: echarts.ECharts | null = null;
let timerId: number | null = null; // 新增变量，用于保存定时器ID
onBeforeUnmount(() => {
if (chart) {
  chart.dispose(); // 调用dispose方法卸载ECharts实例
  chart = null; // 清空引用，避免内存泄漏
  }
  
  if (timerId !== null) {
    clearTimeout(timerId); // 清除定时器
    timerId = null;
  }
});
const chartContainer = ref<HTMLDivElement | null>(null);
interface Props {
    chinaPopulationData?:Array<{name:string;value:number;}>;
    typeurl?:string;
    // 图表链接位置
    MapUrl?:string;
    // 标题参数设置
    title?:{
        text?:string;
    };
    // 提示框参数设置
    tooltip?:{
        trigger?:string;
        showDelay?:number;
        transitionDuration?:number;
        axisPointer?:{
            type?:string;
            cross?:boolean;
            label?:{
                show?:boolean;
                backgroundColor?:string;
                formatter?:string;
                color?:string;
            }
        };
        
    };
    // 数据集
    dataset?:{
        id?:string;
        source?:Array<Array<number>>;
        dimensions?:Array<string>;
        transform?:Array<{
            type?:string;
            config?:{
                and?:Array<{
                    dimension?:string;
                    value?:number;
                    gte?:number;
                    lte?:number;
                    gt?:number;
                    lt?:number;
                    eq?:number;}>;
                }
        }>
    };
    // 可视化映射
    visualMap?:{
        left?:string;
        top?:string;
        right?:string;
        bottom?:string;
        color?:string[];
        type?:string;
        text?: string[],
        min?:number;
        max?:number;
        calculable?: boolean
        inRange?:{
            color?:Array<string>;
        };
        outOfRange?:{
            color?:Array<string>;
        };
        show?:boolean;
        dimension?:number;
        controller?:{
            show?:boolean;
            icon?:string;
            iconStyle?:{
                color?:string;
                borderColor?:string;
                borderWidth?:number;
            };
        };
        seriesIndex?:number;
        pieces?:Array<{
            gt?:number;
            lt?:number;
            color?:string;
        }>;
    };
    // 图例参数设置
    legend?:{
        show?:boolean;
        type?:string;
        orient?:string;
        data?:Array<string>;
    };
    // 图例样式参数设置
    grid?:{
        show?:boolean;
        left?:string;
        right?:string;
        bottom?:string;
        top?:string;
        containLabel?:boolean;
    };
    // 工具参数设置
    toolbox?:{
        show?:boolean;
        orient?:string;
        left?:string;
        right?:string;
        bottom?:string;
        top?:string;
        feature?:{
            dataView?:{
                show?:boolean;
                readOnly?:boolean;
                optionToContent?:Function;
                contentToOption?:Function;
                iconStyle?:{
                    color?:string;
                    borderColor?:string;
                    borderWidth?:number;
                };
            };
            magicType?:{
                show?:boolean;
                type?:Array<string>;
            };
            restore?:{
                show?:boolean;
            };
            saveAsImage?:{
                show?:boolean;
            };
            dataZoom?:{
                show?:boolean;
                yAxisIndex?:string;
                xAxisIndex?:string;
                iconStyle?:{
                    color?:string;
                    borderColor?:string;
                    borderWidth?:number;
                };
            };
            
       };
            }
        // 横坐标文字样例参数设置
        xAxis?:{
        type?:string;
        data?:Array<string>;
        boundaryGap?:boolean;
        show?:boolean;
        axisLabel?:{
            interval?:number;
        }; 
    };
    // 纵坐标数据样例参数设置
    yAxis?:{
        type?:string;
        data?:Array<string>;
        show?:boolean;
        axisLabel?:{
            interval?:number;
            formatter?:string;
        };
    };
    geo?:{
        show?:boolean;
        map?:string;
        roam?:boolean;
        zoom?:number;
        center?:Array<number>;
        label?:{
            show?:boolean;
            position?:string;
            formatter?:string;
        };
        itemStyle?:{
            color?:string;
            borderColor?:string;
            borderWidth?:number;
        };
    };
    colorAnother:Array<string>;
    ShowUrl?:string;
    // 数据样例参数设置
    series?:Array<{
 
        name?:string;
        type?:string;
        universalTransition?:boolean;
        animationDurationUpdate:number;
        data?:Array<{}>|Array<{
            name:string;
            value:number;
        }>;
        stack?:string;
        barWidth?:number;
        barGap?:string;
        smooth?:boolean;
        map?:string;
        position?:string;
        formatter?:string;
        show?:boolean;
        roam?:boolean;
        lable?:{
            show?:boolean;
            position?:string;
            formatter?:string;
        };
        markLine?:{
            show?:boolean;
            symbol?:string;
            symbolSize?:number;
            label?:{
                show?:boolean;
                position?:string;
                formatter?:string;
            };
            data:Array<{
                name?:string;
                type?:string;
                label?:{
                    show?:boolean;
                    position?:string;
                    formatter?:string;
                };
                lineStyle?:{
                    color?:string;
                    width?:number;
                };
                symbol?:string;
                symbolSize?:number;
            }>
        };
        
        markPoint?:{
            show?:boolean;
            symbol?:string;
            symbolSize?:number;
            label?:{
                show?:boolean;
                position?:string;
                formatter?:string;
            };
            data:Array<{
                name?:string;
                type?:string;
                label?:{
                    show?:boolean;
                    position?:string;
                    formatter?:string;
               }
               ;}>
        }
        areaStyle?:{
            color?:string|echarts.LinearGradientObject;
        };

        itemStyle?:{
            color?:string|echarts.LinearGradientObject;
        };
        emphasis?:{
            itemStyle?:{
                color?:string|echarts.LinearGradientObject;
            }
            focus?:string;
            label?:{
                show?:boolean;
            }
        };
        color?:string|echarts.LinearGradientObject;
    }>;
}

const props = defineProps<Props>();
async function initChart(
title?:Props['title'],tooltip?:Props['tooltip'],legend?:Props['legend'],
grid?:Props['grid'],toolbox?:Props['toolbox'],xAxis?:Props['xAxis'],
yAxis?:Props['yAxis'],series?:Props['series'],dataset?:Props['dataset'],
visualMap?:Props['visualMap'],
MapUrl?:string,chinaPopulationData?:Array<any>,
ShowUrl?:string,typeurl?:string,colorAnother?:Array<string>
) {
  // 确保DOM元素已加载
  if (!chartContainer.value) return;

    // 初始化ECharts实例
    const chart = echarts.init(chartContainer.value);
    chart.showLoading();
    // 定义表格数据与配置
    if(MapUrl){
        await axios.get(MapUrl).then(res => {
        chart.hideLoading();
        const ChinaMap=res.data;
        echarts.registerMap('ChinaMap', ChinaMap);
        });
    }

  // 定义表格数据与配置
const chinaPopulationData1 = props.chinaPopulationData;
  // 表头数据
const options:any={
  title: {
    title,
    text: '2023年省份年度气象数据',
    subtext: '数据来源：NCDC',
    textStyle: {
          fontSize: 20,
          fontWeight: 'bold'
        }
  },
  tooltip: tooltip,
  legend:legend,
  grid: grid,
  toolbox: toolbox,
  xAxis: xAxis,
  yAxis: yAxis,
  series: (series ?? []).map(seriesObj => ({
      ...seriesObj, // 保留原有对象的所有属性
      data: chinaPopulationData1, // 替换data属性
    })),
  visualMap: visualMap,
  dataset: dataset,
}
  // 加载图表配置
  const barOption = {
    title:{
        text: '2023年省份年度气象数据',
        subtext: '数据来源：NCDC',
        textStyle: {
          fontSize: 20,
          fontWeight: 'bold'
        }
    },
    color:colorAnother,
    xAxis: {
        type: 'category',
        show: ShowUrl,
        axisLabel: {
        fontSize: 10,
        rotate: 30
      },
      data:chinaPopulationData1?.map(function(item){return item.name+'省'})
    },
    yAxis: {
    show: ShowUrl,
    type: 'value'
    },
    animationDurationUpdate: 1000,
    series: (series ?? []).map(seriesObj => ({
    name: seriesObj.name,
      ...seriesObj, // 保留原有对象的所有属性
      type: typeurl,
      symbolSize:20,
      lineStyle: { // 配置线条样式
      width: 5, // 调整线条宽度，例如设置为 3 像素
      // 可以在此处添加其他线条样式，如颜色、类型、虚线样式等
    },
      data: chinaPopulationData1, // 替换data属性
    })),
  };
    let currentOption = options;
    // 加载图表配置
    chart.setOption(options);
    timerId = setInterval(function () {
    currentOption = currentOption === options ? barOption : options;
    chart.setOption(currentOption, true);
  }, 2000);
}

onMounted(() => {
  initChart(props.title,props.tooltip,props.legend,props.grid,props.toolbox,props.xAxis,props.yAxis,props.series,props.dataset,props.visualMap,props.MapUrl,props.chinaPopulationData,props.ShowUrl,props.typeurl,props.colorAnother);
});
</script>