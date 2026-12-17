<template>
    <div id="SkyConditionContent">
      <BaseController></BaseController>
      <div id="skyCodeTable">
        <div id="SkyCodeTitle">云量覆盖状况
            <span>Dewpoint</span>
        </div>
        <div id="SkyCodeBox" v-if="pagedData.length>0">
        <div class="DataBox" v-for="Skycode in pagedData" :key="Skycode.sky_condition_code" >
          <transition name="el-zoom-in-center">
          <div class="DataBoxWrapper" @click="toggleDetails(Skycode)" >
            <div class="DataBoxFront DataBoxPage" v-show="!Skycode.showDetails">
              <!-- 前面的内容 -->
              <div class="DataIndex SkyCodeMessage">天气覆盖代码号：{{ Skycode.sky_condition_code }}</div>
              <div class="DatadistrictStation SkyCodeMessage">发布站点：{{ Skycode.district_station }}</div>
              <div class="DataImage SkyCodeMessage">
                <img src="@/assets/img/skyCode/yun.png">
              </div>
              <div class="DataTime SkyCodeMessage">{{ Skycode.updatedate }}</div>
            </div>
            <div class="DataBoxBack DataBoxPage" v-show="Skycode.showDetails">
              <!-- 后面的内容 -->
              <div class="DataDetail SkyCodeMessage">
                {{ Skycode.sky_condition_code_detail }}
              </div>
            </div>

          </div>
        </transition>
        </div>
        </div>
        <div v-else class="no-data-message">表单暂无数据:请联系超级管理员或检查服务器连接<br>
          <span>Form is currently empty: Please contact the super administrator or check the server connection.</span></div>
        <el-pagination
                        :small="true"
                        @size-change="handleSizeChange"
                        @current-change="handleCurrentChange"
                        :page-sizes="[4, 8, 12, 16, 50,100,total]"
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
              padding-right: 4%;"/>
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
    #SkyCodeBox{
      width: 100%;
      height: 90%;
      position: absolute;
      /* background-color: saddlebrown; */
      overflow: scroll;
    }
    #SkyCodeTitle{
            width: 100%;
            height: 8%;
            color: white;
            padding-left: 20%;
            /* text-align: center; */
            font-size: 25px;
            font-family: '宋体';
            padding-top: 2%;
            top: 0%;
            font-weight: 800;
    }

#SkyCodeTitle span{
        display: block;
        font-size: 15px;
         font-family:'Times New Roman', Times, serif;
         font-style: italic;
         padding-left: 7%;
         
    }
#SkyConditionContent{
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
#skyCodeForm{
  width: 30%;
  height: 100%;
  position: absolute;
  left: 0;
  border-right: 1px solid rgb(202, 198, 198);
  /* background-color: antiquewhite; */
}
#skyCodeTable{
  width: 70%;
  height: 100%;
  position: absolute;
  right: 0;
  /* overflow: scroll; */
  /* margin-top: 1%; */

  /* background-color: antiquewhite; */
}
.DataBox{
  width: 12rem;
  height: 14rem;
  position: relative;
  float: left;
  top: 4%;
  margin-left: 3.8%;
  margin-top: 2%;
  margin-bottom: 9%;
  /* margin-bottom: 8%; */
  border-radius: 20px;
  background-color: #8bbcdaa2;
  text-align: center;
  font-family: '宋体';
  color: rgb(83, 128, 150);
  box-shadow: 2px 2px 2px 2px rgba(0, 0, 0, .5);
}
.SkyCodeMessage{
  margin-top: 10%;
}
.DataTime{
  width: 100%;
  position:absolute;
  bottom: 5%;
  font-size: 12px;
}
.DataImage img{
  width: 50%;
  position: absolute;
  top: 40%;
  left: 25%;
}
.DataBoxPage{
  width: 100%;
  height: 100%;
  position: absolute;
  left: 0;
  top:0;
  transition: opacity 1 1s linear;
}
.no-data-message{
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
.DataDetail{
  width: 100%;
  margin-top: 45%;
}
.no-data-message span{
  font-size: 15px;
  font-family:'Times New Roman', Times, serif;
}
#SkyCodeBox{
  width: 100%;
  position: absolute;
  top: 10.3%;
  height: 77.8%;
  background-color: rgba(255, 255, 255, 0.747);
}
</style>
<script setup lang="ts">
import BaseController from '../Controller/Controller.vue';
import { reactive, ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import axios, { AxiosError } from 'axios';
import { ElTable, ElTableColumn, ElPagination } from 'element-plus';

function handleSizeChange(size: number): void {
  pageSize.value = size;
  currentPage.value = 1;
  fetchData(currentPage.value, pageSize.value);
}

function handleCurrentChange(page: number): void {
  currentPage.value = page;
  fetchData(currentPage.value, pageSize.value);
}

function toggleDetails(skycode: SkyConditionCode) {
  skycode.showDetails = !skycode.showDetails;
}

interface SkyConditionCode{
 adddate: string;
 updatedate: string;
 observation_data: string;
 observation_year: string;
  observation_month: string;
  observation_day: string;
  observation_hour: string;
  sky_condition_code_left:string;
  sky_condition_code_right: string;
  sky_condition_code: string;
  district_station: string;
  sky_condition_code_detail: string;
  showDetails:boolean;
}
import { useDateParamsStore } from '@/store/CheckAboutSky';
// 初始化分页参数
const pageSize = ref(10);
const currentPage = ref(1);
const total = ref(0);
const pagedData = ref<SkyConditionCode[]>([]);
const Currentobservation_date=ref('')
const Currentobservation_year=ref('')
const Currentobservation_mounth=ref('')
const Currentobservation_day=ref('')
const Currentobservation_hour=ref('')
const sky_condition_code_left =ref('')
const sky_condition_code_right =ref('')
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
  dewpoint_temperature_left: sky_condition_code_left.value,
  dewpoint_temperature_right: sky_condition_code_right.value,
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
  fetchData(currentPage.value, pageSize.value);
  buttonLoding.value=false
}



const loading = ref(false);
// 匹配数据并填充详细信息
// 然后在MapperData函数内使用Map查询
//初始化数据
async function fetchData(page =currentPage.value, size = pageSize.value) {
      loading.value = true;
      params.page = page;
      params.pageSize = size;
      try {
        // 获取代码对象总列
         await axios.post('http://127.0.0.1:8099/Qx/Sky_Condition_Code/getSky_Condition_CodeList',params,{ headers: { 'Content-Type': 'application/x-www-form-urlencoded' } }).then((result1)=>{
          if(result1.status==0){
            // console.log(result1.data.result);
            console.log("获取代码对象总列失败")
            return
          }
          console.log("获取代码对象总列成功")
          // console.log(result1.data)
          pagedData.value = result1.data.result as SkyConditionCode[];
          total.value =result1.data.totalCount; 
        })
      } catch (error) {
        console.error('初始化数据失败:', error);
      } finally {
        loading.value = false;
      }
      return {
        pagedData,
    };
  }
fetchData();

</script>

