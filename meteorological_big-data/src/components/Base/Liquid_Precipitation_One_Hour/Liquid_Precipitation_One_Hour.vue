<template>
    <div id="liqiuOneContent">
        <BaseController></BaseController>
        <div id="liqiuOneFormBox" >    
                <div id="liqiuOneForm" v-if="pagedData.length > 0">
                    <div id="liqiuOneFormTitle">一小时持续时间内液体沉淀深度尺寸
                         <span>Liquid sedimentation depth dimension - one-hour duration</span>
                    </div>
                    <el-table stripe :header-cell-style="{ height:'10%',background:'white',color:'rgb(83, 128, 150)',fontFamily:'宋体'}"  :data="pagedData" style="width: 100%; height: 77.8%; position: absolute;top: 10.3%; background:white; overflow: scroll;font-family: '宋体';">
                        <el-table-column prop="observation_date" label="观测时间" />
                        <el-table-column prop="observation_year" label="观测年份" />
                        <el-table-column prop="observation_month" label="观测月份" />
                        <el-table-column prop="liquid_precipitation_one_hour" label="液体沉淀深度" />
                        <el-table-column prop="adddate" label="增加时间" />
                        <el-table-column prop="updatedate" label="更新时间" />
                        <el-table-column prop="district_station" label="地区/站点" />
                    </el-table>
                    <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          :current-page="currentPage"
          style=" width: 50%;
           height: 12.3%;
            position: absolute;
             right: 30%; 
             bottom:0%; 
             font-family: '宋体';
             z-index: 999;
             font-weight: 800; 
             color: white; 
             background-color: rgb(137, 183, 206);
             padding-left: 2%;
              padding-right: 4%;"
        />
                </div>
                <div id="NullData" v-else>表单暂无数据:请联系超级管理员或检查服务器连接<br>
                    <span>Form is currently empty: Please contact the super administrator or check the server connection.</span></div>
                  </div>  
                  <div id="Deleteframe">

</div>
<div id="Buttonframe">
<el-button type="primary" @click="queryData" :loading="buttonLoding" style="width: 40%; height: 45%; background-color: white; font-family: '宋体'; color: black;font-weight: 500; position: absolute; bottom: 25%; left: 30%; z-index: 9;" round>查询</el-button>
</div>
        </div>
</template>
<style scoped>
    #Buttonframe{
        width: 30%;
        height: 12%;
        position: absolute;
        border-radius: 0 0 0 40px;
        bottom: 0;
        /* background-color: red; */
        background-color: rgb(137, 183, 206);
    }
    #Deleteframe{
      width: 35%;
      height: 12.3%;
      position: absolute;
      right: 35%;
      /* left: 20%; */
      bottom:0%;
      background-color: rgb(137, 183, 206);
    }
    #liqiuOneContent{
        width: 100%;
        height: 100%;
        position: absolute;
        background-image: url('@/assets/img/skyCode/DewPoint/back.png');
        background-size: cover;
        backdrop-filter: blur(10px);
        border-radius: 40px;
        box-shadow: 10px 10px 10px 10px rgba(0, 0, 0, .5);
        /* z-index: -1; */

    }
    
    #liqiuOneFormTitle{
        width: 100%;
        height: 8%;
        color: white;
        padding-left: 13%;
        font-size: 25px;
        font-family: '宋体';
        padding-top: 2%;
        top: 0%;
        font-weight: 800;
    }
    #FormController{
        width: 30%;
        height: 100%;
        position: absolute;
        left: 0;
        /* border-right: 1px solid rgb(202, 198, 198); */
        /* background-color: antiquewhite; */
    }

    #liqiuOneFormTitle span{
        display: block;
        font-size: 15px;
         font-family:'Times New Roman', Times, serif;
         font-style: italic;
         padding-left: 3%;
    }
    #liqiuOneFormBox{
        width: 70%;
        height: 100%;
        position: absolute;
        right: 0;
        /* z-index: -1; */
        /* overflow: scroll; */
    }
    #NullData{
        width: 100%;
        height: 100%;
        color: rgb(83, 128, 150);
        /* background-color: rebeccapurple; */
        position: absolute;
        top: 0;
        left: 0;
        font-size: 20px;
        padding-top: 38%;
        text-align: center;
        line-height: 150%;
        font-family: '宋体';
    }
    #NullData span{
        font-size: 15px;
         font-family:'Times New Roman', Times, serif;
    }
</style>
<script setup lang="ts">
import BaseController from '../Controller/Controller.vue';
import { ref, reactive, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import axios, { AxiosError } from 'axios';
const router = useRouter();


interface liquidPrecipitationOneHour {
    adddate:string,
    updatedate:string,
    ytcdxdcconehourid:string
    liquid_precipitation_one_hour:string
    observation_date: string;
    observation_year: number;
    observation_month: number;
    observation_day: number;
    observation_hour: number;
    liquid_precipitation_one_hour_left: number;
    liquid_precipitation_one_hour_right: number;
    district_station: string;
}

import { useDateParamsStore } from '@/store/CheckAboutSky';
// 初始化分页参数
const pageSize = ref(10);
const currentPage = ref(1);
const total = ref(0);
const pagedData = ref<liquidPrecipitationOneHour[]>([]);
const Currentobservation_date=ref('')
const Currentobservation_year=ref('')
const Currentobservation_mounth=ref('')
const Currentobservation_day=ref('')
const Currentobservation_hour=ref('')
const liquid_precipitation_one_hour_left =ref('')
const liquid_precipitation_one_hour_right =ref('')
const Currentdistrict_station =ref('')
const dateParamsStore = useDateParamsStore();
const buttonLoding = ref(false);
//初始化页面参数
const params = reactive({
  page: currentPage.value,
  pageSize: pageSize.value,
  observation_date: Currentobservation_date.value,
  observation_year: Currentobservation_year.value,
  observation_month: Currentobservation_mounth.value,
  observation_day: Currentobservation_day.value,
  observation_hour: Currentobservation_hour.value,
  liquid_precipitation_one_hour_left: liquid_precipitation_one_hour_left.value,
  liquid_precipitation_one_hour_right: liquid_precipitation_one_hour_right.value,
  district_station: Currentdistrict_station.value
});

// 参数更新
function paramsChange() {
  params.observation_year = dateParamsStore.observation_year;
  params.observation_month = dateParamsStore.observation_month;
  params.observation_day = dateParamsStore.observation_day;
  params.observation_hour = dateParamsStore.observation_hour;
  params.district_station = dateParamsStore.district_station;
//   params.dewpoint_temperature_left = dateParamsStore.dewpoint_temperature_left;
//   params.dewpoint_temperature_right = dateParamsStore.dewpoint_temperature_right;
//   console.log(dateParamsStore.district_station);
}

function queryData(){
  buttonLoding.value=true
  paramsChange()
  getLiquidPrecipitationOneHourData (currentPage.value, pageSize.value);
  buttonLoding.value=false
}

function getLiquidPrecipitationOneHourData (page =currentPage.value, size = pageSize.value){
    params.page = page;
    params.pageSize = size;
    console.log(params);
    axios.post('http://localhost:8099/Qx/Liquid_Precipitation_One_Hour/getLiquid_Precipitation_One_HourList', params, { headers: { 'Content-Type': 'application/x-www-form-urlencoded' } })
        .then((response) => {
            pagedData.value = response.data.result as liquidPrecipitationOneHour[];
            total.value =response.data.totalCount;
            console.log(response.data.result);
        })
        .catch((error) => {
            console.log(error);
    });
}

function handleSizeChange(size: number): void {
  pageSize.value = size;
  currentPage.value = 1;
  getLiquidPrecipitationOneHourData (currentPage.value, pageSize.value);
}

function handleCurrentChange(page: number): void {
  currentPage.value = page;
  getLiquidPrecipitationOneHourData (currentPage.value, pageSize.value);
}

onMounted(() => {
    getLiquidPrecipitationOneHourData();
});
</script>