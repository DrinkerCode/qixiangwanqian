//导入路由文件crateRouter
import {createRouter,createWebHistory} from 'vue-router';
// import LoginVue from '@/pages/Login.vue';
import indexVue from '@/pages/index/index.vue';
import LoginVue from '@/components/Login/Login.vue';
import RegisterVue from '@/components/Register/Register.vue';
import searchSkyVue from '@/components/Base/searchSky/searchSky.vue';
import QxWorkSpaceVue from '@/pages/QxWorkSpace/QxWorkSpace.vue';
import UserVue from '@/pages/User/user.vue';
import displayVue from '@/pages/Display/display.vue';
import displayIndexVue from '@/components/Display/Index/index.vue';
import temperatureVue from '@/components/Display/temperature/temperature.vue';
import DewpointVue from '@/components/Base/Dewpoint/Dewpoint.vue';
import Liquid_Precipitation_One_HourVue from '@/components/Base/Liquid_Precipitation_One_Hour/Liquid_Precipitation_One_Hour.vue';
import Liquid_Precipitation_Six_HourVue from '@/components/Base/Liquid_Precipitation_Six_Hour/Liquid_Precipitation_Six_Hour.vue';
import Observation_StationVue from '@/components/Base/Observation_Station/Observation_Station.vue';
import Sea_Level_PressureVue from '@/components/Base/Sea_Level_Pressure/Sea_Level_Pressure.vue';
import Spatial_TemperatureVue from '@/components/Base/Spatial_Temperature/Spatial_Temperature.vue';
import Station_Id_MappingVue from '@/components/Base/Station_Id_Mapping/Station_Id_Mapping.vue';
import Wind_DirectionVue from '@/components/Base/Wind_Direction/Wind_Direction.vue';
import Wind_SpeedVue from '@/components/Base/Wind_Speed/Wind_Speed.vue';
import ImportDataVue from  '@/pages/import/import.vue'
import ImortDataOfArrayVue from '@/pages/import/importOfArray.vue';
import textVue from '@/pages/import/text.vue';
import BaseNav from '@/components/Base/BaseNav/BaseNav.vue';
import dewpointInformationVue from '@/pages/information/dewpoint.vue'
import seaPressureInformationVue from '@/pages/information/seaPressure.vue';
import cloudInformationVue from '@/pages/information/cloud.vue';
import liqiudPrecipitationInformationVue from '@/pages/information/liqiudPrecipitation.vue';
import temperatureInformationVue from '@/pages/information/temperature.vue';
import winddirectionInformationVue from '@/pages/information/winddirection.vue';
import windspeedInformationVue from '@/pages/information/windspeed.vue';
import dewpointdisplayVue from '@/components/Display/dewpoint/dewpoint.vue';
import LiquidDeposition from '@/components/Display/LiquidDeposition/LiquidDeposition.vue';
import seaPressureVue from '@/components/Display/seaPressure/seaPressure.vue'
import CloudVue from '@/components/Display/cloud/cloud.vue'
import windDirectionVue from '@/components/Display/WindDirection/windDirection.vue';
import WindSpeedVue from '@/components/Display/WindSpeed/WindSpeed.vue';
import PolicyVue from '@/pages/policy/policy.vue';
import communityVue from '@/pages/community/community.vue';
import detailVue from '@/pages/community/detail.vue';
import MyVue from '@/pages/My/My.vue';
import SuperUserVue from '@/pages/SuperUser/SuperUser.vue';
// 创建路由器
//history模式
const router = createRouter({
    history:createWebHistory("/dist"),
    routes:[//路由规则
// 默认路由
        {
            name:'defaultroute',
            path:'/',
            component:indexVue,
        },
// 政策界面路由
        {
            name:'PolicyVue',
            path:'/Policy',
            component:PolicyVue,
        },
// 用户个人编辑界面
        {
            name:'MyVue',
            path:'/My',
            component:MyVue,
        },
// 社区板块路由
        {
            name:'communityVue',
            path:'/community',
            component:communityVue,
        },
// 超级用户管理板块
        {
            name:'SuperUserVue',
            path:'/super',
            component:SuperUserVue,
        },
// 社区详情板块路由
        {
            name:'detailVue',
            // path:'/detail/:id?/:like?/:commentNum?/:content?/:title?/:userName?/:createTime?',
            path:'/detail/:id?',
            component:detailVue,
        },
// 基本导航路由
        {
            name:'BaseNav',
            path:'/BaseNav',
            component:BaseNav,
        },
// 数组导入功能路由
        {
            name:'ImportDataOfArrayVue',
            path:'/ImportDataOfArray',
            component:ImortDataOfArrayVue,
        },
// 测试路由
        {
            name:'textVue',
            path:'/text',
            component:textVue,
            // 第一种写法，将路由收到的所有params参数作为props传给路由组件
            props:true,
        },
// 普通导入路由
        {
            name:'ImportDataVue',
            path:'/import',
            component:ImportDataVue
        },
// 官网首页路由
        {
            name:'indexroute',
            path:'/QX',
            component:indexVue
        },
// 用户板块路由
        {
            name:'userroute',
            path:'/User',
            component:UserVue,
            children:[
                // 登录路由
                {

                    name:'LoginVue',
                    // 提前占位
                    path:'Login',
                    component:LoginVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 注册路由
                {
                    name:'registerVue',
                    // 提前占位
                    path:'register',
                    component:RegisterVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
            ]
        },
    // 气象工作区路由
        {
            name:'QxWorkSpace',
            path:'/QxWorkSpace',
            component:QxWorkSpaceVue,
            children:[
                // 云量覆盖路由
                {
                    name:'Sky_Condition_Code_Detail',
                    // 提前占位
                    path:'Sky_Condition_Code',
                    component:searchSkyVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 露点温度路由
                {
                    name:'Dewpoint',
                    path:'Dewpoint',
                    component:DewpointVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 一小时液体沉积路由
                {
                    name:'Liquid_Precipitation_One_Hour',
                    path:'Liquid_Precipitation_One_Hour',
                    component:Liquid_Precipitation_One_HourVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 六小时液体沉积路由
                {
                    name:'Liquid_Precipitation_Six_Hour',
                    path:'Liquid_Precipitation_Six_Hour',
                    component:Liquid_Precipitation_Six_HourVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 站点路由
                {
                    name:'Observation_Station',
                    path:'Observation_Station',
                    component:Observation_StationVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 海平面气压路由
                {
                    name:'Sea_Level_Pressure',
                    path:'Sea_Level_Pressure',
                    component:Sea_Level_PressureVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 空气温度路由
                {
                    name:'Spatial_Temperature',
                    path:'Spatial_Temperature',
                    component:Spatial_TemperatureVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 站点ID映射路由
                {
                    name:'Station_Id_Mapping',
                    path:'Station_Id_Mapping',
                    component:Station_Id_MappingVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 风向信息路由
                {
                    name:'Wind_Direction',
                    path:'Wind_Direction',
                    component:Wind_DirectionVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 风速信息路由
                {
                    name:'Wind_Speed',
                    path:'Wind_Speed',
                    component:Wind_SpeedVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                }
            ]
        },
        // 展示板块路由
        {
            name:'display',
            path:'/Display',
            component:displayVue,
            children:[
                // 展示首页路由
                {
                    name:'displayIndex',
                    // 提前占位
                    path:'index',
                    component:displayIndexVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 展示温度路由
                {
                    name:'temperature',
                    // 提前占位
                    path:'temperature',
                    component:temperatureVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 展示露点温度路由
                {
                    name:'dewpoint',
                    // 提前占位
                    path:'dewpoint',
                    component:dewpointdisplayVue,
                    // 第一种写法，将路由收到的所有params参数作为props传给路由组件
                    props:true,
                },
                // 降水展示路由
                {
                    name:'LiquidDeposition',
                    path:'LiquidDeposition',
                    component:LiquidDeposition,
                },
                // 海平面压力
                {
                    name:'seaPressureVue',
                    path:'seaPressureVue',
                    component:seaPressureVue
                },
                // 云层展示路由
                {
                    name:'cloud',
                    path:'cloud',
                    component:CloudVue
                },
                {
                    name:'winddirectionVue',
                    path:'winddirectionVue',
                    component:windDirectionVue
                },
                {
                    name:'WindSpeed',
                    path:'WindSpeed',
                    component:WindSpeedVue
                }
            ]
        },
// 首页分块简介路由
        // 露点简介路由
        {
            name:'dewpointInformationVue',
            path:'/dewpointInformation',
            component:dewpointInformationVue
        },
        // 海平面简介路由
        {
            name:'seaPressureInformationVue',
            path:'/seaPressureInformationVue',
            component:seaPressureInformationVue
        },
        {
            name:'cloudVue',
            path:'/cloudVue',
            component:cloudInformationVue
        },
        {
            name:'liqiudPrecipitationInformationVue',
            path:'/liqiudPrecipitationInformationVue',
            component:liqiudPrecipitationInformationVue
        },
        {
            name:'winddirectionInformationVue',
            path:'/winddirectionInformationVue',
            component:winddirectionInformationVue
        },
        {
            name:'windspeedInformationVue',
            path:'/windspeedInformationVue',
            component:windspeedInformationVue
        },
        {
            name:'temperatureInformationVue',
            path:'/temperatureInformationVue',
            component:temperatureInformationVue
        },
    ]

})

export default router;