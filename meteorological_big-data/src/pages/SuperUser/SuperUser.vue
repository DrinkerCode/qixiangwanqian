<template>
    <div id="superUser">
       <Snow/>
    <div id="superUserLeft"><RouterLink to="/display/index">< 数据展示</RouterLink></div>
    <div id="superUserRight"><RouterLink to="/BaseNav">信息管理 ></RouterLink></div>
    <div id="superUserTitle">超级用户管理</div>
    <div id="superUserContent">
        <div id="ContentBox">

        </div>
    </div>
    </div>
</template>
<script setup lang="ts">
import Snow from "@/components/Scene/Snow.vue";
import type { TableColumnCtx } from 'element-plus'
import {ref,reactive,onMounted} from 'vue'
import axios from 'axios'
// -查询用户列表参数
interface SuperUserParams {
    page: number;
    pageSize: number;
}
const UserParams = reactive<SuperUserParams>({
    page: 1,
    pageSize: 10
})

function getSuperUserList(){
    axios.post('http://localhost:8099/Qx/User/getUserList',UserParams).then(res=>{
        console.log(res.data);
    })
}

onMounted(()=>{
    console.log("superUser");
    getSuperUserList()
})

</script>
<style scoped>
#superUser {
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    left: 0;
    background-color: #b7dcf0;
    overflow: hidden;
}
#superUserLeft{
    width: 10%;
    height: 5%;
    position: absolute;
    top: 2%;
    left: 2%;
    font-family: '宋体';
    font-weight: 800;
    font-size: 35px;
    /* background-color: rgba(255, 255, 255, 0.663); */
}
#superUserContent{
    width: 70%;
    height: 85%;
    position: absolute;
    top: 10%;
    left: 15%;
    background-color: #8bbcda;
    border-radius: 40px;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.5);
}
#superUserTitle{
    width: 70%;
    height: 10%;
    position: absolute;
    top: 0%;
    left: 15%;
    text-align: center;
    font-size: 40px;
    font-family: '宋体';
    font-weight: 900;
    padding-top: 1%;
}
#ContentBox{
    width: 90%;
    height: 90%;
    position: absolute;
    top: 5%;
    left: 5%;
    background-color: rgb(255, 255, 255);
    box-shadow: 0 0 40px rgba(0, 0, 0, 0.8);
    transition: all 1s linear;
}
#ContentBox:hover{
    width:91%;
    height: 91%;
    top: 4.5%;
    left: 4.5%;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.5);
}
#superUserLeft,#superUserRight:hover{
    cursor: pointer;
}
#superUserRight{
    width: 10%;
    height: 5%;
    position: absolute;
    top: 2%;
    right: 2%;
    font-family: '宋体';
    font-size: 35px;
    font-weight: 800;
    /* background-color: rgba(255, 255, 255, 0.663); */
}
</style>