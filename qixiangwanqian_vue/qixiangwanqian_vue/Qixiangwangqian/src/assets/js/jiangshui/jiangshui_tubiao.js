// page1-box11 琴键图表
(function(){
    var myChart = echarts.init(document.querySelector('#page1-box11'));
    var xAxisData = [];
    var data = [];
    var data2 = [];
    for (var i = 0; i < 50; i++) {
        xAxisData.push(i);
        data.push((Math.sin(i / 5) * (i / 5 -10) + i / 6) * 5);
        data2.push((Math.sin(i / 5) * (i / 5 + 10) + i / 6) * 3);
    }

option = {
    backgroundColor: '#999d94',
    xAxis: [{
        show: false,
        data: xAxisData
    }, {
        show: false,
        data: xAxisData
    }],
    visualMap: {
        show: false,
        min: 0,
        max: 50,
        dimension: 0,
        inRange: {
            color: ['#4a657a', '#308e92', '#b1cfa5', '#f5d69f', '#f5898b', '#ef5055']
        }
    },
    yAxis: {
        axisLine: {
            show: false
        },
        axisLabel: {
            textStyle: {
                color: '#4a657a'
            }  
        },
        splitLine: {
            show: true,
            lineStyle: {
                color: '#999d94'
            }
        },
        axisTick: {
            show: false
        }
    },
    series: [{
        name: 'back',
        type: 'bar',
        data: data2,
        z: 1,
        itemStyle: {
            normal: {
                opacity: 0.4,
                barBorderRadius: 5,
                shadowBlur: 3,
                shadowColor: '#111'
            }
        }
    }, {
        name: 'Simulate Shadow',
        type: 'line',
        data: data,
        z: 2,
        showSymbol: false,
        animationDelay: 0,
        animationEasing: 'linear',
        animationDuration: 1200,
        lineStyle: {
            normal: {
                color: 'transparent'
            }  
        },
        areaStyle: {
            normal: {
                color: '#08263a',
                shadowBlur: 50,
                shadowColor: '#000'
            }
        }
    }, {
        name: 'front',
        type: 'bar',
        data: data,
        xAxisIndex: 1,
        z: 3,
        itemStyle: {
            normal: {
                barBorderRadius: 5
            }
        }
    }],
    animationEasing: 'elasticOut',
    animationEasingUpdate: 'elasticOut',
    animationDelay: function (idx) {
        return idx * 20;
    },
    animationDelayUpdate: function (idx) {
        return idx * 20;
    }
};
myChart.setOption(option);
})();

// page2-box5 双向Bar图
(function(){
    var myChart = echarts.init(document.querySelector('#page2-box5'));
    var myData = ['中国', '美国', '俄罗斯', '日本', '菲律宾', '泰国', '韩国', '英国', '巴西', '澳大利亚', '加拿大', '新加坡', '迪拜', '古巴', '巴拿马', '巴勒斯坦'];
    var databeast = {
        1: [389, 259, 262, 324, 232, 176, 196, 214, 133, 370, 268, 360, 185, 392, 392, 153],
        2: [111, 315, 139, 375, 204, 352, 163, 258, 385, 209, 209, 243, 204, 352, 163, 258],
        3: [227, 210, 328, 292, 241, 110, 130, 185, 392, 392, 153, 187, 150, 200, 250, 300],
        4: [100, 350, 300, 250, 200, 150, 100, 150, 200, 250, 300, 350, 400, 350, 300, 250],
        5: [280, 128, 255, 254, 313, 143, 360, 343, 338, 163, 333, 317, 263, 302, 372, 163],
        6: [121, 388, 233, 309, 133, 308, 297, 283, 349, 273, 229, 238, 224, 291, 185, 203],
        7: [200, 350, 300, 250, 200, 150, 100, 150, 200, 250, 300, 350, 400, 350, 300, 250],
        8: [380, 129, 173, 101, 310, 393, 386, 296, 366, 268, 208, 149, 356, 239, 208, 330],
        9: [363, 396, 388, 108, 325, 120, 180, 292, 200, 309, 223, 236, 209, 271, 215, 216],
        10: [300, 350, 300, 250, 200, 150, 100, 150, 200, 250, 300, 350, 400, 350, 300, 250],
        11: [100, 350, 300, 250, 200, 150, 100, 150, 200, 250, 300, 350, 400, 350, 300, 250],
        12: [280, 128, 255, 254, 313, 143, 360, 343, 338, 163, 333, 317, 263, 302, 372, 163],
    
    };
    var databeauty = {
        1: [121, 388, 233, 309, 133, 308, 297, 283, 349, 273, 229, 238, 224, 291, 185, 203],
        2: [200, 350, 300, 250, 200, 150, 100, 150, 200, 250, 300, 350, 400, 350, 300, 250],
        3: [380, 129, 173, 101, 310, 393, 386, 296, 366, 268, 208, 149, 356, 239, 208, 330],
        4: [363, 396, 388, 108, 325, 120, 180, 292, 200, 309, 223, 236, 209, 271, 215, 216],
        5: [300, 350, 300, 250, 200, 150, 100, 150, 200, 250, 300, 350, 400, 350, 300, 250],
        6: [100, 350, 300, 250, 200, 150, 100, 150, 200, 250, 300, 350, 400, 350, 300, 250],
        7: [280, 128, 255, 254, 313, 143, 360, 343, 338, 163, 333, 317, 263, 302, 372, 163],
        8: [389, 259, 262, 324, 232, 176, 196, 214, 133, 370, 268, 360, 185, 392, 392, 153],
        9: [111, 315, 139, 375, 204, 352, 163, 258, 385, 209, 209, 243, 204, 352, 163, 258],
        10: [227, 210, 328, 292, 241, 110, 130, 185, 392, 392, 153, 187, 150, 200, 250, 300],
        11: [100, 350, 300, 250, 200, 150, 100, 150, 200, 250, 300, 350, 400, 350, 300, 250],
        12: [280, 128, 255, 254, 313, 143, 360, 343, 338, 163, 333, 317, 263, 302, 372, 163],
    
    };
    var timeLineData = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12];
    
    option = {
        baseOption: {
            backgroundColor: '#555e53',
            timeline: {
                show: true,
                axisType: 'category',
                tooltip: {
                    show: true,
                    formatter: function(params) {
                        console.log(params);
                        return params.name + '月份数据统计';
                    }
                },
                autoPlay: true,
                currentIndex: 6,
                playInterval: 1000,
                label: {
                    normal: {
                        show: true,
                        interval: 'auto',
                        formatter: '{value}月',
                    },
                },
                data: [],
            },
            title: {
                //   text:'大北京景点帅哥美女统计', 
                textStyle: {
                    color: '#fff',
                    fontSize: 16,
                },
                // subtext: '作者:花自飘凌水自流',
            },
            legend: {
                data: ['降水量', '洪涝指数'],
                top: 4,
                right: '20%',
                textStyle: {
                    color: '#fff',
                },
            },
            tooltip: {
                show: true,
                trigger: 'axis',
                formatter: '{b}<br/>{a}: {c}',
                axisPointer: {
                    type: 'shadow',
                }
            },
            
            toolbox:{
                right:20,
                feature:{
                    saveAsImage: {},
                    restore: {},
                    dataView: {},
                    dataZoom: {},
                    magicType: {
                        type:['line','bar']
                    },
                    // brush: {},
                }
            },
            
            grid: [{
                show: false,
                left: '4%',
                top: 60,
                bottom: 60,
                containLabel: true,
                width: '46%',
            }, {
                show: false,
                left: '50.5%',
                top: 80,
                bottom: 60,
                width: '0%',
            }, {
                show: false,
                right: '4%',
                top: 60,
                bottom: 60,
                containLabel: true,
                width: '46%',
            }, ],
    
            xAxis: [
                {
                type: 'value',
                inverse: true,
                axisLine: {
                    show: false,
                },
                axisTick: {
                    show: false,
                },
                position: 'top',
                axisLabel: {
                    show: true,
                    textStyle: {
                        color: '#B2B2B2',
                        fontSize: 12,
                    },
                },
                splitLine: {
                    show: true,
                    lineStyle: {
                        color: '#1F2022',
                        width: 1,
                        type: 'solid',
                    },
                },
            }, {
                gridIndex: 1,
                show: false,
            }, {
                gridIndex: 2,
                type: 'value',
                axisLine: {
                    show: false,
                },
                axisTick: {
                    show: false,
                },
                position: 'top',
                axisLabel: {
                    show: true,
                    textStyle: {
                        color: '#B2B2B2',
                        fontSize: 12,
                    },
                },
                splitLine: {
                    show: true,
                    lineStyle: {
                        color: '#1F2022',
                        width: 1,
                        type: 'solid',
                    },
                },
            }, ],
            yAxis: [{
                type: 'category',
                inverse: true,
                position: 'right',
                axisLine: {
                    show: false
                },
                axisTick: {
                    show: false
                },
                axisLabel: {
                    show: false,
                    margin: 8,
                    textStyle: {
                        color: '#9D9EA0',
                        fontSize: 12,
                    },
    
                },
                data: myData,
            }, {
                gridIndex: 1,
                type: 'category',
                inverse: true,
                position: 'left',
                axisLine: {
                    show: false
                },
                axisTick: {
                    show: false
                },
                axisLabel: {
                    show: true,
                    textStyle: {
                        color: '#9D9EA0',
                        fontSize: 12,
                    },
    
                },
                data: myData.map(function(value) {
                    return {
                        value: value,
                        textStyle: {
                            align: 'center',
                        }
                    }
                }),
            }, {
                gridIndex: 2,
                type: 'category',
                inverse: true,
                position: 'left',
                axisLine: {
                    show: false
                },
                axisTick: {
                    show: false
                },
                axisLabel: {
                    show: false,
                    textStyle: {
                        color: '#9D9EA0',
                        fontSize: 12,
                    },
    
                },
                data: myData,
            }, ],
            series: [],
    
        },
    
        options: [],
    
    
    };
    
    for (var i = 0; i < timeLineData.length; i++) {
        option.baseOption.timeline.data.push(timeLineData[i]);
        option.options.push({
            title: {
                text: '世界各地'  + '降水指数与洪涝系数',
            },
            series: [{
                    name: '降水量',
                    type: 'bar',
                    barGap: 20,
                    barWidth: 20,
                    label: {
                        normal: {
                            show: false,
                        },
                        emphasis: {
                            show: true,
                            position: 'left',
                            offset: [0, 0],
                            textStyle: {
                                color: '#fff',
                                fontSize: 14,
                            },
                        },
                    },
                    itemStyle: {
                        normal: {
                            color: '#659F83',
                        },
                        emphasis: {
                            color: '#08C7AE',
                        },
                    },
                    data: databeast[timeLineData[i]],
                },
    
    
                {
                    name: '发生洪涝点',
                    type: 'bar',
                    barGap: 20,
                    barWidth: 20,
                    xAxisIndex: 2,
                    yAxisIndex: 2,
                    label: {
                        normal: {
                            show: false,
                        },
                        emphasis: {
                            show: true,
                            position: 'right',
                            offset: [0, 0],
                            textStyle: {
                                color: '#fff',
                                fontSize: 14,
                            },
                        },
                    },
                    itemStyle: {
                        normal: {
                            color: '#F68989',
                        },
                        emphasis: {
                            color: '#F94646',
                        },
                    },
                    data: databeauty[timeLineData[i]],
                }
            ]
        });
    }
    myChart.setOption(option);
})();

// #page1-box10圆球
(function(){
    var myChart = echarts.init(document.querySelector('#page1-box10'));
    var labelData = [];
var labelData1 = [];
for (var i = 0; i < 150; ++i) {
    labelData.push({
        value: 1,
        name: i,
        itemStyle: {
            normal: {
                color: 'rgba(0,209,228,0)',
            }
        }
    });
}
for (var i = 0; i < labelData.length; ++i) {
    if (labelData[i].name < 50) {
        labelData[i].itemStyle = {
            normal: {
                color: new echarts.graphic.LinearGradient(
                    0, 1, 0, 0,
                    [{
                            offset: 0,
                            color: '#6dfbff'
                        },
                        {
                            offset: 1,
                            color: '#02aeff'
                        }
                    ]
                )
            },

        }
    }
}
for (var i = 0; i < 150; ++i) {
    labelData1.push({
        value: 1,
        name: i,
        itemStyle: {
            normal: {
                color: 'rgba(0,209,228,0)',
            }
        }
    });
}
for (var i = 0; i < labelData1.length; ++i) {
    if (labelData1[i].name < 150) {
        labelData1[i].itemStyle = {
            normal: {
                color: '#464451',
            },

        }
    }
}

function Pie() {
    let dataArr = [];
    for (var i = 0; i < 100; i++) {
        if (i % 10 === 0) {
            dataArr.push({
                name: (i + 1).toString(),
                value: 30,
                itemStyle: {
                    normal: {
                        color: "rgba(0,255,255,1)",
                        borderWidth: 0,
                        borderColor: "rgba(0,0,0,0)",
                    }
                }
            })
        } else {
            dataArr.push({
                name: (i + 1).toString(),
                value: 100,
                itemStyle: {
                    normal: {
                        color: "rgba(0,0,0,0)",
                        borderWidth: 0,
                        borderColor: "rgba(0,0,0,0)"
                    }
                }
            })
        }
    }
    return dataArr
}

function Pie1() {
    let dataArr = [];
    for (var i = 0; i < 100; i++) {
        if (i % 5 === 0) {
            dataArr.push({
                name: (i + 1).toString(),
                value: 20,
                itemStyle: {
                    normal: {
                        color: "rgba(0,255,255,1)",
                        borderWidth: 0,
                        borderColor: "rgba(0,0,0,0)"
                    }
                }
            })
        } else {
            dataArr.push({
                name: (i + 1).toString(),
                value: 100,
                itemStyle: {
                    normal: {
                        color: "rgba(0,0,0,0)",
                        borderWidth: 0,
                        borderColor: "rgba(0,0,0,0)"
                    }
                }
            })
        }
    }
    return dataArr
}

function Pie2() {
    let dataArr = [];
    for (var i = 0; i < 100; i++) {
        if (i % 5 === 0) {
            dataArr.push({
                name: (i + 1).toString(),
                value: 20,
                itemStyle: {
                    normal: {
                        color: "rgba(0,255,255,.3)",
                        borderWidth: 0,
                        borderColor: "rgba(0,0,0,0)"
                    }
                }
            })
        } else {
            dataArr.push({
                name: (i + 1).toString(),
                value: 100,
                itemStyle: {
                    normal: {
                        color: "rgba(0,0,0,0)",
                        borderWidth: 0,
                        borderColor: "rgba(0,0,0,0)"
                    }
                }
            })
        }
    }
    return dataArr
}

function Pie3() {
    let dataArr = [];
    for (var i = 0; i < 100; i++) {
        if (i % 10 === 0) {
            dataArr.push({
                name: (i + 1).toString(),
                value: 30,
                itemStyle: {
                    normal: {
                        color: "rgba(0,255,255,.5)",
                        borderWidth: 0,
                        borderColor: "rgba(0,0,0,0)"
                    }
                }
            })
        } else {
            dataArr.push({
                name: (i + 1).toString(),
                value: 100,
                itemStyle: {
                    normal: {
                        color: "rgba(0,0,0,0)",
                        borderWidth: 0,
                        borderColor: "rgba(0,0,0,0)"
                    }
                }
            })
        }
    }
    return dataArr
}
option = {
    backgroundColor: '#999d94',
    title: [{
        text: '75%',
        x: '50%',
        y: '37%',
        textAlign: 'center',
        textStyle: {
            fontSize: '60',
            fontWeight: '200',
            color: '#79ffff',
            textAlign: 'center',
        },
    }, {
        text: 'DESIGN ELEMENTS',
        left: '50%',
        top: '60%',
        textAlign: 'center',
        textStyle: {
            fontSize: '8',
            fontWeight: '400',
            color: '#5c5a68',
            textAlign: 'center',
        },
    }, {
        text: 'DONUT CHART',
        left: '50%',
        top: '56%',
        textAlign: 'center',
        textStyle: {
            fontSize: '',
            fontWeight: '400',
            color: '#484556',
            textAlign: 'center',
        },
    }, ],
    polar: {
        radius: ['51%', '47%'],
        center: ['50%', '50%'],
    },
    angleAxis: {
        max: 100,
        show: false,
        startAngle: 0,
    },
    radiusAxis: {
        type: 'category',
        show: true,
        axisLabel: {
            show: false,
        },
        axisLine: {
            show: false,

        },
        axisTick: {
            show: false
        },
    },
    series: [{
            name: '',
            type: 'bar',
            roundCap: true,
            barWidth: 100,
            showBackground: true,
            backgroundStyle: {
                color: '#464451',
            },
            data: [75],
            coordinateSystem: 'polar',
            itemStyle: {
                normal: {
                    color: new echarts.graphic.LinearGradient(1, 0, 0, 0, [{
                        offset: 0,
                        color: '#0ff'
                    }, {
                        offset: 1,
                        color: '#02aeff'
                    }]),
                }
            }
        },
        {
            hoverAnimation: false,
            type: 'pie',
            z: 2,
            data: labelData,
            radius: ['52%', '59%'],
            zlevel: -2,
            itemStyle: {
                normal: {
                    borderColor: '#999d94',
                    borderWidth: 8,
                }
            },
            label: {
                normal: {
                    position: 'inside',
                    show: false,
                }
            },
        },
        {
            hoverAnimation: false,
            type: 'pie',
            z: 1,
            data: labelData1,
            radius: ['52%', '59%'],
            zlevel: -2,
            itemStyle: {
                normal: {
                    borderColor: '#1f1e26',
                    borderWidth: 4,
                }
            },
            label: {
                normal: {
                    position: 'inside',
                    show: false,
                }
            },
        },
        {
            type: 'pie',
            radius: ['42%', '43%'],
            center: ['50%', '50%'],
            data: [{
                    hoverOffset: 1,
                    value: 100,
                    name: '',
                    itemStyle: {
                        color: '#ff6189',
                    },
                    label: {
                        show: false
                    },
                    labelLine: {
                        normal: {
                            smooth: true,
                            lineStyle: {
                                width: 0
                            }
                        }
                    },
                    hoverAnimation: false,
                },
                {
                    label: {
                        show: false
                    },
                    labelLine: {
                        normal: {
                            smooth: true,
                            lineStyle: {
                                width: 0
                            }
                        }
                    },
                    value: 100 - 75,
                    hoverAnimation: false,
                    itemStyle: {
                        color: '#3c3a48',
                    },
                }
            ]
        },

        {
            type: 'pie',
            zlevel: 0,
            silent: true,
            radius: ['67%', '65.5%'],
            z: 1,
            label: {
                normal: {
                    show: false
                },
            },
            labelLine: {
                normal: {
                    show: false
                }
            },
            data: Pie()
        },
        {
            type: 'pie',
            zlevel: 0,
            silent: true,
            startAngle: -150,
            radius: ['65%', '63.5%'],
            z: 1,
            label: {
                normal: {
                    show: false
                },
            },
            labelLine: {
                normal: {
                    show: false
                }
            },
            data: Pie3()
        },
        {
            type: 'pie',
            zlevel: 0,
            silent: true,
            startAngle: -140,
            radius: ['68%', '66.5%'],
            z: 1,
            label: {
                normal: {
                    show: false
                },
            },
            labelLine: {
                normal: {
                    show: false
                }
            },
            data: Pie()
        },
        {
            type: 'pie',
            zlevel: 0,
            silent: true,
            radius: ['61%', '60%'],
            z: 1,
            label: {
                normal: {
                    show: false
                },
            },
            labelLine: {
                normal: {
                    show: false
                }
            },
            data: Pie1()
        },
        {
            type: 'pie',
            zlevel: 0,
            silent: true,
            startAngle: -140,
            radius: ['61%', '60%'],
            z: 1,
            label: {
                normal: {
                    show: false
                },
            },
            labelLine: {
                normal: {
                    show: false
                }
            },
            data: Pie2()
        },
        {
            type: 'pie',
            zlevel: 0,
            silent: true,
            startAngle: -147.5,
            radius: ['61%', '60%'],
            z: 1,
            label: {
                normal: {
                    show: false
                },
            },
            labelLine: {
                normal: {
                    show: false
                }
            },
            data: Pie2()
        },

    ]
};
    
    myChart.setOption(option);

})();

// #page1-box9地图
(function(){
	var myChart=echarts.init(document.querySelector("#page1-box9"));	
	var uploadedDataURL = "../json/China.json";
	var geoGpsMap = {
	    '1': [127.9688, 45.368],
	    '2': [116.4551, 40.2539],
	    '3': [109.1162, 34.2004],
	    '4': [113.12244, 23.009505],
	    '5': [87.9236, 43.5883],
	    '6': [91.11, 29.97],
	};
	var geoCoordMap = {
	    '台湾': [121.5135, 25.0308],
	    '黑龙江': [127.9688, 45.368],
	    '内蒙古': [110.3467, 41.4899],
	    "吉林": [125.8154, 44.2584],
	    '北京市': [116.4551, 40.2539],
	    "辽宁": [123.1238, 42.1216],
	    "河北": [114.4995, 38.1006],
	    "天津": [117.4219, 39.4189],
	    "山西": [112.3352, 37.9413],
	    "陕西": [109.1162, 34.2004],
	    "甘肃": [103.5901, 36.3043],
	    "宁夏": [106.3586, 38.1775],
	    "青海": [101.4038, 36.8207],
	    "新疆": [87.9236, 43.5883],
	    "西藏": [91.11, 29.97],
	    "四川": [103.9526, 30.7617],
	    "重庆": [108.384366, 30.439702],
	    "山东": [117.1582, 36.8701],
	    "河南": [113.4668, 34.6234],
	    "江苏": [118.8062, 31.9208],
	    "安徽": [117.29, 32.0581],
	    "湖北": [114.3896, 30.6628],
	    "浙江": [119.5313, 29.8773],
	    "福建": [119.4543, 25.9222],
	    "江西": [116.0046, 28.6633],
	    "湖南": [113.0823, 28.2568],
	    "贵州": [106.6992, 26.7682],
	    "云南": [102.9199, 25.4663],
	    "广东": [113.12244, 23.009505],
	    "广西": [108.479, 23.1152],
	    "海南": [110.3893, 19.8516],
	    '上海': [121.4648, 31.2891],
	
	};
	
	var colors = [
	    ["#1DE9B6", "#F46E36", "#04B9FF", "#5DBD32", "#FFC809", "#FB95D5", "#BDA29A", "#6E7074", "#546570", "#C4CCD3"],
	    ["#37A2DA", "#67E0E3", "#32C5E9", "#9FE6B8", "#FFDB5C", "#FF9F7F", "#FB7293", "#E062AE", "#E690D1", "#E7BCF3", "#9D96F5", "#8378EA", "#8378EA"],
	    ["#DD6B66", "#759AA0", "#E69D87", "#8DC1A9", "#EA7E53", "#EEDD78", "#73A373", "#73B9BC", "#7289AB", "#91CA8C", "#F49F42"],
	];
	var colorIndex = 0;
	$(function() {
	    // var geoCoordMap = {
	    //     '郑州': [113.64964385, 34.7566100641],
	    //     '开封': [114.351642118, 34.8018541758],
	    //     '洛阳': [112.447524769, 34.6573678177],
	    //     '平顶山': [113.300848978, 33.7453014565],
	    //     '安阳': [114.351806508, 36.1102667222],
	    //     '鹤壁': [114.297769838, 35.7554258742],
	    //     '新乡': [113.912690161, 35.3072575577],
	    //     '焦作': [113.211835885, 35.234607555],
	    //     '濮阳': [115.026627441, 35.7532978882],
	    //     '漯河': [114.0460614, 33.5762786885],
	    //     '三门峡': [111.181262093, 34.7833199411],
	    //     '南阳': [112.542841901, 33.0114195691],
	    //     "商丘": [115.641885688, 34.4385886402],
	    //     '信阳': [114.085490993, 32.1285823075],
	    //     '周口': [114.654101942, 33.6237408181],
	    //     '许昌': [113.83531246, 34.0267395887],
	    //     '驻马店': [114.049153547, 32.9831581541]
	    // };
	
	    var year = ["2014", "2015", "2016", "2017", "2018"];
	    var mapData = [
	        [],
	        [],
	        [],
	        [],
	        [],
	        []
	    ];
	
	    /*柱子Y名称*/
	    var categoryData = [];
	    var barData = [];
	    for (var key in geoCoordMap) {
	        categoryData.push(key);
	        mapData[0].push({
	            "year": '2014',
	            "name": key,
	            "value": randomNum(100, 300)
	        });
	        mapData[1].push({
	            "year": '2015',
	            "name": key,
	            "value": randomNum(100, 300)
	        });
	        mapData[2].push({
	            "year": '2016',
	            "name": key,
	            "value": randomNum(100, 300)
	        });
	        mapData[3].push({
	            "year": '2017',
	            "name": key,
	            "value": randomNum(100, 300)
	        });
	        mapData[4].push({
	            "year": '2018',
	            "name": key,
	            "value": randomNum(100, 300)
	        });
	
	    }
	    for (var i = 0; i < mapData.length; i++) {
	        barData.push([]);
	        for (var j = 0; j < mapData[i].length; j++) {
	            barData[i].push(mapData[i][j].value)
	        }
	    }
	    $.getJSON(uploadedDataURL, function(geoJson) {
	
	        echarts.registerMap('china', geoJson);
	        var convertData = function(data) {
	            var res = [];
	            for (var i = 0; i < data.length; i++) {
	                var geoCoord = geoCoordMap[data[i].name];
	                if (geoCoord) {
	                    res.push({
	                        name: data[i].name,
	                        value: geoCoord.concat(data[i].value)
	                    });
	                }
	            }
	            return res;
	        };
	
	        var convertToLineData = function(data, gps) {
	            var res = [];
	            for (var i = 0; i < data.length; i++) {
	                var dataItem = data[i];
	                var fromCoord = geoCoordMap[dataItem.name];
	                debugger;
	                var toCoord = gps; //郑州
	                //  var toCoord = geoGps[Math.random()*3]; 
	                if (fromCoord && toCoord) {
	                    res.push([{
	                        coord: fromCoord,
	                        value: dataItem.value
	                    }, {
	                        coord: toCoord,
	                    }]);
	                }
	            }
	            return res;
	        };
	
	        optionXyMap01 = {
	            timeline: {
	                data: year,
	                axisType: 'category',
	                autoPlay: true,
	                playInterval: 3000,
	                left: '10%',
	                right: '10%',
	                bottom: '3%',
	                width: '80%',
	                //  height: null,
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
	                symbolSize: 10,
	                lineStyle: {
	                    color: '#555'
	                },
	                checkpointStyle: {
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
	
	            },
	            baseOption: {
	                animation: true,
	                animationDuration: 1000,
	                animationEasing: 'cubicInOut',
	                animationDurationUpdate: 1000,
	                animationEasingUpdate: 'cubicInOut',
	                grid: {
	                    right: '1%',
	                    top: '15%',
	                    bottom: '10%',
	                    width: '20%'
	                },
	                tooltip: {
	                    trigger: 'axis', // hover触发器
	                    axisPointer: { // 坐标轴指示器，坐标轴触发有效
	                        type: 'shadow', // 默认为直线，可选为：'line' | 'shadow'
	                        shadowStyle: {
	                            color: 'rgba(150,150,150,0.1)' //hover颜色
	                        }
	                    }
	                },
	                geo: {
	                    show: true,
	                    map: 'china',
	                    roam: true,
	                    zoom: 1,
	                    center: [113.83531246, 34.0267395887],
	                    label: {
	                        emphasis: {
	                            show: false
	                        }
	                    },
	                    itemStyle: {
	                        normal: {
	                            borderColor: 'rgba(147, 235, 248, 1)',
	                            borderWidth: 1,
	                            areaColor: {
	                                type: 'radial',
	                                x: 0.5,
	                                y: 0.5,
	                                r: 0.8,
	                                colorStops: [{
	                                    offset: 0,
	                                    color: 'rgba(147, 235, 248, 0)' // 0% 处的颜色
	                                }, {
	                                    offset: 1,
	                                    color: 'rgba(147, 235, 248, .2)' // 100% 处的颜色
	                                }],
	                                globalCoord: false // 缺省为 false
	                            },
	                            shadowColor: 'rgba(128, 217, 248, 1)',
	                            // shadowColor: 'rgba(255, 255, 255, 1)',
	                            shadowOffsetX: -2,
	                            shadowOffsetY: 2,
	                            shadowBlur: 10
	                        },
	                        emphasis: {
	                            areaColor: '#389BB7',
	                            borderWidth: 0
	                        }
	                    }
	                },
	            },
	            options: []
	
	        };
	        for (var n = 0; n < year.length; n++) {
	            optionXyMap01.options.push({
	                backgroundColor: '#999d94',
	                title: [{
	                        /* text: '地图',
	                         subtext: '内部数据请勿外传',
	                         left: 'center',
	                         textStyle: {
	                             color: '#fff'
	                         }*/
	                    },
	                    {
	                        id: 'statistic',
	                        text: year[n] + "年中国各地降水数据统计情况",
	                        left: '15%',
	                        top: '8%',
	                        textStyle: {
	                            color: '#fff',
	                            fontSize: 30
	                        }
	                    }
	                ],
	                xAxis: {
	                    type: 'value',
	                    scale: true,
	                    position: 'top',
	                    min: 0,
	                    boundaryGap: false,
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
	                        margin: 2,
	                        textStyle: {
	                            color: '#aaa'
	                        }
	                    },
	                },
	                yAxis: {
	                    type: 'category',
	                    //  name: 'TOP 20',
	                    nameGap: 16,
	                    axisLine: {
	                        show: true,
	                        lineStyle: {
	                            color: '#ddd'
	                        }
	                    },
	                    axisTick: {
	                        show: false,
	                        lineStyle: {
	                            color: '#ddd'
	                        }
	                    },
	                    axisLabel: {
	                        interval: 0,
	                        textStyle: {
	                            color: '#ddd'
	                        }
	                    },
	                    data: categoryData
	                },
	                series: [
	                    //未知作用
	                    {
	                        //文字和标志
	                        name: 'light',
	                        type: 'scatter',
	                        coordinateSystem: 'geo',
	                        data: convertData(mapData[n]),
	                        symbolSize: function(val) {
	                            return val[2] / 10;
	                        },
	                        label: {
	                            normal: {
	                                formatter: '{b}',
	                                position: 'right',
	                                show: true
	                            },
	                            emphasis: {
	                                show: true
	                            }
	                        },
	                        itemStyle: {
	                            normal: {
	                                color: colors[colorIndex][n]
	                            }
	                        }
	                    },
	                    //地图？
	                    {
	                        type: 'map',
	                        map: 'china',
	                        geoIndex: 0,
	                        aspectScale: 0.75, //长宽比
	                        showLegendSymbol: false, // 存在legend时显示
	                        label: {
	                            normal: {
	                                show: false
	                            },
	                            emphasis: {
	                                show: false,
	                                textStyle: {
	                                    color: '#fff'
	                                }
	                            }
	                        },
	                        roam: true,
	                        itemStyle: {
	                            normal: {
	                                areaColor: '#031525',
	                                borderColor: '#FFFFFF',
	                            },
	                            emphasis: {
	                                areaColor: '#2B91B7'
	                            }
	                        },
	                        animation: false,
	                        data: mapData
	                    },
	                    //地图点的动画效果
	                    {
	                        //  name: 'Top 5',
	                        type: 'effectScatter',
	                        coordinateSystem: 'geo',
	                        data: convertData(mapData[n].sort(function(a, b) {
	                            return b.value - a.value;
	                        }).slice(0, 20)),
	                        symbolSize: function(val) {
	                            return val[2] / 10;
	                        },
	                        showEffectOn: 'render',
	                        rippleEffect: {
	                            brushType: 'stroke'
	                        },
	                        hoverAnimation: true,
	                        label: {
	                            normal: {
	                                formatter: '{b}',
	                                position: 'right',
	                                show: true
	                            }
	                        },
	                        itemStyle: {
	                            normal: {
	                                color: colors[colorIndex][n],
	                                shadowBlur: 10,
	                                shadowColor: colors[colorIndex][n]
	                            }
	                        },
	                        zlevel: 1
	                    },
	                    //地图线的动画效果
	                    {
	                        type: 'lines',
	                        zlevel: 2,
	                        effect: {
	                            show: true,
	                            period: 4, //箭头指向速度，值越小速度越快
	                            trailLength: 0.02, //特效尾迹长度[0,1]值越大，尾迹越长重
	                            symbol: 'arrow', //箭头图标
	                            symbolSize: 3, //图标大小
	                        },
	                        lineStyle: {
	                            normal: {
	                                color: colors[colorIndex][n],
	                                width: 0.1, //尾迹线条宽度
	                                opacity: 0.5, //尾迹线条透明度
	                                curveness: .3 //尾迹线条曲直度
	                            }
	                        },
	                        data: convertToLineData(mapData[n], geoGpsMap[Math.ceil(Math.random() * 6)])
	                    },
	                    //柱状图
	                    {
	                        zlevel: 1.5,
	                        type: 'bar',
	                        symbol: 'none',
	                        itemStyle: {
	                            normal: {
	                                color: colors[colorIndex][n]
	                            }
	                        },
	                        data: barData[n]
	                    }
	                ]
	            })
	        }
	        myChart.setOption(optionXyMap01);
	    });
	});
	
	
	function randomNum(minNum, maxNum) {
	    switch (arguments.length) {
	        case 1:
	            return parseInt(Math.random() * minNum + 1, 10);
	            break;
	        case 2:
	            return parseInt(Math.random() * (maxNum - minNum + 1) + minNum, 10);
	            break;
	        default:
	            return 0;
	            break;
	    }
	}
})();

// #page2-box1饼图
(function(){
    var myChart = echarts.init(document.querySelector('#page2-box1'));
    var weekDay = 0;
    var data = [{
        name: '湿度影响',
        value: [1, 2, 5, 7, 6, 7, 1]
    }, {
        name: '山体滑坡',
        value: [3, 4, 5, 8, 2, 9, 10]
    }, {
        name: '泥石流',
        value: [2, 4, 5, 7, 3, 9, 11]
    }]
    
    option = {
        title: {
            // text: 'Snow蛋糕店-本周各类蛋糕销量',
            // subtext: '点击极坐标系下即可与圆环图交互',
            textAlign: 'left'
        },
        tooltip: {
            trigger: 'item',
            padding: 10,
            backgroundColor: '#222',
            borderColor: '#777',
            borderWidth: 1,
            formatter: tooltipFormatter,
    
        },
        angleAxis: {
            type: 'category',
            data: [{
                value: '2015',
                textStyle: {
                    fontSize: 15,
                }
            }, '2016', '2017', '2018', '2019', '2020', '2021'],
            z: 10
        },
        polar: {
            center: ['50%', '50%'],
            radius:90,
        },
        radiusAxis: {},
        series: [{
            type: 'bar',
            data: [
                data["0"].value["0"],
                data["0"].value["1"],
                data["0"].value["2"],
                data["0"].value["3"],
                data["0"].value["4"],
                data["0"].value["5"],
                data["0"].value["6"],
            ],
            coordinateSystem: 'polar',
            name: data["0"].name,
            stack: 'a',
            itemStyle: {
                normal: {
                    borderWidth: 4,
                    borderColor: '#ffffff',
                },
                emphasis: {
                    borderWidth: 0,
                    shadowBlur: 10,
                    shadowOffsetX: 0,
                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                }
            }
        }, {
            type: 'bar',
            data: [
                data["1"].value["0"],
                data["1"].value["1"],
                data["1"].value["2"],
                data["1"].value["3"],
                data["1"].value["4"],
                data["1"].value["5"],
                data["1"].value["6"],
            ],
            coordinateSystem: 'polar',
            name: data["1"].name,
            stack: 'a',
            itemStyle: {
                normal: {
                    borderWidth: 4,
                    borderColor: '#ffffff',
                },
                emphasis: {
                    borderWidth: 0,
                    shadowBlur: 10,
                    shadowOffsetX: 0,
                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                }
            }
        }, {
            type: 'bar',
            data: [
                data["2"].value["0"],
                data["2"].value["1"],
                data["2"].value["2"],
                data["2"].value["3"],
                data["2"].value["4"],
                data["2"].value["5"],
                data["2"].value["6"],
            ],
            coordinateSystem: 'polar',
            name: data["2"].name,
            stack: 'a',
            itemStyle: {
                normal: {
                    borderWidth: 3,
                    borderColor: '#ffffff',
                },
                emphasis: {
                    borderWidth: 3,
                    shadowBlur: 10,
                    shadowOffsetX: 0,
                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                }
            }
        }, {
            name: '灾害影响',
            type: 'pie',
            radius: ['72%', '80%'],
            avoidLabelOverlap: false,
            label: {
                normal: {
                    show: true,
                    position: 'outside',
                    formatter: '{b} : {c} ({d}%)'
    
                },
                emphasis: {
                    show: true,
                    textStyle: {
                        fontSize: '15',
                        fontWeight: 'normal'
                    }
                }
            },
            labelLine: {
                normal: {
                    show: false
                }
            },
            data: [{
                value: data["0"].value["0"],
                name: data["0"].name
            }, {
                value: data["1"].value["0"],
                name: data["1"].name
            }, {
                value: data["2"].value["0"],
                name: data["2"].name
            }],
            legend: {
                show: true,
                orient: 'vertical',
                x: 'right',
                y: 'top',
                data: [data["0"].name, data["1"].name, data["2"].name, ]
            },
            itemStyle: {
                normal: {
                    borderWidth: 3,
                    borderColor: '#ffffff',
                },
                emphasis: {
                    borderWidth: 3,
                    shadowBlur: 10,
                    shadowOffsetX: 0,
                    shadowColor: 'rgba(0, 0, 0, 0.5)'
                }
            }
        }]
    }
    
    function tooltipFormatter(params) {
        var valuesFormatter = [];
        if (params.componentSubType == 'pie') {
            valuesFormatter.push(
                '<div style="border-bottom: 1px solid rgba(255,255,255,.3); font-size: 18px;padding-bottom: 7px;margin-bottom: 7px">' +
                option.angleAxis.data[weekDay].value + '<br>' + '</div>' +
                '<span style="color:' + params.color + '">' + params.name + '</span>: ' + params.value
            );
        } else {
            valuesFormatter.push(
                '<div style="border-bottom: 1px solid rgba(255,255,255,.3); font-size: 18px;padding-bottom: 7px;margin-bottom: 7px">' +
                params.seriesName +
                '</div>' +
                '<span style="color:' + params.color + '">' + params.name + '</span>: ' + params.value + '<br>');
        }
    
        return valuesFormatter;
    }
    myChart.on('click', function(params) {
        if (params.componentSubType != 'pie') {
            weekDay = params.dataIndex;
            option.series[3].data[0].value = data[0].value[weekDay];
            option.series[3].data[1].value = data[1].value[weekDay];
            option.series[3].data[2].value = data[2].value[weekDay];
            var weekDayData = ['2015', '2016', '2017', '2018', '2019', '2020', '2021'];;
            weekDayData[weekDay] = {
                value: weekDayData[weekDay],
                textStyle: {
                    fontSize: 25,
                }
            };
            option.angleAxis.data = weekDayData;
            myChart.setOption(option);
        }
    });
    myChart.setOption(option);
    })();

// page2-box2组合
(function(){
    var myChart = echarts.init(document.querySelector('#page2-box2'));
     // 数据
  var dateBase = new Date();
  var year = dateBase.getFullYear();
  var dottedBase = +dateBase + 1000 * 3600 * 24;
  var weekCategory = [];

  var radarData = [];
  var radarDataAvg = [];
  var maxData = 12000;
  var weekMaxData = [];
  var weekLineData = [];


  // 周数据
  // for (var i = 0; i < 7; i++) {
  //   // 日期
  //   var date = new Date(dottedBase -= 1000 * 3600 * 24);
  //   weekCategory.unshift([
  //     date.getMonth() + 1,
  //     date.getDate()
  //   ].join('/'));

  //   // 折线图数据
  //   weekMaxData.push(maxData);
  //   var distance = Math.round(Math.random() * 11000 + 500);
  //   weekLineData.push(distance);

  //   // 雷达图数据
  //   // 我的指标
  //   var averageSpeed = +(Math.random() * 5 + 3).toFixed(3);
  //   var maxSpeed = averageSpeed + (+(Math.random() * 3).toFixed(2));
  //   var hour = +(distance / 1000 / averageSpeed).toFixed(1);
  //   var radarDayData = [distance, averageSpeed, maxSpeed, hour];
  //   radarData.unshift(radarDayData);

  //   // 平均指标
  //   var distanceAvg = Math.round(Math.random() * 8000 + 4000);
  //   var averageSpeedAvg = +(Math.random() * 4 + 4).toFixed(3);
  //   var maxSpeedAvg = averageSpeedAvg + (+(Math.random() * 2).toFixed(2));
  //   var hourAvg = +(distance / 1000 / averageSpeed).toFixed(1);
  //   var radarDayDataAvg = [distanceAvg, averageSpeedAvg, maxSpeedAvg, hourAvg];
  //   radarDataAvg.unshift(radarDayDataAvg);
  // }
// 月数据
  for (var i = 0; i < 7; i++) {
    // 日期
    var date = new Date(dottedBase -= 1000 * 3600 * 24);
    weekCategory.unshift([
      date.getMonth() + 1,
      date.getDate()
    ].join('/'));

    // 折线图数据
    weekMaxData.push(maxData);
    var distance = Math.round(Math.random() * 11000 + 500);
    weekLineData.push(distance);

    // 雷达图数据
    // 我的指标
    var averageSpeed = +(Math.random() * 5 + 3).toFixed(3);
    var maxSpeed = averageSpeed + (+(Math.random() * 3).toFixed(2));
    var hour = +(distance / 1000 / averageSpeed).toFixed(1);
    var radarDayData = [distance, averageSpeed, maxSpeed, hour];
    radarData.unshift(radarDayData);

    // 平均指标
    var distanceAvg = Math.round(Math.random() * 8000 + 4000);
    var averageSpeedAvg = +(Math.random() * 4 + 4).toFixed(3);
    var maxSpeedAvg = averageSpeedAvg + (+(Math.random() * 2).toFixed(2));
    var hourAvg = +(distance / 1000 / averageSpeed).toFixed(1);
    var radarDayDataAvg = [distanceAvg, averageSpeedAvg, maxSpeedAvg, hourAvg];
    radarDataAvg.unshift(radarDayDataAvg);
  }
  // weekCategory=["6月","7月","8月","9月","10月","11月","12月",]
  
  
  // 颜色设置
  var color = {
    linearYtoG: {
      type: 'linear',
      x: 0,
      y: 0,
      x2: 1,
      y2: 1,
      colorStops: [{
        offset: 0,
        color: '#f5b44d'
      }, {
        offset: 1,
        color: '#28f8de'
      }]
    },
    linearGtoB: {
      type: 'linear',
      x: 0,
      y: 0,
      x2: 1,
      y2: 0,
      colorStops: [{
        offset: 0,
        color: '#43dfa2'
      }, {
        offset: 1,
        color: '#28f8de'
      }]
    },
    linearBtoG: {
      type: 'linear',
      x: 0,
      y: 0,
      x2: 1,
      y2: 0,
      colorStops: [{
        offset: 0,
        color: '#1c98e8'
      }, {
        offset: 1,
        color: '#28f8de'
      }]
    },
    areaBtoG: {
      type: 'linear',
      x: 0,
      y: 0,
      x2: 0,
      y2: 1,
      colorStops: [{
        offset: 0,
        color: 'rgba(35,184,210,.2)'
      }, {
        offset: 1,
        color: 'rgba(35,184,210,0)'
      }]
    }
  };

  var option = {
  
    title: {
      text: '',
      textStyle: {
        color: '#fff',
        fontSize: 32,
        fontWeight: 'normal'
      },
      subtext: year + '/' + weekCategory[6],
      subtextStyle: {
        color: '#fff',
        fontSize: 16,
      },
      top: 50,
      left: 80
    },
    legend: {
      top: 220,
      left: 80,
      orient: 'vertical',
      itemGap: 15,
      itemWidth: 12,
      itemHeight: 12,
      data: ['自然灾害', '灾后修复'],
      textStyle: {
        color: '#fff',
        fontSize: 14,
      },
    },
    tooltip: {
      trigger: 'item'
    },
    radar: {
      center: ['68%', '27%'],
      radius: '40%',
      name: {
        color: '#fff'
      },
      splitNumber: 8,
      axisLine: {
        lineStyle: {
          color: color.linearYtoG,
          opacity: .6
        }
      },
      splitLine: {
        lineStyle: {
          color: color.linearYtoG,
          opacity: .6
        }
      },
      splitArea: {
        areaStyle: {
          color: '#fff',
          opacity: .1,
          shadowBlur: 25,
          shadowColor: '#000',
          shadowOffsetX: 0,
          shadowOffsetY: 5,
        }
      },
      indicator: [{
        name: '灾害预警',
        max: maxData
      }, {
        name: '赈灾救护',
        max: 10
      }, {
        name: '灾后重建',
        max: 12
      }, {
        name: '政策补助',
        max: 3.5
      }]
    },
    grid: {
      left: 90,
      right: 80,
      bottom: 40,
      top: '60%',
    },
    xAxis: {
      type: 'category',
      position: 'bottom',
      axisLine: true,
      axisLabel: {
        color: 'rgba(255,255,255,.8)',
        fontSize: 12
      },
      data: weekCategory,
    },
    yAxis: {
      name: 'km/h',
      nameLocation: 'end',
      nameGap: 24,
      nameTextStyle: {
        color: 'rgba(255,255,255,.5)',
        fontSize: 14
      },
      max: maxData,
      splitNumber: 4,

      axisLine: {
        lineStyle: {
          opacity: 0
        }
      },
      splitLine: {
        show: true,
        lineStyle: {
          color: '#fff',
          opacity: .1
        }
      },
      axisLabel: {
        color: 'rgba(255,255,255,.8)',
        fontSize: 12

      }
    },
    series: [{
      name: '赈灾效果指数',
      type: 'radar',
      symbolSize: 0,
      data: [
      //   {
      //   value: radarDataAvg[6],
      //   name: '平均指标',
      //   itemStyle: {
      //     normal: {
      //       color: '#f8d351',
      //     }
      //   },
      //   lineStyle: {
      //     normal: {
      //       opacity: 0,
      //     }
      //   },
      //   areaStyle: {
      //     normal: {
      //       color: '#f8d351',
      //       shadowBlur: 25,
      //       shadowColor: 'rgba(248,211,81,.3)',
      //       shadowOffsetX: 0,
      //       shadowOffsetY: -10,
      //       opacity: 1
      //     }
      //   },
      // }, 
      {
        value: radarData[6],
        name: '自然与救助',
        itemStyle: {
          normal: {
            color: '#43dfa2',
          }
        },
        lineStyle: {
          normal: {
            opacity: 0,
          }
        },
        //     areaStyle: {
        //   normal: {
        //     color: '#f8d351',
        //     shadowBlur: 25,
        //     shadowColor: 'rgba(248,211,81,.3)',
        //     shadowOffsetX: 0,
        //     shadowOffsetY: -10,
        //     opacity: 1
        //   }
        // },
        areaStyle: {
          normal: {
            color: color.linearGtoB,
            shadowBlur: 15,
            shadowColor: 'rgba(0,0,0,.2)',
            shadowOffsetX: 0,
            shadowOffsetY: 5,
            opacity: .8
          }
        },
      }]
    }, {
      name: '',
      type: 'line',
      smooth: true,
      symbol: 'emptyCircle',
      symbolSize: 8,
      itemStyle: {
        normal: {
          color: '#fff'
        }
      },
      lineStyle: {
        normal: {
          color: color.linearBtoG,
          width: 2
        }
      },
      areaStyle: {
        normal: {
          color: color.areaBtoG,
        }
      },
      data: weekLineData,
      lineSmooth: true,
      markLine: {
        silent: true,
        data: [{
          type: 'average',
          name: '应对指数'
        }],
        precision: 0,
        label: {
          normal: {
            formatter: '应对指数 \n {c}'
          }
        },
        lineStyle: {
          normal: {
            color: 'rgba(248,211,81,.7)'
          }
        }
      },
      tooltip: {
        position: 'top',
        formatter: '{c} m',
        backgroundColor: 'rgba(28,152,232,.2)',
        padding: 6
      }
    }, {
      name: '占位背景',
      type: 'bar',
      itemStyle: {
        normal: {
          show: true,
          color: '#000',
          opacity: 0
        }
      },
      silent: true,
      barWidth: '50%',
      data: weekMaxData,
      animation: false
    }, {
      name: '占位背景',
      type: 'bar',
      itemStyle: {
        normal: {
          show: true,
          color: '#000',
          opacity: .1
        }
      },
      silent: true,
      barWidth: '50%',
      barGap: 0,
      data: weekMaxData,
      animation: false
    }],
  backgroundColor:'#555e53',
  };

// 点击事件
  myChart.on('click', function(params) {
    if (params.componentType === 'series' && params.seriesType === 'line') {

      var dataIndex = params.dataIndex;
      myChart.setOption({
        series: [
        {
      name: '每日跑步指标分布与比较',
      type: 'radar',
      symbolSize: 0,
      data: [
      //   {
      //   name: '平均指标',
      //   value: radarDataAvg[dataIndex],
      //   itemStyle: {
      //     normal: {
      //       color: '#f8d351',
      //     }
      //   },
      //   lineStyle: {
      //     normal: {
      //       opacity: 0,
      //     }
      //   },
      //   areaStyle: {
      //     normal: {
      //       color: '#f8d351',
      //       shadowBlur: 25,
      //       shadowColor: 'rgba(248,211,81,.3)',
      //       shadowOffsetX: 0,
      //       shadowOffsetY: -10,
      //       opacity: 1
      //     }
      //   },
      // },
      {
        name: '我的指标',
        value: radarData[dataIndex],
        itemStyle: {
          normal: {
            color: '#43dfa2',
          }
        },
        lineStyle: {
          normal: {
            opacity: 0,
          }
        },
        areaStyle: {
          normal: {
            color: color.linearGtoB,
            shadowBlur: 15,
            shadowColor: 'rgba(0,0,0,.2)',
            shadowOffsetX: 0,
            shadowOffsetY: 5,
            opacity: .8
          }
        },
      }]
    }]
      })
    }
  });
    myChart.setOption(option);
    
    })();