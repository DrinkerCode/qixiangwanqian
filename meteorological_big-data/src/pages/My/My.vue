<template>
    <div id="MyContent">
        <div id="MyContentBox">
            <div id="UserImg" @click="$router.go(-1)">
                <img src="@/assets/img/return.svg" alt="">
            </div>
            <div id="UserName" class="UserLi">
                 <label>昵称:</label><el-input v-model="inputUserName" :disabled=UserStatue style="width: 240px;height: 100%;font-family: '宋体';font-size: 20px; margin-left: 1%;" placeholder="用户名" />
            </div>
            <div id="Name" class="UserLi">
                <label>姓名:</label><el-input v-model="inputName" :disabled=UserStatue style="width: 240px;height: 100%;font-family: '宋体';font-size: 20px; margin-left: 1%;" placeholder="姓名" />
            </div>
            <div id="Userpassword" class="UserLi">
                <label>密码:</label><el-input v-model="inputPassword" type="password" :disabled=UserStatue style="width: 240px;height: 100%;font-family: '宋体';font-size: 20px; margin-left: 1%;" placeholder="密码" />
            </div>
            <div id="UserPhone" class="UserLi">
            <label>电话：</label><el-input v-model="inputPhone" :disabled=UserStatue style="width: 240px;height: 100%;font-family: '宋体';font-size: 20px; margin-left: 1%;" placeholder="手机号" />
            </div>
            <div id="UserEmail" class="UserLi">
                <label>邮箱：</label><el-input v-model="inputUserEmail" :disabled=UserStatue style="width: 240px;height: 100%;font-family: '宋体';font-size: 20px; margin-left: 1%;" placeholder="邮箱" />
            </div>
            <div id="UserAddress" class="UserLi">
                <label>地址:</label><el-input v-model="inputAddress" :disabled=UserStatue style="width: 240px;height: 100%;font-family: '宋体';font-size: 20px; margin-left: 1%;" placeholder="地址" />
            </div>
            <div id="UserBottom" class="UserLi">
                <el-button  type="primary" @click="submitFunction" style="width: 240px;height: 100%;font-family: '宋体';font-size: 20px; margin-left: 1%;"><p>{{  submitName }}</p></el-button>
            </div>

            <div id="CommentBox">
                <el-table
                    :data="tableData"
                    style="width: 100%;height:100%;"
                    :row-key="((row:Tielist) => row.id)"
                    @selection-change="handleSelectionChange"
                >
                    <el-table-column v-if="submitName2!='编辑帖子'" :type="subStatus"/>
                    <el-table-column  prop="id" label="帖子ID" />
                    <el-table-column    prop="title" label="帖子标题" />
                    <el-table-column prop="like" label="点赞数" />
                    <el-table-column prop="commentNum" label="评论数" />
                    <el-table-column prop="createTime" label="创建时间" />
                </el-table>


            </div>
            <el-pagination
                    @size-change="handleSizeChange"
                    @current-change="handleCurrentChange"
                    :page-sizes="[10, 20, 30, 40]"
                    :page-size="pageSize"
                    layout="total, sizes, prev, pager, next, jumper"
                    :total="total"
                    :current-page="page"
                    style="width: 60%; position: relative;left: 55%;top: 78%;"
                    />
            <el-button  type="primary" @click="submitFunction1" style="width: 240px;height: 3rem;font-family: '宋体';position: absolute;font-size: 20px; margin-left: 1%;top: 85%; left:60%"><p>{{  submitName2 }}</p></el-button>

        </div>
    </div>
</template>
<script setup lang="ts">
import axios from 'axios';
import { ElNotification, ElTable } from 'element-plus';
import { id } from 'element-plus/es/locale/index.mjs';
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import { defineComponent } from 'vue';
import { useDateParamsStore } from '@/store/CheckAboutSky';
const dateParamsStore = useDateParamsStore();
const userID=dateParamsStore.uid;
interface Tielist{
    title:string,
    like:number,
    commentNum:number,
    createTime:string,
    id:string
}
const tableData=ref<Tielist[]>([
])


const inputUserName=ref('');
const inputName=ref('');
const inputPhone=ref('');
const inputUserEmail=ref('');
const inputAddress=ref('');
const inputPassword=ref('');
const UserStatue=ref(true);
const submitName=ref('修改')


function handleSizeChange(size: number){
    pageSize.value = size;
    page.value = 1;
    UserLoadTie(page.value, pageSize.value);
}
function handleCurrentChange(page1: number){
    page.value = page1;
    UserLoadTie(page.value, pageSize.value);
}

function submitFunction(){
    
    if(submitName.value=='修改'){
        submitName.value='保存'
        UserStatue.value=false
        
    }else{
        axios.post('http://localhost:8099/Qx/User/updateUser',
    {
        uid:userID,
        username:inputUserName.value,
        name:inputName.value,
        phone:inputPhone.value,
        email:inputUserEmail.value,
        address:inputAddress.value,
        password:REDACTED
    },
    {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }).then(res=>{
        // console.log(res.data)
        submitName.value='修改'
        UserStatue.value=true
    })

    }

}
const selectedRows = ref<Tielist[]>([]);

const idList=ref<string[]>([])

function handleSelectionChange(rows: Tielist[]) {
      selectedRows.value = rows;
      idList.value=selectedRows.value.map(row => row.id);
}


async  function delate(postids:string[]){
    await axios.post('http://localhost:8099/Qx/Post/deletePost',
    {
        postids:postids.join(',')
    },
    {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }
    ).then(res=>{
        // console.log(res.data)
        if(res.data.status==1){

            ElNotification({
                title: '成功',
                message: '删除帖子成功',
                type: 'success'
            })
            UserLoadTie(page.value,pageSize.value);
        }else{
            ElNotification({
                title: '失败',
                message: '删除帖子失败',
                type: 'error'
            })
    }
    })
}


const submitName2=ref('编辑帖子')
const subStatus=ref('selection')
function submitFunction1(){
    if(submitName2.value=='编辑帖子'){
        submitName2.value='保存'
        
    }else{
        // 获取选中的列表项
        console.log(idList.value)
        delate(idList.value)
        
        submitName2.value='编辑帖子'
        
    }

}

const page=ref(1)
const pageSize=ref(10)

const total=ref(0);
async function UserLoadTie(page:number, pageSize:number) {
  await axios.post('http://localhost:8099/Qx/Post/getPostList',
     {
        uid: userID,
        page:page,
        pageSize:pageSize
    },
     {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }
    ).then((res) => {
        console.log(res.data);
        total.value = res.data.totalCount;
        const postData = res.data.result.map((item: any) => {
            if(item.post.isCurrentUserPost==0){
                return {};
            }
                return {
                id: item.post.postid,
                title: item.post.title,
                like: item.post.likecount,
                content: item.post.content,
                commentNum: item.post.commentcount,
                userID: item.post.uid,
                userName: item.username,
                isLike: item.post.islike,
                createTime: item.post.adddate,
                updateTime: item.post.updatedate,
                isCurrentUserPost: item.post.isCurrentUserPost
            }
            
        }
    ).filter((item: { id: null; }) => item.id != null); 
    ;
        tableData.value =postData.map((item:Tielist) => {
            return {
                title: item.title,
                like: item.like,
                commentNum: item.commentNum,
                createTime: item.createTime,
                id: item.id
            };
        });
        console.log(tableData.value)
    }).catch((error) => {
        console.error('Error fetching posts:', error);
    });
}

function getMyData(){
    axios.post('http://localhost:8099/Qx/User/getUserByUid',
    {
        uid:userID
    },
    {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }
).then(res=>{
    // console.log(res.data)
    inputUserName.value=res.data.result.username
    inputName.value=res.data.result.name
    inputPhone.value=res.data.result.phone
    inputUserEmail.value=res.data.result.email
    inputAddress.value=res.data.result.address
    inputPassword.value=res.data.result.password
})
}


onMounted(()=>{
    getMyData()
    UserLoadTie(page.value,pageSize.value);
})
</script>
<style scoped>
#MyContent{
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0%;
    left: 0%;
    background-color: rgb(212, 230, 241);
}
#CommentBox{
    width: 50%;
    height: 55%;
    position: absolute;
    left: 45%;
    top: 20%;
    /* background-color: aqua; */
}
#MyContentBox{
    width: 70%;
    height: 95%;
    background-color: rgb(237, 242, 245);
    position: absolute;
    top: 5%;
    left: 15%;
}
.UserLi{
    width: 50%;
    height: 3rem;
    /* background-color: red; */
    position: absolute;
    left: 0%;
    font-size: 25px;
    font-family: '宋体';
    text-align: center;
}
#UserName{
    top: 20%;
}
#Userpassword{
    top: 30%;
}
#Name{
    top: 40%;
}
#UserPhone{
    top: 50%;
}
#UserEmail{
    top: 60%;
}
#UserAddress{
    top: 70%;
}
#UserBottom{
    top: 80%;
}
#UserImg{
    position: absolute;
    top: 2%;
    left: 3%;
    font-size: 35px;
    font-weight: 600;
}
#UserImg img{
    width: 3rem;
    height: 3rem;
}
#UserImg:hover{
    /* color: rgb(87, 83, 83); */
    cursor: pointer;
}
</style>