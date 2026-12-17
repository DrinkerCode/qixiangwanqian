<script>
import axios from 'axios';

export default {
  data() {
    return {
      username: '',
      password: '',
      // 如果有记住密码功能，可以增加一个变量来记录状态
      rememberPwd: false,
      // 假设有验证码相关字段（根据实际情况调整）
      captcha: ''
    };
  },
  
  methods: {
    async handleSubmit() {
      this.login();
    },

    async login() {
      const loginData = {
        username: this.username,
        password: REDACTED
        // 根据实际需求添加其他字段，例如记住密码状态、验证码等
        rememberPwd: this.rememberPwd,
        captcha: this.captcha
      };

      try {
        const response = await axios.post('/userLogin', loginData);
        
        if (response.data.status === 0) { 
          console.error('登录失败：', response.data.msg);
        } else {
          console.log('登录成功');
          // 处理登录成功的逻辑，如存储token、跳转页面等
        //   this.$router.push('/home'); // 例如跳转至首页
        }
      } catch (error) {
        console.error('登录时发生错误：', error);
      }
    }
  },
};
</script>
<template>
	<div id="WhiteTo"></div>
		<div id="dengruMain">
		<div class="water-drop">
			<div id="login-Title">气象万千</div>
			<div id="login-form">
				<form>
					<div id="usernameBox" class="form-input">
						<label><img src="../src/assets/img/dengru/云.png"/></label>
						<input type="text" name="username" value="账号/手机号"/>
					</div>
					<div id="passwordBox" class="form-input">
						<label><img src="../src/assets/img/dengru/太阳.png"/></label>
						<input type="password" name="password"/>
						<p>密码</p>
					</div>
					<div id="RemenberPwdBox" class="form-input">
						<input type="checkbox" name="RemenberPwd"/>
						<p>记住密码</p>
					</div>
					<div id="ForgetPwdBox" class="form-input">
						<label><img src="../src/assets/img/dengru/雷电.png"/></label>
						<a href="#">忘记密码</a>
					</div>
					<div id="CodeBox"></div>
					<div id="SubmitBox" class="form-input">
                        <input @click.prevent="handleSubmit" id="SubmitBt" type="button" value="提交"/>
					</div>
					<div id="RigisterBox" class="form-input">
						<a href="#">注册账户</a>
					</div>
					<div id="XCXBox" class="form-input">
						<label><img src="../src/assets/img/dengru/小程序二维码.jpg"/></label>
					</div>
				</form>
			</div>
		</div>
</div>


</template>
<style scoped>
.water-drop {
	background-color: rgb(255,255,255,0.2);
	backdrop-filter: blur(10px);
	  position: relative;
	  width: 900px;
	  height: 900px;
	  left: 510px;
	  top: 90px;
	  box-shadow: inset 10px 10px 10px rgba(107, 107, 107, .02),
	    10px 10px 10px rgba(0, 0, 0, .02),
	    10px 10px 10px rgba(0, 0, 0, .02),
	    inset 10px 10px 10px rgba(0, 0, 0, .02);
	  align-items: center;
	  transition: border-radius ease-in-out .5s;
}
.water-drop{
  border-radius: 50% 30% 40% 30% / 30% 40% 30% 50%;
}
.water-drop:hover {
  border-radius: 50%;
}
#dengruMain{
	width: 100%;
	height: 100%;
	position: absolute;
	top: 0%;
}
#login-Title{
	font-family: '宋体';
	font-size: 30px;
	position: relative;
	top: 10%;
}
#login-form{
	width: 70%;
	height: 60%;
	position: absolute;
	left: 15%;
	top: 20%;
	/* background-color: rebeccapurple; */
}
#login-form form{
	width: 100%;
	height: 100%;
	position: absolute;
}
.form-input{
	width: 80%;
	height: 8%;
	position: absolute;
	top: 2%;
	left: 10%;
	/* background-color: red; */
	font-size: 18px;
}
.form-input label{
	width: 28px;
	height: 28px;
	position: absolute;
	left: 12%;
	/* background-color: rebeccapurple; */
}
#passwordBox p{
	width: 60%;
	height: 60%;
	position: absolute;
	top: 0;
	left: 20%;
	font-size: 15px;
	padding: 1%;
	text-align: center;
	font-family: '宋体';
	/* background-color: rebeccapurple; */
	
}
#passwordBox span:hover{
	cursor: text;
}
.form-input label img{
	width: 100%;
	
}
.form-input input{
	width: 60%;
	height: 60%;
	position: relative;

	background:none;
	border: 1px dashed rgb(39, 39, 39);
	font-size: 15px;
	text-align: center;
	font-family: '宋体';
}

input[type="password"]:focus,input[type="text"]:focus {
  outline: none;
}
#passwordBox{
	
	top: 15%;
}
#RemenberPwdBox{
	width: 30%;
	top: 55%;
	/* background-color: rebeccapurple; */
}
#RemenberPwdBox input{
	width: 100%;
	position: absolute;
	left: -10%;
}
#RemenberPwdBox p{
	position: absolute;
	padding-top: 1%;
	left: 50%;
}
#ForgetPwdBox{
	width: 30%;
	top: 55%;
	/* background-color: rebeccapurple; */
	position: absolute;
	left: 53%;
}
#CodeBox{
	width: 80%;
	height: 20%;
	border: 1px dashed rgb(39, 39, 39);
	position: absolute;
	left: 10%;
	top: 30%;
}
#SubmitBox{
	top: 70%;
	height: 12%;
}
#SubmitBox input{
	border-radius: 20px;
}
#SubmitBox input:hover{
	background-color:rgba(234, 234, 234,0.8) ;
}
#RigisterBox{
	width: 20%;
	height: 5%;
	/* background-color: rebeccapurple; */
	position: absolute;
	top: 90%;
	left: -5%;
}
#XCXBox{
	width: 20%;
	height: 5%;
	/* background-color: rebeccapurple; */
	position: absolute;
	top: 90%;
	left: 85%;
}
</style>
