<template>
      <div id="title"><img src="@/assets/img/register/register.png"></div>
  <div id="registerForm">

    <form @submit.prevent="handleSubmit">
      <div id="usernameBox" class="inputBox">
        <label for="username">用户账号&nbsp;&nbsp;：</label>
        <input type="text" id="username" v-model="formData.username" required @input="validateUsername" />
        <p class="error-message" v-if="usernameErrorMessage">{{ usernameErrorMessage }}</p>
      </div>
      <div id="passwordBox" class="inputBox">
        <label for="password">用户密码&nbsp;&nbsp;：</label>
        <input type="password" id="password" v-model="formData.password" required @input="validatePassword" />
        <p class="error-message" v-if="passwordErrorMessage">{{ passwordErrorMessage}}</p>
      </div>

      <div id="nameBox" class="inputBox">
        <label for="name">用户姓名&nbsp;&nbsp;：</label>
        <input type="text" id="name" v-model="formData.name" required />
      </div>

      <div id="phoneBox" class="inputBox">
        <label for="phone">用户手机号&nbsp;：</label>
        <input type="text" id="phone" v-model="formData.phone" required  @input="validatePhone"/>
        <p class="error-message" v-if="phoneErrorMessage">{{ phoneErrorMessage }}</p>
      </div>

      <div id="addressBox" class="inputBox">
        <label for="address">用户联系住址：</label>
        <input type="text" id="address" v-model="formData.address" required />
      </div>

      <div id="emailBox" class="inputBox">
        <label for="email">用户邮箱&nbsp;&nbsp;：</label>
        <input type="email" id="email" v-model="formData.email" required @input="validateEmail" />
        <p class="error-message" v-if="emailErrorMessage">{{ emailErrorMessage }}</p>
      </div>

      <div id="submitBox" class="inputBox">
        <button type="submit">注册</button>
      </div>
      <div id="backBox">
        <button type="button" @click="goBack">返回 ></button>
      </div>
    </form>
  </div>
  <div id="TipContent" v-if="tipMessage">
    {{ tipMessage }}
  </div>
</template>

<script setup lang="ts">
import { defineComponent, ref } from 'vue';
import { useRouter } from 'vue-router';
import axios, { AxiosError } from 'axios';
import $ from 'jquery';
function goBack() {
  router.go(-1);
}
interface FormData {
  username: string;
  password: REDACTED
  name: string;
  phone: string;
  address: string;
  email: string;
}

const router = useRouter();
    // const $router = inject('$router');
    const tipMessage = ref('');
    const formData = ref<FormData>({
      username: '',
      password: '',
      name: '',
      phone: '',
      address: '',
      email: ''
    });



    // 错误消息
    const usernameErrorMessage = ref('');
    const passwordErrorMessage = ref('');
    const phoneErrorMessage = ref('');
    const emailErrorMessage = ref('');

    // 用户名正则表达式判断
    function validateUsername(inputEvent:any) {
  const inputUsername = (inputEvent.target as HTMLInputElement).value;
  if (!/^[a-zA-Z]/.test(inputUsername)) {
    usernameErrorMessage.value='用户账号必须以字母开头';
    return;
  }
  // 检查长度
  if (inputUsername.length < 4 || inputUsername.length > 16) {
    usernameErrorMessage.value='用户账号长度必须在4到16个字符之间';
    return;
  }
  const chineseCharPattern = /[\u4e00-\u9fa5]/;
  if (chineseCharPattern.test(inputUsername)) {
    usernameErrorMessage.value='用户账号不能包含中文字符';
    return;
  }

    // 检查是否只包含允许的字符
    const allowedCharsPattern = /^[a-zA-Z0-9_-]*$/;
    if (!allowedCharsPattern.test(inputUsername)) {
      // console.log('用户名只能包含英文字母（区分大小写）、数字、下划线和短横线');
      usernameErrorMessage.value='用户名只能包含英文字母（区分大小写）、数字、下划线和短横线';
      return;
    }

    usernameErrorMessage.value='';
  }

    // 密码正则表达式判断
    function validatePassword(inputPassword: any) {
      const Password = (inputPassword.target as HTMLInputElement).value;
      var pPattern = /^(?![0-9]+$)(?![a-z]+$)(?![A-Z]+$)(?!([^(0-9a-zA-Z)])+$).{6,20}$/;
      if (!pPattern.test(Password)) {
        passwordErrorMessage.value = '密码包含 数字,英文,字符中的两种以上，长度6-20';
        return;
      }
      passwordErrorMessage.value = '';
    }

    // 手机号正则表达式判断
    function validatePhone(inputPhone: any) {
      const phone = (inputPhone.target as HTMLInputElement).value;
      var mPattern = /^(13[0-9]|14[01456879]|15[0-35-9]|16[2567]|17[0-8]|18[0-9]|19[0-35-9])\d{8}$/;
      if (!mPattern.test(phone)) {
        phoneErrorMessage.value = '手机号格式不正确';
        return;
      }
      phoneErrorMessage.value = '';
    }

    // 邮箱正则表达式判断
    function validateEmail(inputEmail: any) {
      const email = (inputEmail.target as HTMLInputElement).value;
      var ePattern = /^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\.[a-zA-Z0-9_-]+)+$/;
      if (!ePattern.test(email)) {
        emailErrorMessage.value = '邮箱格式不正确';
        return;
      }
      emailErrorMessage.value = '';
    }
        // 格式完整性验证
    function validateForm() {
      if(!usernameErrorMessage.value&& !passwordErrorMessage.value&& !phoneErrorMessage.value&& !emailErrorMessage.value){
        return true;
      }
      else
        return false;
    }
    // 表单提交函数
    async function handleSubmit(event: Event) {
      console.log(validateForm());
      if(!validateForm()){
        tipMessage.value='注册失败：保持格式正确';
          $('#TipContent').css('top','0')
          setTimeout(function(){
            $('#TipContent').css('top','-40%')
          },1500)
          return
      }
      console.log(validateForm());
      event.preventDefault();

      // 创建URLSearchParams对象并手动添加表单数据
      const params = new URLSearchParams();
      params.append('username', formData.value.username);
      params.append('password', formData.value.password);
      params.append('name', formData.value.name);
      params.append('phone', formData.value.phone);
      params.append('address', formData.value.address);
      params.append('email', formData.value.email);

      try {
        const response = await axios.post(
          'http://127.0.0.1:8099/Qx/Register/getRegister',
          params.toString(),
          { headers: { 'Content-Type': 'application/x-www-form-urlencoded' } }
        );

        if (response.data.status === 1) {
          // alert('注册成功');
          tipMessage.value='注册成功';
          
          $('#TipContent').css('top','0')
          setTimeout(function(){
            $('#TipContent').css('top','-40%')
            router.push('/User/login');
          },1500)
          // 可以在此处添加其他成功的处理逻辑，如跳转页面等
        } else {
          tipMessage.value='注册失败：' + (response.data.message || '未知错误');
          $('#TipContent').css('top','0')
          setTimeout(function(){
            $('#TipContent').css('top','-40%')
          },1500)

          // alert('注册失败：' + (response.data.message || '未知错误'));
        }

      } catch (error: unknown) {
        if (axios.isAxiosError(error)) {
          const errorMessage = error.response?.data?.message;
          if (errorMessage) {
            tipMessage.value='注册失败：' + errorMessage;
            // alert('注册失败：' + errorMessage);
            $('#TipContent').css('top','0')
          setTimeout(function(){
            $('#TipContent').css('top','-40%');
          },1500)
          } else {
            tipMessage.value='注册失败：网络错误';
            // alert('注册失败：网络错误');
            $('#TipContent').css('top','0')
          setTimeout(function(){
            $('#TipContent').css('top','-40%')
          },1500)
          }
        } else {
          tipMessage.value='注册失败：未知错误';
          // alert('注册失败：未知错误');
          $('#TipContent').css('top','0')
          setTimeout(function(){
            $('#TipContent').css('top','-40%')
          },1500)
        }
      }
    }



</script>

<style scoped>
#title{
  width: 15%;
  height: 25%;
  position: absolute;
  top: -3%;
  left: 40.5%;
  /* background: red; */
}
#title img{
  width: 100%;
  height: 100%;
  
}
#registerForm {
	width: 60%;
	height: 60%;
	/* background-color: rebeccapurple; */
	background: linear-gradient(rgba(255,255,255,1),rgba(255,255,255,0.2));
	position: absolute;
	left: 17.5%;
	top: 20%;
	border-radius: 30px;
  font-size: 20px;
	text-align: center;
	padding-top: 10%;
	padding-left: 20%;
	padding-right: 20%;
	line-height: 400%;
	font-family: '宋体';
  backdrop-filter: blur(6px);
}


#usernameBox {
  top: 10%;
}

#passwordBox {
  top: 20%;
}

#nameBox {
  top: 30%;
}

#phoneBox {
  top: 40%;
}

#addressBox {
  top: 50%;
}

#emailBox {
  top: 60%;
}

#submitBox {
  height: 7%;
  top: 75%;
}
#backBox{
  width: 10%;
  position: absolute;
  top: 90%;
  right: 5%;
}
#backBox button{
  text-align: center;
  font-size: 20px;
  font-family: '宋体';
  background: none;
  border: none;
}
.inputBox {
  width: 80%;
  height: 4%;
  position: absolute;
  left: 10%;
  text-align: center;
}
.inputBox input {
  width: 40%;
  height: 100%;
  text-align: center;
  font-size: 15px;
  font-family: '宋体';
  background: rgb(240, 240, 240);
  border: none;
}
.inputBox button{
  width: 10%;
  height: 100%;
  text-align: center;
  font-size: 25px;
  font-family: '宋体';
  background: none;
  border: none;
  border-bottom: 1px solid rgb(83, 128, 150);
}
.inputBox button:hover{
  cursor: pointer;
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
/* ... 之前的样式 ... */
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