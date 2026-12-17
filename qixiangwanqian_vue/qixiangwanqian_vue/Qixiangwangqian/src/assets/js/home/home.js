
// home.js
// home.js
import * as $ from 'jquery';
export default function init(){
	$(document).ready(function(){
		//轮播函数
		const video = document.getElementById("backvideo");
	
		// 监听视频的timeupdate事件
		video.addEventListener("timeupdate", function() {
			if (video.currentTime >= 0) {
				// console.log(video.currentTime)  
				$('#backimg1').attr('src','/src/assets/img/home/视频页-云量.png')
			}
			if (video.currentTime >= 21) {
				// console.log(video.currentTime)  
				// video.removeEventListener("timeupdate", arguments.callee);
				$('#backimg1').attr('src','/src/assets/img/home/视频页-气温.png')
			}
			if (video.currentTime >= 83) {
				// console.log(video.currentTime)  
				// video.removeEventListener("timeupdate", arguments.callee);
				$('#backimg1').attr('src','/src/assets/img/home/视频页-降水.png')
			}
			
		});
		$('#QW').click(function(){
			video.currentTime=21;
		})
		$('#YL').click(function(){
			video.currentTime=0;
		})
		$('#JS').click(function(){
			video.currentTime=83;
		})
	//整屏滚动函数
	// 获取body元素
		// 获取body元素
		const body = document.querySelector('.page');
	
		// 添加滚轮事件监听器
		body.addEventListener("wheel", handleWheel);
	
		function handleWheel(event) {
			event.preventDefault();
			// 滚轮向上滚动时输出1
			if (event.deltaY < 0) {
				window.scrollTo(0, 0);
			}
			// 滚轮向下滚动时输出-1
			else if (event.deltaY > 0) {
				 window.scrollTo(0, document.body.scrollHeight);
			}
		}
		//拉开海报页面
		$('#Daohang-title').click(function(){
			$('#Daohang').css('left','0');
		})
		// 关闭海报界面
		$('#nav-li4').click(function(){
			$('#Daohang').css('left','91.5%');
		}
		)
		//海报切换，导航变色
		const container = document.querySelector('.paper-content');
		container.addEventListener("wheel", handleWheel1);
		function handleWheel1(event) {
			// 阻止浏览器的默认行为
			// event.preventDefault();
		
			// 检查滚动位置
			if (container.scrollTop > 540) {
					$('#Daohang-Nav').attr('src','/src/assets/img/home/气候组菜单栏-气温.png')
			}
			if (container.scrollTop < 540) {
						$('#Daohang-Nav').attr('src','/src/assets/img/home/气候组菜单栏.png')
			}
			if (container.scrollTop >1620) {
						$('#Daohang-Nav').attr('src','/src/assets/img/home/气候组菜单栏-云量.png')
			}
			if (container.scrollTop >2700) {
						$('#Daohang-Nav').attr('src','/src/assets/img/home/气候组菜单栏-降水.png')
			}
			if (container.scrollTop >3780) {
						$('#Daohang-Nav').attr('src','/src/assets/img/home/视频页-措施.png')
			}
		}
		
		//悬浮按钮,海报变动
		$('#nav-li1').mouseenter(function(){
			container.scrollTo(0, 0);
			$('#Daohang-Nav').attr('src','/src/assets/img/home/气候组菜单栏.png')
		})
		$('#nav-li2').mouseenter(function(){
			container.scrollTo(0, 1080);
			$('#Daohang-Nav').attr('src','/src/assets/img/home/气候组菜单栏-气温.png')
		})
		$('#nav-li3').mouseenter(function(){
			container.scrollTo(0, 2160);
			$('#Daohang-Nav').attr('src','/src/assets/img/home/气候组菜单栏-云量.png')
		})
		$('#nav-li5').mouseenter(function(){
			container.scrollTo(0, 3240);
			$('#Daohang-Nav').attr('src','/src/assets/img/home/气候组菜单栏-降水.png')
		})
		$('#nav-li6').mouseenter(function(){
			container.scrollTo(0, 4320);
			$('#Daohang-Nav').attr('src','/src/assets/img/home/视频页-措施.png')
		})
		
		//海报地图调用
		var traffic = new AMap.TileLayer({
			'getTileUrl': function (x, y, z) {
				var a = 'https://tm.amap.com/trafficengine/mapabc/traffictile?v=1.0&t=1&zoom=' + (17 - z) + '&x=' + x + '&y=' + y;
				return a;
			},
			'zooms': [6, 20],
			'zIndex': 4
		});
		
		var map1 = new AMap.Map('Map', {
			layers: [new AMap.TileLayer.Satellite()],
			zoom:0
		});
		//天气预报API
		var map = new AMap.Map('predict', {
			resizeEnable: true,
			// center: [116.486409,39.921489],
			zoom: 12
		});
		AMap.plugin('AMap.Weather', function() {
			var weather = new AMap.Weather();
			//查询实时天气信息, 查询的城市到行政级别的城市，如朝阳区、杭州市
			// 查询实时天气信息
			weather.getLive(map.getAdcode(), function(err, data) {
				if (!err) {
					var str = [];
					str.push('<h4 >实时天气' + '</h4><hr>');
					str.push('<p>城市/区：' + data.city + '</p>');
					str.push('<p>天气：' + data.weather + '</p>');
					str.push('<p>温度：' + data.temperature + '℃</p>');
					str.push('<p>风向：' + data.windDirection + '</p>');
					str.push('<p>风力：' + data.windPower + ' 级</p>');
					str.push('<p>空气湿度：' + data.humidity + '</p>');
					str.push('<p>发布时间：' + data.reportTime + '</p>');
		
					// 将实时天气信息添加到forecast2元素中
					document.getElementById('forecast').innerHTML =
						'<div class="info" style="position:inherit;margin-bottom:0;">' + str.join('') +
						'</div><div class="sharp"></div>';
				}
			});
		
			//未来4天天气预报
				weather.getForecast(map.getAdcode(), function(err, data) {
				if (err) {
					return;
				}
				var str = [];
				for (var i = 0, dayWeather; i < data.forecasts.length; i++) {
					dayWeather = data.forecasts[i];
					str.push(dayWeather.date + ' <span class="weather">' + dayWeather.dayWeather +
						'</span> ' + dayWeather.nightTemp + '~' + dayWeather.dayTemp + '℃');
				}
				document.getElementById('forecast2').innerHTML = str.join('<br>');
			});
		});
	});
  }