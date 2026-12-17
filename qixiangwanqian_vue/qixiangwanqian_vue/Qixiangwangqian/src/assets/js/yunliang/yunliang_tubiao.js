// #page1-box1 组合图
(function(){
    var myChart = echarts.init(document.querySelector('#page1-box1'));
    setTimeout(function () {
        option = {
          legend: {},
          tooltip: {
            trigger: 'axis',
            showContent: false
          },
          dataset: {
            source: [
              ['product', '2017', '2018', '2019', '2020', '2021', '2022'],
              ['全天无云', 56.5, 82.1, 88.7, 70.1, 53.4, 85.1],
              ['天空完全为云所遮蔽', 51.1, 51.4, 55.1, 53.3, 73.8, 68.7],
              ['从云隙中可见青天', 40.1, 62.2, 69.5, 36.4, 45.2, 32.5],
              ['云占全天十分之一', 25.2, 37.1, 41.2, 18, 33.9, 49.1]
            ]
          },
          xAxis: { type: 'category' },
          yAxis: { gridIndex: 0 },
          grid: { top: '50%' },
          series: [
            {
              type: 'line',
              smooth: true,
              seriesLayoutBy: 'row',
              emphasis: { focus: 'series' }
            },
            {
              type: 'line',
              smooth: true,
              seriesLayoutBy: 'row',
              emphasis: { focus: 'series' }
            },
            {
              type: 'line',
              smooth: true,
              seriesLayoutBy: 'row',
              emphasis: { focus: 'series' }
            },
            {
              type: 'line',
              smooth: true,
              seriesLayoutBy: 'row',
              emphasis: { focus: 'series' }
            },
            {
              type: 'pie',
              id: 'pie',
              radius: '30%',
              center: ['50%', '25%'],
              emphasis: {
                focus: 'self'
              },
              label: {
                formatter: '{b}: {@2012} ({d}%)'
              },
              encode: {
                itemName: 'product',
                value: '2012',
                tooltip: '2012'
              }
            }
          ]
        };
        myChart.on('updateAxisPointer', function (event) {
          const xAxisInfo = event.axesInfo[0];
          if (xAxisInfo) {
            const dimension = xAxisInfo.value + 1;
            myChart.setOption({
              series: {
                id: 'pie',
                label: {
                  formatter: '{b}: {@[' + dimension + ']} ({d}%)'
                },
                encode: {
                  value: dimension,
                  tooltip: dimension
                }
              }
            });
          }
        });
        myChart.setOption(option);
      });
    // myChart.setOption(option);
    })();

// #page1-box3 柱
(function(){
    var myChart = echarts.init(document.querySelector('#page1-box3'));
    option = {
        title: {
	        text: '2011-2022年全天无云天数',
	        textStyle: {
	            align: 'center',
	            color: '#fff',
	            fontSize: 20,
	        },
	        // top: '3%',
	        // left: '40%',
            x:'center',
	    },
        backgroundColor: new echarts.graphic.RadialGradient(0, 0, 0.8, [{
            offset: 0,
            color: '#bdaea5'
        }, {
            offset: 1,
            color: '#bdaea5'
        }]),
        tooltip: {
            trigger: 'axis',
            textStyle: {
                color: '#fff',
            },
        },
        grid: {
            left: '50',
            right: '50',
            top: '40',
            bottom: '12%',
        },
        xAxis: [{
            type: 'category',
            splitArea: {
                show: false,
            },
            splitLine: {
                show: false
            },
            boundaryGap: false,
            
            axisLine: {
                show: false
            },
            axisLabel: {
                textStyle: {
                    color: '#fff'
                }
            },
            axisTick: {
                show: false
            },
            data: ["11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22"]
        }],
        yAxis: [{
            show: false,
        }],
        series: [{
                name: '全天无云天数',
                type: 'line',
                symbol: 'circle',
                symbolSize: 25,
                lineStyle: {
                    normal: {
                        width: 3,
                        shadowColor: 'rgba(0, 166, 0, 1)',
                        shadowBlur: 2,
                        shadowOffsetY: 5,
                        shadowOffsetX: 5,
                        type: 'dashed',
                        color: new echarts.graphic.LinearGradient(
                            0, 0.25, 0.75, 1,
                            [{
                                    offset: 0,
                                    color: '#0f0'
                                },
                                {
                                    offset: 0.25,
                                    color: '#0f0'
                                },
                                {
                                    offset: 0.75,
                                    color: '#0f0'
                                },
                                {
                                    offset: 1,
                                    color: '#0f0'
                                },
                            ]
                        )
                    }
                },
                label: {
                    show: true,
                    position: 'top',
                    textStyle: {
                        color: '#2D258B',
                    }
                },
                itemStyle: {
                    color: function(params) {
                        let colorList = [
                            new echarts.graphic.LinearGradient(
                                0, 0, 1, 1, [{
                                    offset: 0,
                                    color: '#C9C7ED'
                                }, {
                                    offset: 1,
                                    color: '#fff'
                                }]),
    
                        ];
                        return colorList[params.dataIndex];
                    },
                    borderColor: "#5e5856",
                    borderWidth: 4,
                    shadowColor: 'rgba(0, 0, 0, .5)',
                    shadowBlur: 0,
                    shadowOffsetY: 2,
                    shadowOffsetX: 2,
                },
                areaStyle: {
                    normal: {
                        color: new echarts.graphic.LinearGradient(
                            0, 0.25, 0.75, 1,
                            [{
                                    offset: 0,
                                    color: 'rgba(0,254,157,0.1)'
                                },
                                {
                                    offset: 0.25,
                                    color: 'rgba(2,191,241,0.1)'
                                },
                                {
                                    offset: 0.75,
                                    color: 'rgba(51,156,255,0.1)'
                                },
                                {
                                    offset: 1,
                                    color: 'rgba(145,127,255,0.1)'
                                },
                            ]
                        )
                    }
                },
                data: [53, 75, 64, 33, 89, 120, 102, 43, 123, 66, 76, 56],
    
            },
            {
                z: 1,
                type: 'bar',
                name: 'TIT',
                tooltip: {
                    show: false
                },
                animation: false,
                barWidth: '80%',
                hoverAnimation: false,
                // data: [3220, 3682, 2791, 3000, 4090, 3230, 2910, 4682, 2791, 3000, 4090, 2220],
                data: [106, 150, 128, 66, 178, 240, 204, 86, 246, 132, 152, 112],

    
                itemStyle: {
                    normal: {
                        barBorderRadius: 50,
                        color: '#fff',
                        opacity: .7,
                        label: {
                            show: false
                        },
                        shadowColor: 'rgba(0, 0, 0, .2)',
                        shadowBlur: 0,
                        shadowOffsetY: 2,
                        shadowOffsetX: 2,
                    }
                },
            },
        ]
    };
    myChart.setOption(option);
    })();

// #page1-box4 柱折
(function(){
	var myChart=echarts.init(document.querySelector("#page1-box4"));
	option = {
	    title: {
	        text: '云量与太阳辐射对比图',
	        textStyle: {
	            align: 'center',
	            color: '#fff',
	            fontSize: 20,
	        },
	        x:'center'
	    },
	    backgroundColor: '#bdaea5',
	    grid: {
	        top: "25%",
	        bottom: "10%" //也可设置left和right设置距离来控制图表的大小
	    },
	    tooltip: {
	        trigger: "axis",
	        axisPointer: {
	            type: "shadow",
	            label: {
	                show: true
	            }
	        }
	    },
	    legend: {
	        data: ["太阳辐射", "云量"],
	        top: "15%",
	        textStyle: {
	            color: "#ffffff"
	        }
	    },
	    xAxis: {
	        data: [
	            "西藏",
	            "青海",
	            "新疆",
	            "黄河流域",
	            "长江上游",
	            "长江中游",
	            "长江下游",
	            "华南",
	
	        ],
	        axisLine: {
	            show: true, //隐藏X轴轴线
	            lineStyle: {
	                color: '#000'
	            }
	        },
	        axisTick: {
	            show: true //隐藏X轴刻度
	        },
	        axisLabel: {
	            show: true,
	            textStyle: {
	                color: "#ebf8ac" //X轴文字颜色
	            }
	        },
	
	    },
	    yAxis: [{
	            type: "value",
	            name: "W/m2",
	            nameTextStyle: {
	                color: "#ebf8ac"
	            },
	            splitLine: {
	                show: false
	            },
	            axisTick: {
	                show: true
	            },
	            axisLine: {
	                show: true,
	                lineStyle: {
	                    color: '#FFFFFF'
	                }
	            },
	            axisLabel: {
	                show: true,
	                textStyle: {
	                    color: "#ebf8ac"
	                }
	            },
	
	        },
	        {
	            type: "value",
	            name: "%",
	            nameTextStyle: {
	                color: "#ebf8ac"
	            },
	            position: "right",
	            splitLine: {
	                show: false
	            },
	            axisTick: {
	                show: false
	            },
	            axisLine: {
	                show: false
	            },
	            axisLabel: {
	                show: true,
	                formatter: "{value} %", //右侧Y轴文字显示
	                textStyle: {
	                    color: "#ebf8ac"
	                }
	            }
	        },
	        {
	            type: "value",
	            gridIndex: 0,
	            min: 50,
	            max: 100,
	            splitNumber: 8,
	            splitLine: {
	                show: false
	            },
	            axisLine: {
	                show: false
	            },
	            axisTick: {
	                show: false
	            },
	            axisLabel: {
	                show: false
	            },
	            splitArea: {
	                show: true,
	                areaStyle: {
	                    color: ["rgba(250,250,250,0.0)", "rgba(250,250,250,0.05)"]
	                }
	            }
	        }
	    ],
	    series: [{
	            name: "太阳辐射",
	            type: "line",
	            yAxisIndex: 1, //使用的 y 轴的 index，在单个图表实例中存在多个 y轴的时候有用
	            smooth: true, //平滑曲线显示
	            showAllSymbol: true, //显示所有图形。
	            symbol: "circle", //标记的图形为实心圆
	            symbolSize: 10, //标记的大小
	            itemStyle: {
	                //折线拐点标志的样式
	                color: "#fff"
	            },
	            lineStyle: {
	                color: "#000"
	            },
	            areaStyle: {
	                color: "rgba(5,140,255, 0.2)"
	            },
	            data: [252.1,212.3, 159.2,143.6, 133.6, 129.5, 120.7,105.5]
	        },
	        {
	            name: "云量",
	            type: "bar",
	            barWidth: 15,
	            itemStyle: {
	                normal: {
	                    color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [{
	                            offset: 0,
	                            color: "#b19e97"
	                        },
	                        {
	                            offset: 1,
	                            color: "#5e5856"
	                        }
	                    ])
	                }
	            },
	            data: [20, 30, 40, 43, 46, 50, 52, 55]
	        }
	    ]
	};
	myChart.setOption(option);	
})();

// #page1-box5 组合2
(function(){
    var myChart = echarts.init(document.querySelector('#page1-box5'));
    option = {
        backgroundColor: "#bdaea5",
        color: ['#ffd285', '#ff733f', '#ec4863'],
    
        title: [{
            text: '云量与温室效应',
            left: '1%',
            top: '6%',
            textStyle: {
                color: '#000'
            }
        }, ],
        tooltip: {
            trigger: 'axis'
        },
        legend: {
            x: 300,
            top: '7%',
            textStyle: {
                color: '#ffd285',
            },
            data: ['在大理', '标准版']
        },
        grid: {
            left: '1%',
            right: '35%',
            top: '16%',
            bottom: '6%',
            containLabel: true
        },
        toolbox: {
            "show": false,
            feature: {
                saveAsImage: {}
            }
        },
        xAxis: {
            type: 'category',
            "axisLine": {
                lineStyle: {
                    color: '#FF4500'
                }
            },
            "axisTick": {
                "show": false
            },
            axisLabel: {
                textStyle: {
                    color: '#fff'
                }
            },
            boundaryGap: false,
            data: ['2014', '2015', '2016', '2017', '2018', '2019', '2020']
        },
        yAxis: {
            "axisLine": {
                lineStyle: {
                    color: '#fff'
                }
            },
            splitLine: {
                show: true,
                lineStyle: {
                    color: '#fff'
                }
            },
            "axisTick": {
                "show": false
            },
            axisLabel: {
                textStyle: {
                    color: '#fff'
                }
            },
            type: 'value'
        },
        series: [{
            name: '云量',
            smooth: true,
            type: 'line',
            symbolSize: 8,
              symbol: 'circle',
            data: [70, 50, 39, 50, 90, 60, 40]
        }, {
            name: '平均气温',
            smooth: true,
            type: 'line',
            symbolSize: 8,
              symbol: 'circle',
            data: [20, 22, 27, 21, 29, 27, 30]
        }, 
        {
            type: 'pie',
            center: ['83%', '33%'],
            radius: ['25%', '30%'],
            label: {
                normal: {
                    position: 'center'
                }
            },
            data: [{
                value: 335,
                name: '用户来源分析',
                itemStyle: {
                    normal: {
                        color: '#ffd285'
                    }
                },
                label: {
                    normal: {
                        formatter: '{d} %',
                        textStyle: {
                            color: '#ffd285',
                            fontSize: 20
    
                        }
                    }
                }
            }, {
                value: 180,
                name: '占位',
                tooltip: {
                    show: false
                },
                itemStyle: {
                    normal: {
                        color: '#87CEFA'
                    }
                },
                label: {
                    normal: {
                        textStyle: {
                            color: '#ffd285',
                        },
                        formatter: '\n\n\n云量'
                    }
                }
            }]
        },
    
    
        {
            type: 'pie',
            center: ['83%', '72%'],
            radius: ['25%', '30%'],
            label: {
                normal: {
                    position: 'center'
                }
            },
            data: [{
                value: 435,
                name: '用户来源分析',
                itemStyle: {
                    normal: {
                        color: '#ff733f'
                    }
                },
                label: {
                    normal: {
                        formatter: '{d} %',
                        textStyle: {
                            color: '#ff733f',
                            fontSize: 20
    
                        }
                    }
                }
            }, {
                value: 100,
                name: '占位',
                tooltip: {
                    show: false
                },
                itemStyle: {
                    normal: {
                        color: '#87CEFA'
    
    
                    }
                },
                label: {
                    normal: {
                        textStyle: {
                            color: '#FF4500',
                        },
                        formatter: '\n\n\n气温'
                    }
                }
            }]
        }]
    }
    myChart.setOption(option);
    
    })();

// #page1-box7 环形
(function(){
    var myChart = echarts.init(document.querySelector('#page1-box7'));
    
    var dataStyle = { 
        normal: {
            label: {show:false},
            labelLine: {show:false},
            shadowBlur: 40,
            shadowColor: 'rgba(40, 40, 40, 0.5)',
        }
    };
    var placeHolderStyle = {
        normal : {
            color: 'rgba(0,0,0,0)',
            label: {show:false},
            labelLine: {show:false}
        },
        emphasis : {
            color: 'rgba(0,0,0,0)'
        }
    };
    option = {
       backgroundColor: '#bdaea5',
         color: ['#85b6b2', '#6d4f8d','#cd5e7e', '#e38980','#f7db88'],
        tooltip : {
            show: true,
            formatter: "{a} <br/>{b} : {c} ({d}%)"
        },
        legend: {
            itemGap:12,
          
            top: '87%',
            data:['臭氧浓度1','臭氧浓度2','臭氧浓度3','臭氧浓度4','臭氧浓度5',]
        },
        toolbox: {
            show : true,
            feature : {
                mark : {show: true},
                dataView : {show: true, readOnly: false},
                restore : {show: true},
                saveAsImage : {show: true}
            }
        },
        series : [
            {
                name:'2017',
                type:'pie',
                clockWise:false,
                radius : [70,80],
                itemStyle : dataStyle,
                hoverAnimation: false,
           
                data:[
                    {
                        value:300,
                        name:'臭氧浓度1'
                    },
                    {
                        value:50,
                        name:'invisible',
                        itemStyle : placeHolderStyle
                    }
             
                ]
            }, 
             {
                name:'2018',
                type:'pie',
                clockWise:false,
                radius : [60, 70],
                itemStyle : dataStyle,
                hoverAnimation: false,
               
                data:[
                    {
                        value:150, 
                        name:'臭氧浓度2'
                    },
                    {
                        value:60,
                        name:'invisible',
                        itemStyle : placeHolderStyle
                    }
                ]
            },
            {
                name:'2019',
                type:'pie',
                clockWise:false,
                hoverAnimation: false,
                radius : [50, 60],
                itemStyle : dataStyle,
               
                data:[
                    {
                        value:80, 
                        name:'臭氧浓度3'
                    },
                    {
                        value:50,
                        name:'invisible',
                        itemStyle : placeHolderStyle
                    }
                ]
            },
            {
                name:'2020',
                type:'pie',
                clockWise:false,
                hoverAnimation: false,
                radius : [40, 50],
                itemStyle : dataStyle,
               
                data:[
                    {
                        value:45, 
                        name:'臭氧浓度4'
                    },
                    {
                        value:30,
                        name:'invisible',
                        itemStyle : placeHolderStyle
                    }
                ]
            },
             {
                name:'2021',
                type:'pie',
                clockWise: false,
                hoverAnimation: false,
                radius : [30, 40],
                itemStyle : dataStyle,
                
                data:[
                    {
                        value:30, 
                        name:'臭氧浓度5'
                    },
                    {
                        value:30,
                        name:'invisible',
                        itemStyle : placeHolderStyle
                    }
                ]
            },
    
        ]
    };
    myChart.setOption(option);
    })();

// #page2-box4 多环形
(function(){
    var myChart = echarts.init(document.querySelector('#page2-box4'));
    var mainData = [];
mainData.push({
    name: '积云%',
    value: 40,
    prevalue: 30,
    hismax: 100
});
mainData.push({
    name: '层云%',
    value: 25,
    prevalue: 20,
    hismax: 100
});
mainData.push({
    name: '卷云%',
    value: 5,
    prevalue: 15,
    hismax: 100
});
mainData.push({
    name: '雨层云5',
    value: 30,
    prevalue: 35,
    hismax: 100
});


function createSeries(mainData) {
    var result = [];
    var insideLabel = {
        normal: {
            position: 'center',
            formatter: function(params) {
                if (params.name == "other")
                    return "";
                return params.value + '\n' + params.name;
            },
            textStyle: {
                fontStyle: 'normal',
                fontWeight: 'normal',
                fontSize: 15
            }
        }
    };
    var outsideLabel = {
        normal: {
            show: false
        }
    };
    var itemOthers = {
        normal: {
            color: '#ccc'
        }
    };
    for (var i = 0; i < mainData.length; i++) {
    		var increase = mainData[i].value > mainData[i].prevalue;
        result.push({
            type: 'pie',
            center: [i * 25 + 13 + '%', '60%'],
            radius: ['47%', '53%'],
            label: insideLabel,
            data: [{
                name: 'other',
                value: mainData[i].hismax - mainData[i].value,
                itemStyle: itemOthers
            }, {
                name: mainData[i].name,
                value: mainData[i].value,
                prevalue: mainData[i].prevalue
            }],
            markPoint: {
            data: [{
                        symbol: 'triangle',
                        symbolSize: 15,
                        symbolRotate: increase ? 0 : 180,
                        itemStyle: {
                            normal: {
                                color: increase ? 'red' : 'green'
                            }
                        },
                        name: mainData[i].name,
                        value: ((mainData[i].value - mainData[i].prevalue) * 100 / mainData[i].prevalue).toFixed(2) + '%',
                        x: myChart.getWidth() * (i + 0.45) / 3.9 - 15,
                        y: myChart.getHeight() * 0.65 + 15,
                        label: {
                            normal: {
                                show: true,
                                position: 'right',
                                formatter: function(params) {
                                    return params.value;
                                },
                                textStyle: {
                                    color: increase ? 'red' : 'green'
                                }
                            }
                        },
                    }
            ]
        }
        });
    }
    return result;
}
option = {
    title: {
        text: '云的类型',
        // subtext: '这是你最关心的数据了吧？',
        x: 'center'
    },
    toolbox: {
        show: true,
        feature: {
            dataView: {
                show: true,
                readOnly: true
            },
            restore: {
                show: true
            },
            saveAsImage: {
                show: true
            }
        }
    },
    series: createSeries(mainData)
}
    myChart.setOption(option);
    
    })();

// #page2-box7 地图
(function(){
    var myChart = echarts.init(document.querySelector('#page2-box7'));
    var all = {
        "options": [{
            "series": [{
                "center": [100, 38],
                "data": [{
                    "name": "青海",
                    "value": 88.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#730000"
                        },
                        "normal": {
                            "areaColor": "#730000"
                        }
                    }
                }, {
                    "name": "西藏",
                    "value": 244.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#260707"
                        },
                        "normal": {
                            "areaColor": "#260707"
                        }
                    }
                }, {
                    "name": "新疆",
                    "value": 92.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#5b0000"
                        },
                        "normal": {
                            "areaColor": "#5b0000"
                        }
                    }
                }, {
                    "name": "重庆",
                    "value": 63.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#b20101"
                        },
                        "normal": {
                            "areaColor": "#b20101"
                        }
                    }
                }, {
                    "name": "宁夏",
                    "value": 44.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff1111"
                        },
                        "normal": {
                            "areaColor": "#ff1111"
                        }
                    }
                }, {
                    "name": "云南",
                    "value": 64,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#b20101"
                        },
                        "normal": {
                            "areaColor": "#b20101"
                        }
                    }
                }, {
                    "name": "甘肃",
                    "value": 64.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#b20101"
                        },
                        "normal": {
                            "areaColor": "#b20101"
                        }
                    }
                }, {
                    "name": "贵州",
                    "value": 79.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#9e0101"
                        },
                        "normal": {
                            "areaColor": "#9e0101"
                        }
                    }
                }, {
                    "name": "辽宁",
                    "value": 19.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "广西",
                    "value": 29.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "四川",
                    "value": 57.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#db0000"
                        },
                        "normal": {
                            "areaColor": "#db0000"
                        }
                    }
                }, {
                    "name": "吉林",
                    "value": 30.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "黑龙江",
                    "value": 27,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "上海",
                    "value": 9.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "江西",
                    "value": 31.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "广东",
                    "value": 17.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "内蒙古",
                    "value": 38.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "陕西",
                    "value": 32.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "天津",
                    "value": 6.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "湖南",
                    "value": 34.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "福建",
                    "value": 24.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "浙江",
                    "value": 10.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "北京",
                    "value": 7.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "海南",
                    "value": 41.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff1111"
                        },
                        "normal": {
                            "areaColor": "#ff1111"
                        }
                    }
                }, {
                    "name": "河南",
                    "value": 41.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff1111"
                        },
                        "normal": {
                            "areaColor": "#ff1111"
                        }
                    }
                }, {
                    "name": "湖北",
                    "value": 27.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "安徽",
                    "value": 26.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "江苏",
                    "value": 11.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "山西",
                    "value": 39.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "山东",
                    "value": 15.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "河北",
                    "value": 23.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }],
                "label": {
                    "emphasis": {
                        "show": false
                    },
                    "normal": {
                        "show": false
                    }
                },
                "mapType": "china",
                "roam": false,
                "type": "map"
            }],
            "title": {
                "text": "2006"
            }
        }, {
            "series": [{
                "center": [100, 38],
                "data": [{
                    "name": "青海",
                    "value": 50.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff1111"
                        },
                        "normal": {
                            "areaColor": "#ff1111"
                        }
                    }
                }, {
                    "name": "新疆",
                    "value": 62.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#b20101"
                        },
                        "normal": {
                            "areaColor": "#b20101"
                        }
                    }
                }, {
                    "name": "西藏",
                    "value": 234.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#260707"
                        },
                        "normal": {
                            "areaColor": "#260707"
                        }
                    }
                }, {
                    "name": "重庆",
                    "value": 35.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "宁夏",
                    "value": 25.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "贵州",
                    "value": 56.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#db0000"
                        },
                        "normal": {
                            "areaColor": "#db0000"
                        }
                    }
                }, {
                    "name": "云南",
                    "value": 47.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff1111"
                        },
                        "normal": {
                            "areaColor": "#ff1111"
                        }
                    }
                }, {
                    "name": "广西",
                    "value": 21.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "甘肃",
                    "value": 41.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff1111"
                        },
                        "normal": {
                            "areaColor": "#ff1111"
                        }
                    }
                }, {
                    "name": "辽宁",
                    "value": 15.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "黑龙江",
                    "value": 21.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "上海",
                    "value": 7.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "四川",
                    "value": 39.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "吉林",
                    "value": 27.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "湖南",
                    "value": 30.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "江西",
                    "value": 16.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "内蒙古",
                    "value": 30.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "福建",
                    "value": 16.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "广东",
                    "value": 16.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "陕西",
                    "value": 25.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "浙江",
                    "value": 6.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "天津",
                    "value": 7.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "北京",
                    "value": 18.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "安徽",
                    "value": 20.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "河南",
                    "value": 21.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "湖北",
                    "value": 17.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "海南",
                    "value": 21.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "江苏",
                    "value": 9.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "山西",
                    "value": 28.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "山东",
                    "value": 12.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "河北",
                    "value": 11.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }],
                "label": {
                    "emphasis": {
                        "show": false
                    },
                    "normal": {
                        "show": false
                    }
                },
                "mapType": "china",
                "roam": false,
                "type": "map"
            }],
            "title": {
                "text": "2008"
            }
        }, {
            "series": [{
                "center": [100, 38],
                "data": [{
                    "name": "青海",
                    "value": 45.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff1111"
                        },
                        "normal": {
                            "areaColor": "#ff1111"
                        }
                    }
                }, {
                    "name": "西藏",
                    "value": 174.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#260707"
                        },
                        "normal": {
                            "areaColor": "#260707"
                        }
                    }
                }, {
                    "name": "宁夏",
                    "value": 29.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "新疆",
                    "value": 43.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff1111"
                        },
                        "normal": {
                            "areaColor": "#ff1111"
                        }
                    }
                }, {
                    "name": "贵州",
                    "value": 35.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "云南",
                    "value": 37.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "重庆",
                    "value": 23.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "甘肃",
                    "value": 33.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "四川",
                    "value": 22.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "广西",
                    "value": 20.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "辽宁",
                    "value": 12.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "黑龙江",
                    "value": 21.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "吉林",
                    "value": 28.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "上海",
                    "value": 6.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "湖南",
                    "value": 26.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "江西",
                    "value": 11.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "内蒙古",
                    "value": 35.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "陕西",
                    "value": 17.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "福建",
                    "value": 12.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "天津",
                    "value": 9.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "浙江",
                    "value": 7.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "广东",
                    "value": 10.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "北京",
                    "value": 13.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "安徽",
                    "value": 21.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "海南",
                    "value": 22.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "湖北",
                    "value": 15.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "河南",
                    "value": 15.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "江苏",
                    "value": 3.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "山西",
                    "value": 14.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "山东",
                    "value": 11.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "河北",
                    "value": 18.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }],
                "label": {
                    "emphasis": {
                        "show": false
                    },
                    "normal": {
                        "show": false
                    }
                },
                "mapType": "china",
                "roam": false,
                "type": "map"
            }],
            "title": {
                "text": "2010"
            }
        }, {
            "series": [{
                "center": [100, 38],
                "data": [{
                    "name": "青海",
                    "value": 36.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "西藏",
                    "value": 176.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#260707"
                        },
                        "normal": {
                            "areaColor": "#260707"
                        }
                    }
                }, {
                    "name": "宁夏",
                    "value": 27.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "重庆",
                    "value": 15.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "贵州",
                    "value": 26.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "云南",
                    "value": 28.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "甘肃",
                    "value": 24.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "辽宁",
                    "value": 7.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "四川",
                    "value": 18.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "黑龙江",
                    "value": 17.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "广西",
                    "value": 17.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "吉林",
                    "value": 16.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "江西",
                    "value": 11.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "新疆",
                    "value": 34.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "上海",
                    "value": 2.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "内蒙古",
                    "value": 20.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "陕西",
                    "value": 10.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "福建",
                    "value": 11.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "天津",
                    "value": 9.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "湖南",
                    "value": 19.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "浙江",
                    "value": 4.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "广东",
                    "value": 9.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "北京",
                    "value": 6.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "海南",
                    "value": 25.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "湖北",
                    "value": 10.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "安徽",
                    "value": 11.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "河南",
                    "value": 9.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "山西",
                    "value": 11.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "江苏",
                    "value": 1.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "山东",
                    "value": 10.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "河北",
                    "value": 10.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }],
                "label": {
                    "emphasis": {
                        "show": false
                    },
                    "normal": {
                        "show": false
                    }
                },
                "mapType": "china",
                "roam": false,
                "type": "map"
            }],
            "title": {
                "text": "2012"
            }
        }, {
            "series": [{
                "center": [100, 38],
                "data": [{
                    "name": "西藏",
                    "value": 108.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#410000"
                        },
                        "normal": {
                            "areaColor": "#410000"
                        }
                    }
                }, {
                    "name": "青海",
                    "value": 33.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "宁夏",
                    "value": 14.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "重庆",
                    "value": 18.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "贵州",
                    "value": 26.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "云南",
                    "value": 22.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "甘肃",
                    "value": 19.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "四川",
                    "value": 18.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "江西",
                    "value": 9.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "上海",
                    "value": 5.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "黑龙江",
                    "value": 14.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "辽宁",
                    "value": 10.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "内蒙古",
                    "value": 19.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "福建",
                    "value": 10.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "吉林",
                    "value": 25.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff6b6b"
                        },
                        "normal": {
                            "areaColor": "#ff6b6b"
                        }
                    }
                }, {
                    "name": "湖南",
                    "value": 14.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "天津",
                    "value": 9.3,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "陕西",
                    "value": 11.6,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "新疆",
                    "value": 39.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff3636"
                        },
                        "normal": {
                            "areaColor": "#ff3636"
                        }
                    }
                }, {
                    "name": "广西",
                    "value": 14.1,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "北京",
                    "value": 7.7,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "浙江",
                    "value": 5.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "海南",
                    "value": 15,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "广东",
                    "value": 8.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "湖北",
                    "value": 9.0,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "安徽",
                    "value": 11.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "河南",
                    "value": 11.2,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "山西",
                    "value": 14.4,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ff8e8e"
                        },
                        "normal": {
                            "areaColor": "#ff8e8e"
                        }
                    }
                }, {
                    "name": "江苏",
                    "value": 1.9,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "河北",
                    "value": 8.8,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }, {
                    "name": "山东",
                    "value": 9.5,
                    "itemStyle": {
                        "emphasis": {
                            "areaColor": "#ffd9d9"
                        },
                        "normal": {
                            "areaColor": "#ffd9d9"
                        }
                    }
                }],
                "label": {
                    "emphasis": {
                        "show": false
                    },
                    "normal": {
                        "show": false
                    }
                },
                "mapType": "china",
                "roam": false,
                "type": "map"
            }],
            "title": {
                "text": "2014"
            }
        }],
        "years": [ "2006", "2008", "2010", "2012", "2014"]
    };
    
    option = {
        baseOption: {
            timeline: {
                axisType: 'category',
                orient: 'vertical',
                autoPlay: true,
                inverse: true,
                playInterval: 5000,
                left: 10,
                right: null,
                top: 20,
                bottom: 20,
                width: 65,
                height: null,
                label: {
                    normal: {
                        textStyle: {
                            color: '#ddd'
                        }
                    },
                    emphasis: {
                        textStyle: {
                            color: '#fff'
                        }
                    }
                },
                symbol: 'none',
                lineStyle: {
                    color: '#555'
                },
                checkpointStyle: {
                    color: '#bbb',
                    borderColor: '#777',
                    borderWidth: 2
                },
                controlStyle: {
                    showNextBtn: true,
                    showPrevBtn: true,
                    normal: {
                        color: '#666',
                        borderColor: '#666'
                    },
                    emphasis: {
                        color: '#aaa',
                        borderColor: '#aaa'
                    }
                },
                data: all.years
            },
            title: {
                left: 'center',
                subtext: '各地臭氧浓度',
                textStyle: {
                    fontSize: 30,
                    color: 'rgba(255, 255, 255, 0.5)'
                },
                subtextStyle: {
                    fontSize: 16,
                    color: 'rgba(255, 255, 255, 0.3)'
                }
            },
            backgroundColor: '#5e5856',
            tooltip: {
                trigger: 'item',
                formatter: '{b}: {c}'
            },
            series: [],
            animationDurationUpdate: 1000,
            animationEasingUpdate: 'quinticInOut'
        },
        options: all.options
    };
    myChart.setOption(option);
    
    })();

// #page2-box6 倒三角
(function(){
    var myChart = echarts.init(document.querySelector('#page2-box6'));
    option = {
        title: {
            text: '城市混浊岛效应',
            subtext: '主要影响因素',
            x:'center',
            textStyle: {
                color: '#fff'
            }
          
        },
        backgroundColor: '#5e5856',
        color: ['#d6a99a', '#9f7567', '#755c54', '#564640', '#3b312e', ],
      
        series : [
            {
                name:'漏斗图',
                type:'funnel',
                x: '10%',
                y: 50,
                //x2: 80,
                y2: 20,
                width: '80%',
                // height: {totalHeight} - y - y2,
                min: 0,
                max: 100,
                minSize: '0%',
                maxSize: '100%',
                sort : 'descending', // 'ascending', 'descending'
                gap :0,
                
                data:[
                    {value:60, name:'工业排放'},
                    {value:40, name:'交通尾气'},
                    {value:20, name:'能源消耗'},
                    {value:80, name:'建筑施工与扬尘'},
                    {value:100, name:'生活垃圾处理'},
                    // {value:30, name:'农业活动'},
                    
                   
                ].sort(function (a, b) { return a.value - b.value}),
                roseType: true,
                label: {
                    normal: {
                        formatter: function (params) {
                            return params.name + ' ' + params.value + '%';
                        },
                        position: 'center'
                    }
                },
                itemStyle: {
                    normal: {
                        borderWidth: 0,
                        shadowBlur: 30,
                        shadowOffsetX: 0,
                        shadowOffsetY: 10,
                        shadowColor: 'rgba(0, 0, 0, 0.5)'
                    }
                }
                
            }
            
        ]
    };
    
    myChart.setOption(option);
    })();

// #page2-box1 菱形
(function(){
    var myChart = echarts.init(document.querySelector('#page2-box1'));
    var value = 0.60;
    var data = [value, value, value];
    option = {
        backgroundColor: '#5e5856',
        title: {
            text: (value * 100).toFixed(0) + '{a|%}',
            textStyle: {
                fontSize: 50,
                fontFamily: 'Microsoft Yahei',
                fontWeight: 'normal',
                color: '#fff',
                rich: {
                    a: {
                        fontSize: 28,
                    }
                }
            },
            x: 'center',
            y: '35%'
        },
        graphic: [{
            type: 'group',
            left: 'center',
            top: '60%',
            children: [{
                type: 'text',
                z: 100,
                left: '10',
                top: 'middle',
                style: {
                    fill: '#fff',
                    text: '云量统计',
                    font: '20px Microsoft YaHei'
                }
            }]
        }],
        series: [{
            type: 'liquidFill',
            radius: '80%',
            center: ['50%', '50%'],
            shape: 'diamond',
            data: data,
            backgroundStyle: {
                color: '#766e6b',
            },
            outline: {
                borderDistance: 4,
                itemStyle: {
                    borderWidth: 5,
                    borderColor: "#6d300e",
                    shadowBlur: 0,
                }
            },
            color: ['#e08b2a', '#f1ad2c', '#6e320e'],
            label: {
                normal: {
                    formatter: '',
                }
            }
        }]
    };
    myChart.setOption(option);
    })();

// #page2-box5 螺形
(function(){
    var myChart = echarts.init(document.querySelector('#page2-box5'));
    var data = [];
for (var circle = 0; circle < 5; ++circle) {
    for (var i = 0; i <= 100; i++) {
        var theta = i / 100 * 360;
        var alpha = circle * 360 + theta;
        var r = Math.pow(Math.E, 0.003 * alpha);
        data.push([r, theta]);
    }
}

option = {
    title: {
        text: '今日云量',
        x:'center',
        y:35
    },
    polar: {},
    tooltip: {
        trigger: 'item'
    },
    angleAxis: {
        type: 'value',
        startAngle: 135,
        show: false
    },
    radiusAxis: {
        show: false,
        max: 225
    },
    series: [{
        coordinateSystem: 'polar',
        name: 'line',
        type: 'line',
        data: data,
        symbolSize: 0,
        symbol: 'circle',
        areaStyle: {
            normal: {
                color: new echarts.graphic.RadialGradient(0.64, 0.5, 1, [{
                    offset: 0.1,
                    color: 'rgba(255, 0, 0, 0.5)'
                }, {
                    offset: 1,
                    color: 'rgba(255, 255, 0, 0)'
                }], false)
            }
        },
        lineStyle: {
            normal: {
                color: '#C25353',
                width: 3
            }
        }
    }]
};
    myChart.setOption(option);
    })();