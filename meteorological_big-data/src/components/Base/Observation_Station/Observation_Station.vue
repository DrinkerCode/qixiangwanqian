<template>
        <div id="ObservationContent">
            <BaseController></BaseController>
        <div id="ObservationBox" >
                <div id="ObservationForm" v-if="pagedData.length > 0">
            <div id="ObservationFormTitle">观测点
                    <span>Observation-Station</span>
            </div>
                    <el-table stripe :header-cell-style="{ height:'10%',background:'white',color:'rgb(83, 128, 150)',fontFamily:'宋体'}" :data="pagedData" style="width: 100%; height: 77.8%; position: absolute; top: 10.3%;background-color: white;">
                        <el-table-column prop="province" label="省份" />
                        <el-table-column prop="lon" label="经度" />
                        <el-table-column prop="lat" label="纬度" />
                        <el-table-column prop="station_name" label="地区/站点" />
                        <el-table-column prop="pressure_sensor_sea_level" label="海平面气压" />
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
#ObservationContent{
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
    #ObservationFormTitle{
        width: 100%;
        height: 8%;
        color: white;
        padding-left: 24%;
        font-size: 25px;
        font-family: '宋体';
        padding-top: 2%;
        top: 0%;
        font-weight: 800;
    }
    #ObservationFormTitle span{
        display: block;
        font-size: 15px;
         font-family:'Times New Roman', Times, serif;
         font-style: italic;
         position: absolute;
         left: 21.5%;
    }
    #FormController{
        width: 30%;
        height: 100%;
        position: absolute;
        left: 0;
    }
    #ObservationBox{
        width: 70%;
        height: 100%;
        position: absolute;
        right: 0;
        overflow: scroll;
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
<script lang="ts" setup>
import BaseController from '../Controller/Controller.vue';
import { ref, reactive, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import axios, { AxiosError } from 'axios';
import { ElTable, ElTableColumn, ElPagination } from 'element-plus';
const router = useRouter();
interface Station{
    lat:string,
    lon:string,
    observation_site_elevation:string,
    pressure_sensor_sea_level:string,
    province: string,
    station_name: string,
    lat_left: number,
    lat_right: number,
    lon_left: number,
    lon_right: number,
    pressure_sensor_sea_level_left: number,
    pressure_sensor_sea_level_right: number,
    observation_site_elevation_left: number,
    observation_site_elevation_right: number
}
import { useDateParamsStore } from '@/store/CheckAboutSky';
// 初始化分页参数
const pageSize = ref(10);
const currentPage = ref(1);
const total = ref(0);
const pagedData = ref<Station[]>([]);
const Currentobservation_date=ref('')
const Currentobservation_year=ref('')
const Currentobservation_mounth=ref('')
const Currentobservation_day=ref('')
const Currentobservation_hour=ref('')
const pressure_sensor_sea_level_left =ref('')
const pressure_sensor_sea_level_right =ref('')
const observation_site_elevation_left=ref('')
const observation_site_elevation_right=ref('')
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
  pressure_sensor_sea_level_left: pressure_sensor_sea_level_left.value,
  pressure_sensor_sea_level_right: pressure_sensor_sea_level_right.value,
  district_station: Currentdistrict_station.value
});

// 参数更新
function paramsChange() {
  params.observation_year = dateParamsStore.observation_year;
  params.observation_month = dateParamsStore.observation_month;
  params.observation_day = dateParamsStore.observation_day;
  params.observation_hour = dateParamsStore.observation_hour;
  params.district_station = dateParamsStore.district_station;
//   params.pressure_sensor_sea_level_left = dateParamsStore.dewpoint_temperature_left;
//   params.pressure_sensor_sea_level_right = dateParamsStore.dewpoint_temperature_right;
  console.log(dateParamsStore.district_station);
}
function queryData(){
  buttonLoding.value=true
  paramsChange()
  getStation(currentPage.value, pageSize.value);
  buttonLoding.value=false
}
function getStation(page =currentPage.value, size = pageSize.value){
    params.page = page;
    params.pageSize = size;
    axios.post('http://localhost:8099/Qx/Observation_Station/getObservation_StationList', params, { headers: { 'Content-Type': 'application/x-www-form-urlencoded' } })
        .then((response) => {
            pagedData.value = response.data.result as Station[];
            total.value =response.data.totalCount;  // 使用实际返回的数据长度作为总记录数
            // console.log(response.data.result);
        })
        .catch((error) => {
            console.log(error);
    });
}

function handleSizeChange(size: number): void {
  pageSize.value = size;
  currentPage.value = 1;
  getStation(currentPage.value, pageSize.value);
}

function handleCurrentChange(page: number): void {
  currentPage.value = page;
  getStation(currentPage.value, pageSize.value);
}
onMounted(() => {
    getStation();
})
</script>