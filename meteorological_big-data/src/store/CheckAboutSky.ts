// src/store/dateParamsStore.ts
import { defineStore } from 'pinia'
import { ref } from 'vue';
import { format } from 'date-fns';
export const useDateParamsStore = defineStore('dateParams', {
  state: () => ({
    observation_date: ref<Date>(),
    observation_year: ref(''),
    observation_month: ref(''),
    observation_day: ref(''),
    observation_hour: ref(''),
    uid: ref(''),
    district_station: ref(''),
    dewpoint_temperature_left:ref(''),
    dewpoint_temperature_right:ref(''),
    userName: ref(''),
  }),
  actions: {

    // 时间区间查询方法
    setObservationDateRange(dateRange: [Date, Date]) {
      // this.observation_date = dateRange[0].toLocaleDateString();
    },
    // 时间单点查询方法
    setSignalDateRange(selectedDate: Date) {
      if(selectedDate){
        this.observation_date = selectedDate
        this.observation_year = format(selectedDate, 'yyyy');
        this.observation_month = format(selectedDate, 'MM');
        this.observation_day = format(selectedDate, 'dd');
        this.observation_hour = format(selectedDate, 'HH');
      }
      else{
        return
      }
    },
    // 时间年单位单点查询
    setSignalYear(year: string){
      if(year){
        this.observation_year = format(year, 'yyyy');
        this.observation_day='';
      }
      else{
        this.observation_year = '';
        this.observation_day='';
      }
    },
    //时间月 单位点查询
    setSignalMouth(mouth:string){
      if(mouth){
        this.observation_month = format(mouth, 'MM');
      }
      else{
        this.observation_month = '';
        this.observation_day = '';     
       }
    },
    setSignalWorkHour(workHour: string){
      if(workHour){
        this.observation_hour = workHour;
      }
      else{
        this.observation_hour = '';
      }
    },
    setSignalStationNumber(stationNumber: string){
      if(stationNumber){
        this.district_station = stationNumber;
      }
      else{
        this.district_station = '';
      }
    },
    setUid(uid: string){
      if(uid){
        this.uid = uid;
      }
      else{
        this.uid = '';
      }
    },
    setUsername(userName: string){
      if(userName){
        this.userName = userName;
      }
      else{
        this.userName = '';
      }
    },
    setSignalLeftNum(leftNum: string){
      if(leftNum){
        this.dewpoint_temperature_left = leftNum;
      }
      else{
        this.dewpoint_temperature_left = '';
      }
    },
    setSignalRightNum(rightNum: string){
      if(rightNum){
        this.dewpoint_temperature_right = rightNum;
      }
      else{
        this.dewpoint_temperature_right = '';
      }
    },
  },
})