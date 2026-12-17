<template>
    <div id="communityContent" >
        <!-- <Snow/> -->
        <div id="MiddleContent">
            <div id="ContentNav">
                <div @click="router.replace('/')" class="NavLi">首页</div>
                <RouterLink to="/display/index"><div class="NavLi">数据展示</div></RouterLink>
                <RouterLink to="/policy"><div class="NavLi">政策</div></RouterLink>
                <RouterLink to="/My"><div class="NavLi">我的</div></RouterLink>
                <RouterLink to="/user/login"><div class="NavLi">退出登录</div></RouterLink>
            </div>
            <div id="SerchInput">
                <img src="@/assets/logo.svg" alt="">
                <div id="SerchInputBox">
                    <el-input
                    style="width: 80%;"
                    placeholder="请输入内容"
                    v-model="SerchContext"
                    clearable>
                    </el-input>
                    <el-button style="position: absolute;right: 3%;"type="primary" @click="UserLoadTie()">搜索帖子</el-button>
                </div>
            </div>
            <div id="AIService">
                <p style="width: 40%; font-size: 35px; position: relative; left: 1%; text-align: center; padding-top: 1%;padding-bottom: 1%;">慧语智能</p>
                <div ref="AIServiceBox"  id="AIServiceBox">
                    <div class="PageBottom" style=" height: 2rem; width: 100%; position: relative;"></div>
                    <div class="AIServiceItem" v-for="(item, index) in AIReplyList">
                        {{item}}
                        <div class="PageBottom" style=" height: 2rem; width: 100%; position: relative;"></div>
                    </div>
                </div>
                <el-input
                    style="width: 30%;height: 3rem;position: relative ; top: 2%; left: 1%;"
                    placeholder="请输入内容"
                    v-model="AIchat"
                    clearable>
                    </el-input>
                <el-button  style="width: 9%;  height: 2.8rem; position: absolute;left: 32%; top: 83.8%;"type="primary" @click="GetAI()">询问</el-button>

                <div id="BannerBox">
                    <el-carousel style="width: 100%; position: absolute; top: 0;" trigger="click" height="430px">
                    <el-carousel-item style="width: 100%; height: 100%; position: absolute;top: 0;"  v-for="(item, index) in carouselItems" :key="index">
                    <img style="width: 100%; height: 100%; position: absolute; top: 0;" :src="item.image">
                    </el-carousel-item>
                </el-carousel>
                </div>
            </div>
            <div id="ContentTitle">
                青山社区
            </div>
            <div id="ContentMain">
                <div class="CommunityTieBox"  v-for="(item,index) in TieList">
                <RouterLink :to="{ name: 'detailVue', params: { id: item.id } }">

                <div class="CommunityTie">

                            
                       
                        <div class="TieTitle">{{item.title}}</div>
                        <div class="TieContent">  {{truncatedComment(item.content)}}</div>
                        <div class="TieUser">发布者：{{item.userName}}</div>
                        <!-- <div class="TieTime">发布时间：{{item.createTime.split('T')[0]}}</div> -->
                </div>
                </RouterLink>
                <div class="CommunityTieLike TieSmall" @click="getLike(item.id)">
                <img v-show="item.islike==false" :src=LikeImg alt="">
                <img v-show="item.islike==true" :src=UnlikeImg alt="">
                            {{item.like}}
                </div>
                <div class="CommunityTiecommentNum TieSmall"><img src="@/assets/img/community/comment.svg" alt="">{{item.commentNum}}</div>
                </div>
                <el-pagination
                    @size-change="handleSizeChange"
                    @current-change="handleCurrentChange"
                    :page-sizes="[3, 6, 9, 12]"
                    :page-size="PageSize"
                    layout="total, sizes, prev, pager, next, jumper"
                    :total="total"
                    :current-page="Page"
                    style="width: 60%; position: relative;left: 30%;padding-top: 10%"
                    />
                <div class="PageBottom" style=" height: 10rem; width: 100%; position: relative;"></div>
            </div>
        </div>
        <div id="WriterContent" v-if="displayStatue">
            <div id="WriterTitle">发布</div>
            <div class="WriterClose"  @click="PublishTie">X</div>
            <el-input
            style="width: 50%;height: 5%; position: absolute;left: 25%; top: 20%; font-size: 20px; text-align: center"
            v-model="documentTitle"
            maxlength="30"
            show-word-limit
            clearable
            placeholder="请输入标题"
            />
            
            <el-input
            style="width: 50%;position: absolute;left: 25%; top: 27%; font-size: 20px;text-indent: 2em;"
            v-model="documentContent"
            type="textarea"
            maxlength="1500"
            show-word-limit
            clearable
            resize="none"
            placeholder="请输入内容"
            :rows="15"
      />
        <el-button type="primary" @click="submitTie()"
        style="width: 20%; height: 5%;position: absolute;left: 55%; top: 75%;"
      >发送</el-button>
        </div>
        <div id="WriterBox" @click="PublishTie"><img src="@/assets/img/community/writer.svg" alt=""></div>
    </div>
</template>
<style scoped>
    #communityContent{
        width: 100%;
        height: 100%;
        position: absolute;
        top: 0;
        left: 0;
        background-color: rgb(216, 236, 247);
        overflow: hidden;
        font-family: '宋体';
    }
    .WriterClose{
        width: 2rem;height: 2rem;position: absolute;top: 2rem;right: 4rem;font-family: '微软雅黑'; color: white; font-size: 3rem;
    }
    .WriterClose:hover{
        color: black;
        cursor: pointer;
    }
    .CommunityTieDel{
        width: 3rem;
        height: 3rem;
        position: absolute;
        top: 1%;
        right: 1%;
        z-index: 999;
    }
    .CommunityTieDel:hover{
        cursor: pointer;
    }
    #WriterContent{
        width: 100%;
        height: 100%;
        position: absolute;
        top: 0;
        left: 0;
        background-color: rgba(38, 39, 39, 0.63);
        z-index: 999;
    }
    #WriterTitle{
        width: 100%;
        font-size: 55px;
        color: white;
        font-weight: 800;
        text-align: center;
        position: absolute;
        top: 5%;
    }
    #WriterBox{
        width: 10rem;
        position: absolute;
        z-index: 9;
        top: 70%;
        left: 80%;
        transition: all 0.5s linear;
    }
    #WriterBox img{
        width: 100%;
    }
    #WriterBox:hover{
        width: 11rem;
        left: 79%;
        top: 69%;
        cursor: pointer;
    }
    .DirectBox{
        width: 30%;
        height: 100%;
        background-color: rgb(216, 236, 247);
    }

    #BannerBox{
        width: 50%;
        height: 90%;
        position: absolute;
        top: 5%;
        left: 45%;
        /* background-color: rgb(247, 227, 216); */
    }
    #AIService{
        width: 100%;
        height: 30rem;
        position: relative;
        top: 0%;
        left: 0%;
        background-color: rgb(216, 236, 247);
        /* box-shadow: 0 0 10px rgba(0,0,0,0.5); */
    }
    .AIServiceItem{
        width: 80%;
        font-size: 20px;
        line-height: 200%;
        text-indent: 2em;
        padding-left: 10%;
        padding-right: 10%;
        background-color: white;
        position: relative;
        top: 0;
        left: 10%;
        z-index: 999;
        margin-bottom: 10%;
        border-bottom: 1px solid rgba(0, 0, 0, 0.24);
        /* box-shadow: 0 0 20px rgba(0, 0, 0, 0.308); */
    }
    #AIServiceBox{
        width: 40%;
        height: 20rem;
        position: relative;
        top: 0;
        left: 1%;
        background-color: white ;
        overflow: scroll;
        box-shadow: 0 0 20px rgba(0, 0, 0, 0.308);
    }
    #MiddleContent{
        width: 80%;
        height: 100%;
        position: absolute;
        left: 10%;
        background-color: rgb(244, 249, 252);
        box-shadow: 0 0 10px rgba(0,0,0,0.5);
        overflow: scroll;
    }
    #ContentNav{
        width: 100%;
        height: 2%;
        /* background-color: rebeccapurple; */
        background-color: rgb(228, 238, 243);
        position: relative;
        top: 0;
        left: 0;
    }
    .NavLi{
        height: 100%;
        float: left;
        margin-left: 20px;
        font-size: 15px;
        position: relative;
        left: 78%;
        padding-top: 0.1%;
    }

    #ContentTitle{
        width: 60%;
        height: 5rem;
        position: relative;
        text-align: center;
        font-size: 3rem;
        padding-top: 1%;
        font-weight: 800;
        left: 20%;
        
    }
    .TieUser{
        height: 2rem;
        width: auto;
        position: absolute;
        top: 30%;
        right: 20%;
        font-size: 13px;
        color: rgb(86, 87, 87)
        /* background-color: red */
    }
    .TieTime{
        height: 2rem;
        width: auto;
        position: absolute;
        top: 50%;
        right: 17%;
        font-size: 13px;
        color: rgb(86, 87, 87)
    }
    .CommunityTie{
        width: 100%;
        height: 100%;
        position: absolute;
        /* margin-top: 5rem; */
    }
    .CommunityTieBox{
        width: 80%;
        height: 20rem;
        position: relative;
        /* background-color: rgb(255, 255, 255); */
        top: 5rem;
        left: 10%;
        margin-bottom: 5rem;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.171);
    }
    .CommunityTie:hover{
        background-color: rgba(189, 189, 189, 0.411);
        cursor: pointer;
    }
    .TieContent{
        width: 94%;
        height: 20%;
        position: absolute;
        top:20%;
        left: 6%;
    }
    #SerchInput{
        width: 100%;
        height: 8rem;
        position: relative;
        background-color: rgba(234, 239, 243, 0.562)
        /* box-shadow: 0 0 0px rgba(0,0,0,0.5); */
        /* background-color: royalblue; */
    }
    #SerchInput img{
        height: 100%;
        position: absolute;
        left: 25%;
    }
    .TieTitle{
        font-size: 25px;
        font-family: '宋体';
        float: left;
        font-weight: 600;
        margin-top: 1%;
        padding-left: 10%;
        /* background-color: red; */
    }
    .CommunityTieLike{
        width: 5%;
        height: 6%;
        float: left;
    }
    .TieSmall:hover{
        cursor: pointer;
    }
    .TieSmall{
        position: relative;
        top: 70%;
        left: 71.5%;
        z-index: 999;
    }
    .CommunityTieLike img{
        height: 100%;
        margin-left: 10%;
    }
    .CommunityTiecommentNum{
        width: 5%;
        height: 6%;
        float: left;
    }
    .CommunityTiecommentNum img{
        height: 100%;
        margin-left: 20%;
    }
    #ContentMain{
        width:80%;
        position: relative;
        top: 2%;
        left: 10%;
        box-shadow: 0 0 10px rgba(0, 0, 0, 0.171);
    }
    #SerchInputBox{
        width: 40%;
        height: 40%;
        position: absolute;
        left: 35%;
        top: 30%;
        padding-top: 0.8%;
    }
</style>
<script setup lang="ts">
import { ElLoading } from 'element-plus'
import { onMounted,ref,computed, reactive } from 'vue'
import axios from 'axios'
import { ElNotification } from 'element-plus'
import { useRouter } from 'vue-router'
import {ElMessage} from 'element-plus'
import { useDateParamsStore } from '@/store/CheckAboutSky';
const dateParamsStore = useDateParamsStore();
const userID=dateParamsStore.uid;
const router = useRouter()
const LikeImg=ref("/src/assets/img/community/none.svg")
const UnlikeImg =ref("/src/assets/img/community/love.svg")

let AIServiceBox = ref<HTMLDivElement|null>()

const fullscreenLoading = ref(false)
const openFullScreen2 = () => {
  const loading = ElLoading.service({
    lock: true,
    text: 'Loading',
    background: 'rgba(0, 0, 0, 0.7)',
  })
  setTimeout(() => {
    loading.close()
  }, 2000)
}
// -------------------------------初始化基本条件变量板块----------------------
// -用户ID初始化

// -用户名初始化
// -分页总数
// -当前页面位置
const Page=ref(1);
// -当前分页大小
const PageSize=ref(3);
const total=ref(0);
function handleSizeChange(size: number){
    PageSize.value = size;
    Page.value = 1;
    UserLoadTie(Page.value, PageSize.value);
}
function handleCurrentChange(page: number){
    Page.value = page;
    UserLoadTie(Page.value, PageSize.value);
}

const AIchat=ref('');
interface AIParams {
    Question:string
}

const AIReplyList=ref<string[]>([
    '慧语：'+'欢迎来到青山社区，请尽情探索吧！',
])


//--------------------------------
// 发布帖子功能
const displayStatue = ref<boolean>(false)
const documentTitle = ref<string>('');
const documentContent = ref<string>(''); // 添加文本域的数据绑定
function PublishTie(){
    if(displayStatue.value){
        displayStatue.value=false
    }else{
        displayStatue.value=true
    }
}


async function submitTie(){
    axios.post('http://localhost:8099/Qx/Post/savePosting', 
    {
        uid: userID,
        title:documentTitle.value,
        content:documentContent.value
    },
     {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }
).then(
        (res)=>{
           
            
            displayStatue.value=false
            if(res.data.code=200){
                documentTitle.value=''
                documentContent.value=''
                UserLoadTie(Page.value,PageSize.value)
            ElNotification.success({
            title: '发布成功',
            message: '尊敬的'+dateParamsStore.userName,
            type: 'success',
            showClose: true,
            });
            }
        }
    )
}




// 创建 GetAI 函数
function GetAI() {
    if (AIchat.value === '') {
        ElMessage.error('请输入问题');
        return;
    }
    openFullScreen2()

    // 发送 POST 请求，并将 AIparams 作为请求体传递
    AIReplyList.value.push(dateParamsStore.userName + ": " + AIchat.value);
    axios.post('http://localhost:8099/Qx/Ai/AIService', 
    {
        Question: AIchat.value,
        
    }, 
    {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }

).then((res) => {
        console.log(res);
        AIReplyList.value.push('慧语：' + res.data);
  // 滚动到底部
  if (AIServiceBox.value) {
    
  }
    })
    .catch(error => {
        console.error('Error fetching AI response:', error);
    });
}



// ?-欢迎函数
function  WelCome() {
    ElNotification.success({
          title: '青山社区欢迎您',
          message: '尊敬的'+dateParamsStore.userName,
          showClose: true
 });
}

// ------------------------------------搜索板块--------------------------
const SerchContext = ref('');
// -搜索函数参数类型定义
interface SerchProps {
    page:number
    pageSize:number
    context:string
    userID:string
}
// --------------------------------用户初始加载所有帖子定义---------------------------
// -帖子对象类型定义
interface TieProps {
    id:number
    title:string
    like:number
    content:string
    commentNum:number
    userID:number
    userName:string
    islike:boolean
    createTime:string
    updateTime:string
    isCurrentUserPost:boolean
}
interface ReplayProps {
    id:number
    userID:number
    userName:string
    content:string
    commentNum:number
    ReplaytoID:number
    likes:number
    TieId:number
    islike:boolean
    createTime:string
    updateTime:string
}
// -帖子列表定义
const TieList = ref<TieProps[]>([])
//？- 获取所有帖子函数
function UserLoadTie(page?:number, pageSize?:number) {
    axios.post('http://localhost:8099/Qx/Post/getPostList',
     {
        uid: userID,
        title:SerchContext.value,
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
            console.log(item.post.islike);
            return {
                id: item.post.postid,
                title: item.post.title,
                like: item.post.likecount,
                content: item.post.content,
                commentNum: item.post.commentcount,
                userID: item.post.uid,
                userName: item.username,
                islike: item.post.islike,
                createTime: item.post.adddate,
                updateTime: item.post.updatedate,
                isCurrentUserPost: item.post.isCurrentUserPost
            };
        });
        TieList.value = postData
    }).catch((error) => {
        console.error('Error fetching posts:', error);
    });
}

// ------------------------------点赞功能-----------------
async function getLike(postID:number){
    await axios.post('http://localhost:8099/Qx/PostLike/addLike', 
    {
        uid: userID,
        postid: postID
    }, 
    {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }

).then((res) => {
        
        TieList.value.find(item=>{
            if(item.id==res.data.result.postid){
                item.islike=res.data.result.islike;
                if(item.islike){
                    UserLoadTie()
                }else{
                    UserLoadTie()
                }
            }
        })
        
    });
}


// 挂载生命初始化帖子数据
onMounted(()=>{
    UserLoadTie()
})
// ?- 计算帖子主题内容长度：超出35字省略为...
const truncatedComment = computed(() => (comment: string) => {
  if (comment.length <= 35) {
    return comment;
  } else {
    return `${comment.slice(0, 35)}...`;
  }
});
// >>测试数据
// ？-挂载时触发函数
onMounted(()=>{
    // UserLoadTie();
    WelCome()
})

// -轮播图板块
const carouselItems =ref([
    {
        image:'https://www.cma.gov.cn/2011xwzx/2011xqxxw/2011xtpxw/202404/W020240408657120696905.jpg',
    },
    {
        image:'https://www.cma.gov.cn/2011xwzx/2011xqxxw/2011xtpxw/202404/W020240402527841348712.jpg',
   },
    {
        image:'https://www.cma.gov.cn/2011xwzx/2011xqxxw/2011xtpxw/202404/W020240407416554216307.png',
    },
])

</script>
