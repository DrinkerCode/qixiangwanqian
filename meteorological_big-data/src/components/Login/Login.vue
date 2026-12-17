<template>
  <div id="LoginTitle"><img src="@/assets/img/login/denglu.png" /></div>
    <div id="loginForm" v-if="!SlideVerifyBoxState">
    <form>
      <div id="usernameBox" class="inputBox">
        <label><img id="usernameIcon" src="@/assets/img/login/taiyang.png"></label>
        <input type="text" v-model="loginForm.userName" id="username" placeholder="请输入用户名/账号/手机号"/>
        <p class="error-message" ></p>
      </div>
      <div id="passwordBox" class="inputBox">
        <label><img id="passwordIcon" src="@/assets/img/login/diyunliang.png"></label>
        <input type="password" v-model="loginForm.passWord" id="password" placeholder="请输入密码"/>
        <p class="error-message" ></p>
      </div>
      <div id="loginBox" class="inputBox">
        <button id="loginBtn" @click="login">登录</button>
      </div>
      <div id="RegisterBox" class="inputBox">
        <button id="registerBtn" @click="goRegister">< 注册</button>
      </div>
      <div id="returnBox" class="inputBox">
        <button id="returnBtn" @click="goBack">首页 ></button>
      </div>
    </form>
    </div>
</template>
<script lang="ts" setup>
import sliderVerify from '@/components/SlideVerify/SlideVerify.vue';
import { ref, reactive, computed, onMounted,onUnmounted } from 'vue';
import { useRouter } from 'vue-router';
import axios, { AxiosError } from 'axios';
import gsap from 'gsap';
import { event } from 'jquery';
import {ElMessage} from 'element-plus';
import { useDateParamsStore } from '@/store/CheckAboutSky';
const dateParamsStore = useDateParamsStore();
onMounted(()=>{
  gsap.ticker.remove(gsap.updateRoot);
})
const SlideVerifyBoxState = ref(false);
const router = useRouter();
const loginForm = reactive({
  userName: '',
  passWord: '',
});
function goBack() {
  router.push('../');
}
const isShowSliderVerify = ref(false);
const loading = ref(false);


function login(event: Event) {
  event.preventDefault();
  // console.log(loginForm);
  // router.push('../BaseNav');

  // router.push('../display/index');
axios.post('http://localhost:8099/Qx/Login/userLogin',{
      username:loginForm.userName,
      password:REDACTED
  },{
    headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
  }
).then((res)=>{
    console.log(res.data);
    if(res.data.result==1){
      dateParamsStore.setUid(res.data.result1.uid);
      dateParamsStore.setUsername(res.data.result1.name);
      console.log(dateParamsStore.uid,dateParamsStore.userName);
      router.push('../display/index');
    }
    else{
      dateParamsStore.setUid(res.data.result1.uid);
      dateParamsStore.setUsername(res.data.result1.name);
      console.log(dateParamsStore.uid,dateParamsStore.userName);
      router.push('../BaseNav');
    }
    
  }).catch((err)=>{
    // console.log(err.response.data.message);
    ElMessage.error(err.response.data.message);
  })
  } 

//跳转到注册界面
function goRegister(event: Event) {
  event.preventDefault();
  router.push('/User/register');
}

</script>


<style scoped>
#LoginTitle{
  width: 20%;
  height: 25%;
  position: absolute;
  top: -3%;
  left: 37.5%;
}
#LoginTitle img{
  width: 100%;
  height: 100%;
  position: absolute;
  left: 0%;
  top: 0;
}
#loginForm {
    width: 60%;
    height: 60%;
    background: linear-gradient(rgba(255,255,255,1),rgba(255,255,255,0.2));
    position: absolute;
    left: 17.5%;
    top: 20%;
    border-radius: 30px;
    font-size: 20px;
    font-family: '宋体';
    backdrop-filter: blur(10px);
}
#sliderBox{
    width: 60%;
    height: 60%;
    background: linear-gradient(rgba(255,255,255,1),rgba(255,255,255,0.2));
    position: absolute;
    left: 17.5%;
    top: 20%;
    border-radius: 30px;
    font-size: 20px;
    font-family: '宋体';
    backdrop-filter: blur(6px);
}
form{
  width: 100%;
  height: 100%;
  position: absolute;
  top: 0%;
  left: 0%;
}
.inputBox {
  width: 40%;
  height: 5%;
  position: absolute;
  top: 10%;
  left: 30%;
  border-bottom: 1px solid rgb(83, 128, 150);
}
#returnBox{
  top: 95%;
  left: 85%;
  border: none;
}
#returnBox button{
  border: none;
}
.inputBox input {
  width: 92%;
  height: 100%;
  text-align: center;
  font-size: 15px;
  font-family: '宋体';
  background: rgb(240, 240, 240);
  border: none;
  border-radius: 0;
  position: absolute;
  right: 0;
}
.inputBox button{
  width: 40%;
  height: 100%;
  text-align: center;
  font-size: 20px;
  font-family: '宋体';
  background: none;
  border: none;
  border-radius: 0px;
  border-bottom: 1px solid rgb(83, 128, 150);
}
.inputBox button:hover{
  cursor: pointer;
}
.inputBox label img{
  height: 100%;
}
#usernameBox{
  top: 35%;
}
#passwordBox{
  top: 55%;
}
#captchaBox{
  width: 40%;
  height: 60%;
  left: 35%;
  top: 40%;
  border: none;
}
#loginBox{
  text-align: center;
  /* background-color: rebeccapurple; */
  top: 80%;
  border: none;
}
#RegisterBox{
  top: 95%;
  left: 2%;
  border: none;
}
#RegisterBox button{
  border: none;
}
#TipContent{
  width: 30%;
  height: 20%;
  position: absolute;
  left: 35%;
  top: 0%;
  background:linear-gradient(to bottom,rgba(255,255,255,0.9)80%,rgba(255,255,255,0));
  backdrop-filter: blur(6px);
  transition: all 1s ease-in-out;
  text-align: center;
  font-size: 20px;
  padding-top: 4%;
}
.error-message {
  color: red;
  font-size: 14px;
  width: 80%;
  height: 4%;
  position: absolute;
  top: 100%;
  text-align: center;
  left: 18%;
  /* background-color: rebeccapurple; */
}
</style>
