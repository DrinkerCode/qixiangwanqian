<template>
 
    <div id="Station_IdContent">
        <BaseController></BaseController>
    <div id="Station_IdFormBox" >
            <div id="Station_IdForm" v-if="pagedData.length > 0">
                <div id="Station_IdFormTitle">站点关系对应
                         <span>Station-Id-Mapping</span>
                 </div>
                <el-table stripe :header-cell-style="{ height:'10%',background:'white',color:'rgb(83, 128, 150)',fontFamily:'宋体'}"  :data="pagedData" style="width: 100%; height: 77.8%; top: 10.3%; position: absolute; overflow: scroll; ">
                    <el-table-column prop="station_name" label="站点名字" />
                    <el-table-column prop="lon" label="经度" />
                    <el-table-column prop="lat" label="纬度" />
                    <el-table-column prop="starttime" label="开始时间" />
                    <el-table-column prop="endtime" label="结束时间" />
                    <el-table-column prop="WBAN" label="WBAN" />
                    <el-table-column prop="CTRY" label="CTRY" />
                    <el-table-column prop="ICAO" label="ICAO" />
                    <el-table-column prop="elev" label="elev" />
                    <el-table-column prop="district_station" label="地区/站点" />
                </el-table>
                <el-pagination
                        @size-change="handleSizeChange"
                        @current-change="handleCurrentChange"
                        :page-sizes="[6, 12, 18, 24, total]"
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
    #Station_IdContent{
        width: 100%;
        height: 100%;
        position: absolute;
        background-image: url('@/assets/img/skyCode/DewPoint/back.png');
        background-size: cover;
        backdrop-filter: blur(10px);
        border-radius: 20px;
        box-shadow: 10px 10px 10px 10px rgba(0, 0, 0, .5);
        z-index: -1;
    }
    #FormController{
        width: 30%;
        height: 100%;
        position: absolute;
        left: 0;
        /* border-right: 1px solid rgb(202, 198, 198); */
        /* background-color: antiquewhite; */
    }
    #Station_IdFormTitle{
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
    #Station_IdFormTitle span{
        display: block;
        font-size: 15px;
         font-family:'Times New Roman', Times, serif;
         font-style: italic;
         padding-left: 2%;
    }
    #Station_IdFormBox{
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
<script setup lang="ts">
import BaseController from '../Controller/Controller.vue';
import { ref, reactive, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import axios, { AxiosError } from 'axios';
const router = useRouter();
// page, pageSize, district_station, WBAN,
//                 station_name, CTRY, ICAO, lat_left, lat_right, lon_left, lon_right, elev_left, elev_right,
//                 starttime_left, starttime_right, endtime_left, endtime_right
interface Station_Id_Mapping{
    lat:string,
    lon:string,
    elev:string,
    starttime:string,
    district_station: string,
    WBAN: string,
    station_name: string,
    CTRY: string,
    ICAO: string,
    lat_left: string,
    lat_right: string,
    lon_left: string,
    lon_right: string,
    elev_left: string,
    elev_right: string,
    starttime_left: string,
    starttime_right: string,
    endtime_left: string,
}
import { useDateParamsStore } from '@/store/CheckAboutSky';
// 初始化分页参数
const pageSize = ref(10);
const currentPage = ref(1);
const total = ref(0);
const pagedData = ref<Station_Id_Mapping[]>([]);
const Currentobservation_date=ref('')
const Currentobservation_year=ref('')
const Currentobservation_mounth=ref('')
const Currentobservation_day=ref('')
const Currentobservation_hour=ref('')
const starttime_left =ref('')
const starttime_right =ref('')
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
  dewpoint_temperature_left: starttime_left.value,
  dewpoint_temperature_right: starttime_right.value,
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
  console.log(dateParamsStore.district_station);
}
function queryData(){
  buttonLoding.value=true
  paramsChange()
  getStation_Id_MappingList(currentPage.value, pageSize.value);
  buttonLoding.value=false
}

function getStation_Id_MappingList(page =currentPage.value, size = pageSize.value){
    params.page = page;
    params.pageSize = size;
    axios.post('http://localhost:8099/Qx/Station_Id_Mapping/getStation_Id_MappingList',params, { headers: { 'Content-Type': 'application/x-www-form-urlencoded' } })
        .then((response) => {
            pagedData.value = response.data.result as Station_Id_Mapping[];
        total.value =response.data.totalCount;
        })
        .catch((error) => {
            console.log(error);
    });
}
function handleSizeChange(size: number): void {
  pageSize.value = size;
  currentPage.value = 1;
  getStation_Id_MappingList(currentPage.value, pageSize.value);
}

function handleCurrentChange(page: number): void {
  currentPage.value = page;
  getStation_Id_MappingList(currentPage.value, pageSize.value);
}
onMounted(() => {
    getStation_Id_MappingList();
})
</script>