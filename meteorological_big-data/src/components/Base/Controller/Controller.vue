<template>
    <div id="FormController">
    <el-container style="width: 100%;height: 100%;border-radius: 40px 0 0 40px; background-color:rgba(237, 250, 253, 0.8);">
      <el-header  style="background-color: #8bbcda; border-radius: 40px 0 0 0; width: 100%; height: 10.3%;"><img id="logo" src="/favicon.ico"></el-header>
      <el-main style="width: 100%;">
        <div id="ControllerNav">
          <el-menu mode="horizontal" style="width: 100%; height: 100%; font-weight: 800;">
            <el-sub-menu index="1">
              <template #title><p style=" color: rgb(83, 128, 150); text-align: center;margin-left: 20%;">文件</p></template>
              <el-sub-menu style=" color: rgb(83, 128, 150); text-align: center;"  index="1-1">
                <template #title><p style=" color: rgb(83, 128, 150);">选择工作区</p></template> 
                <el-menu-item @click="router.push('DewPoint')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-1">露点温度</el-menu-item>
                <el-menu-item  @click="router.push('Liquid_Precipitation_One_Hour')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-2">一小时液体沉积深度</el-menu-item>
                <el-menu-item @click="router.push('Liquid_Precipitation_Six_Hour')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-3">六小时液体沉积深度</el-menu-item>
                <el-menu-item @click="router.push('Observation_Station')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-4">观测站点</el-menu-item>
                <el-menu-item @click="router.push('Sea_Level_Pressure')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-5">海平面气压</el-menu-item>
                <el-menu-item @click="router.push('Sky_Condition_Code')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-6">云量覆盖状况</el-menu-item>
                <el-menu-item @click="router.push('Spatial_Temperature')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-7">空间温度</el-menu-item>
                <el-menu-item @click="router.push('Station_Id_Mapping')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-4">站点对应关系</el-menu-item>
                <el-menu-item @click="router.push('Wind_Direction')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-4">风向</el-menu-item>
                <el-menu-item @click="router.push('Wind_Speed')" style=" color: rgb(83, 128, 150); text-align: center;" index="1-1-4">风速</el-menu-item>

              </el-sub-menu>
              <el-sub-menu style=" color: rgb(83, 128, 150); text-align: center;" index="1-2">
                <template #title><p style=" color: rgb(83, 128, 150);">筛选条件</p></template> 
                <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="1-2-1">时间查询</el-menu-item>
                <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="1-2-2">属性区间查询</el-menu-item>
                <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="1-2-2">站点查询</el-menu-item>
              </el-sub-menu>
              
              <RouterLink to="/ImportDataOfArray"><el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="1-3">导入</el-menu-item></RouterLink> 
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="1-4">导出</el-menu-item>
            </el-sub-menu>
            <el-sub-menu index="2">
              <template #title><p style=" color: rgb(83, 128, 150); text-align: center;margin-left: 20%;">查询</p></template>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="2-1">露点区间查询</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="2-2">观测时间查询</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="2-3">站点查询</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="2-4">更新时间查询</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="2-5">增加时间查询</el-menu-item>
            </el-sub-menu>
            <el-sub-menu index="3">
              <template #title><p style=" color: rgb(83, 128, 150); text-align: center;margin-left: 20%;">操作</p></template>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="3-3">新增</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="3-2">修改</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="3-1">删除</el-menu-item>
            </el-sub-menu>
            <el-sub-menu index="4">
              <template #title><p style=" color: rgb(83, 128, 150); text-align: center;margin-left: 20%;">其他</p></template>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="4-1">图表设置</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="4-2">图表删除</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="4-3">图表样式导入</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="4-4">模型预测</el-menu-item>
              <el-menu-item style=" color: rgb(83, 128, 150); text-align: center;" index="4-5">露点查询API</el-menu-item>
            </el-sub-menu>
          </el-menu>

        </div>
        <div id="ControllerContent">
          <div id="checkFrameTitle">条件查询</div>
          <el-date-picker
          v-model="Currentyear"
          style="width: 25%; position: absolute;top: 20%; left: 23%;"
          type="year"
          @change="handleYearChange"
          placeholder="年">
          </el-date-picker>

          <el-date-picker
          v-model="CurrentMouth"
          style="width: 25%; position: absolute;top: 20%; left: 53%;"
          type="month"
          format="MM"
          @change="handleMouthChange"
          placeholder="月">
        </el-date-picker>

        <div id="WorkHour">
          <p>观测时长:</p>
        <el-input
          placeholder="站点观测时长"
          @change="handleWorkHourChange"
          style="width: 35%; position: absolute; top: 30%; left: 43%; text-align: center; "
          v-model="workhour"
          clearable>
        </el-input>
        </div>
        <div id="StationSelect">
        <p>站点查询:</p>
          <el-input
            placeholder="请输入站点号"
            @change="handStationChange"
            style="width: 35%; position: absolute; top: 40%; left: 43%; text-align: center; "
            v-model="StationNumber"
            clearable>
          </el-input>
        </div>
          <div id="TotalDataSelect">
        <el-date-picker
            @change="handleRangeChange"
            style="width: 100%; position: absolute;bottom: 0;"
            v-model="dateRange"
            type="datetimerange"
            range-separator="至"
            start-placeholder="开始日期"
            end-placeholder="结束日期">
        </el-date-picker>
           </div>

          <div id="DataAndTimeSelect">
          <el-date-picker
            style="width: 100%;"
            @change="handleSingleDateChange"
            v-model="singleDate"
            type="datetime"
            placeholder="选择日期时间">
          </el-date-picker>
          </div>

          <div id="LeftRightSelect">
            <el-input
            placeholder="最小值"
            @change="handLeftNumChange"
            style="width: 17.5%; position: absolute; top: 50%; left: 23%; text-align: center; "
            v-model="LeftNumber"
            clearable>
          </el-input>
          <p id="LTOR">>>>>>>></p>
          <el-input
            placeholder="最大值"
            @change="handRightNumChange"
            style="width: 17.5%; position: absolute; top: 50%; left: 61%; text-align: center; "
            v-model="RightNumber"
            clearable>
          </el-input>
          </div>
        </div>
      </el-main>
    </el-container>
  </div>
</template>

<style scoped>

  #LTOR{
    position: absolute;
    top: 51%;
    left: 43%;
  } 
  #WorkHour p{
    position: absolute;
    top: 31%;
    left: 24%;
    font-family: '宋体';
    font-weight: 500;
    font-size: 16px;
  }
  #StationSelect p{
    position: absolute;
    top: 41%;
    left: 24%;
    font-family: '宋体';
    font-weight: 500;
    font-size: 16px;
  }
  #DataAndTimeSelect{
    width: 54%;
    position: absolute;
    left: 23%;
    top: 10%;
  }
  #checkFrameTitle{
    width: 100%;
    position: absolute;
    top: 4%;
    text-align: center;
  }
    #TotalDataSelect{
      width: 100%;
      /* background-color: red; */
    }
    #TotalDataSelect p{
      position: absolute;
      top: 2%;
      left:16%;
    }
    #logo{
          width: 2.5rem;
          height: 2.5rem;
          position: absolute;
          top: 2%;
    }
    #FormController{
        width: 30%;
        height: 100%;
        position: absolute;
        left: 0;
    }
    #ControllerNav p{
      font-weight: 800;

    }
    #ControllerNav{
    width: 120%;
    height: 7%;
    position: relative;
    top: -4%;
    left: -10%;
    background-color:rgba(237, 250, 253, 1);
  }
  #ControllerContent{
    width: 100%;
    height: 73%;
    /* background-color: red; */
    position: absolute;
    top: 14.8%;
    left: 0;
    font-size: 18px;
    font-family: '宋体';
  }

</style>

<script setup lang="ts">
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { useDateParamsStore } from '@/store/CheckAboutSky';

const router = useRouter();
const dateParamsStore = useDateParamsStore();

// 时间查询区间
const dateRange = ref<Date[]>([]);
const singleDate = ref('');
const Currentyear = ref('');
const CurrentMouth= ref('');
const workhour=ref('');

//站点单点查询
const StationNumber = ref('');

// 数值区间查询参数
const LeftNumber = ref('');
const RightNumber = ref('');

// 处理时间范围变化
function handleRangeChange([startDate, endDate]: Date[]) {
}


//处理站点查询变化
function handStationChange(StationNumber: string) {
  dateParamsStore.setSignalStationNumber(StationNumber);
  // console.log(StationNumber);
}
// 处理单个时间点变化
function handleSingleDateChange(selectedDate: Date) {
  dateParamsStore.setSignalDateRange(selectedDate);
  Currentyear.value = (selectedDate.getFullYear()).toString();
  CurrentMouth.value = (selectedDate.getMonth()+1).toString();
  workhour.value=(selectedDate.getHours()).toString();
  console.log(workhour.value);
}

// 处理月时间变化
function handleMouthChange(month: string){
  dateParamsStore.setSignalMouth(month);
  singleDate.value = '';
}

// 处理年时间的变化
function handleYearChange(year: string) {
  dateParamsStore.setSignalYear(year);
  singleDate.value = '';
}

//处理观测时长
function handleWorkHourChange(workhour: string){
  dateParamsStore.setSignalWorkHour(workhour);
  singleDate.value = '';
}


// 处理左区间查询
function handLeftNumChange(LeftNumber: string) {
  dateParamsStore.setSignalLeftNum(LeftNumber);
}
// 处理右区间查询
function handRightNumChange(RightNumber: string) {
  dateParamsStore.setSignalRightNum(RightNumber);
}
</script>