<template>
    <div id="DetailContent">
        <!-- <Snow/> -->
        <div id="MiddleContent">
            <div id="ContentNav">
                <RouterLink to="/"><div class="NavLi">首页</div></RouterLink>
                <RouterLink to="/display/index"><div class="NavLi">数据展示</div></RouterLink>
                <RouterLink to="/policy"><div class="NavLi">政策</div></RouterLink>
                <RouterLink to="/My"><div class="NavLi">我的</div></RouterLink>
                <RouterLink to="/user/login"><div class="NavLi">退出登录</div></RouterLink>
            </div>
            <div id="TieTitleMain">
                <div id="TieNavBox" @click="$router.go(-1);"><</div>
                {{ TieMain?.title }}
                <div id="SubTitle">{{ TieMain?.userName }}
                     <span style="font-family: 'Times New Roman', Times, serif;">{{ TieMain?.adddate.split('T')[0] +" "+ TieMain?.adddate.split('T')[1]}}</span>
                    </div>
            </div>
            <div id="TieMain">
                    <div id="TieContent" >{{ TieMain?.content }}</div>
                    <div id="TieFooter">
                        <img  @click="getLike(TieMain?.id)" v-show="TieMain?.isLike==false" src="@/assets/img/community/none.svg" alt="">
                        <img  @click="getLike(TieMain?.id)"  v-show="TieMain?.isLike==true" src="@/assets/img/community/love.svg" alt="">
                        {{ TieMain?.likecount}}
                        <img src="@/assets/img/community/comment.svg" alt="">{{ TieMain?.commentcount}}
                    </div>
                    <div class="PageBottom" style=" height: 3rem; width: 100%; position: relative;"></div>
            </div>
            <div id="TieComment">
                <div id="TieCommentInput">
                    <el-input
                        v-model="textarea"
                        maxlength="500"
                        clearable=true
                        style="width: 80%;text-align: justify;position: relative; left: 0%; text-decoration: 150%; font-family: '宋体';float: left"
                        placeholder="文明学术交流，青山一道同风雨"
                        show-word-limit
                        type="textarea"
                        :rows="15"
                        resize="none"
                    />
                    <div id="editorComment">
                        <img src="@/assets/img/community/paper.png" alt="" style="width: 100%; height: 85%; position: absolute; top: 0; left: 0;">
                        <el-button @click="addcoment" type="primary" style="width: 100%;height: 15%;position: absolute; bottom: 0; left: 0;">回复评论</el-button>
                    </div>
                </div>
            </div>

            <div id="comment-list">
                <div class="comment-item" v-for="(item, index) in ReplayList" :key="index">
                    <!-- 显示评论内容 -->
                    <div id="comment-contentBox">
                    <p class="comment-content">{{ item.content }}</p>
                    <br>
                    <span class="comment-name">回复者：{{ item.username }}</span>
                    <br>
                    <!-- <span class="comment-time">{{ item.updatedate.split('T')[0] +" "+ item.updatedate.split('T')[1] }}</span> -->
                    <div class="TieFooter" >
                        <img  @click="commentLike(item.cid)"v-show="item.islike==0" src="@/assets/img/community/none.svg" alt="">
                        <img  @click="commentLike(item.cid)" v-show="item.islike==1" src="@/assets/img/community/love.svg" alt="">
                        {{item?.commentlikecount}}
                        <img @click="getReplayBox(item.cid)"  src="@/assets/img/community/comment.svg" alt="">
                    </div>
                    </div>
                    <!-- 循环渲染每条评论的子回复 -->
                    <template v-if="item.children && item.children.length > 0">
                        <div v-for="(reply, replyIndex) in item.children" :key="replyIndex">
                            <div class="comment-replies">
                                <p class="comment-content"><strong>{{ reply.username }}:</strong></p>
                                <p class="comment-content">{{ reply.content }}</p>
                                <!-- <span class="comment-time">{{ reply.updatedate.split('T')[0] +" "+ reply.updatedate.split('T')[1]}}</span> -->
                                <div class="TieFooter">
                                    <img  @click="commentLike(reply.cid)"v-show="reply.islike==0" src="@/assets/img/community/none.svg" alt="">
                                    <img  @click="commentLike(reply.cid)" v-show="reply.islike==1" src="@/assets/img/community/love.svg" alt="">
                                    {{reply?.commentlikecount}}
                                    <img @click="getReplayBox(reply.cid)"  src="@/assets/img/community/comment.svg" alt="">
                                     
                                </div>
                            </div>
                            <recursivecomment :getReplayList :commentLike :getReplayBox :replies="reply.children"></recursivecomment>
                        </div>
                    </template>

                    <!-- 分隔符 -->
                    <div class="PageBottom" style="height: 2rem; width: 100%; position: relative;"></div>
                </div>

                <!-- 页面底部 -->
                <div class="PageBottom" style="height: 5rem; width: 100%; position: relative;"></div>
            </div>
            <div class="PageBottom" style=" height: 8rem; width: 100%; position: relative;"></div>
            </div>
    </div>
    <div id="ReplayBox" v-if="ReplayBoxShow">
        <div class="WriterClose"  @click="getReplayBox()">X</div>
            <el-input
                v-model="textarea1"
                maxlength="500"
                clearable=true
                style="width: 60%;text-align: justify;position: absolute; bottom: 10%; left: 20%; text-decoration: 150%; font-family: '宋体';float: left"
                placeholder="文明学术交流，青山一道同风雨"
                show-word-limit
                type="textarea"
                :rows="8"
                resize="none"
            />
            <el-button type="primary" @click="getCommentto()"
                style="width: 20%; height: 5%;position: absolute;left: 60%; top: 92%;"
        >发送</el-button>
    </div>
</template>
<script setup lang="ts">
import Snow from '@/components/Scene/Snow.vue';
import axios from 'axios';
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import recursivecomment from '@/pages/community/recursive-comment.vue';
const route = useRoute();
import { useDateParamsStore } from '@/store/CheckAboutSky';
const dateParamsStore = useDateParamsStore();
import { ElMessage } from 'element-plus';
const userID=dateParamsStore.uid;
// 定义基本读取位置
const baseUrl = 'http://localhost:8099/';
onMounted(() => {
    getReplayList();

});

const ReplayBoxShow=ref(false);
const currentcid =ref(0);
async function getReplayBox(cid?:number){
    if(ReplayBoxShow.value==false){
        ReplayBoxShow.value=true;
        if(cid!=undefined){
            currentcid.value=cid;
        }
    }
    else{
        ReplayBoxShow.value=false;
    }
   
}

const textarea1 = ref('');

async function getCommentto(){
   await axios.post(baseUrl+'Qx/Comment/addComment', 
   {
        uid: userID,
        postid: route.params.id,
        content: textarea1.value,
        parentcommentid:currentcid.value
    },
    {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }
).then(res => {
        ReplayList.value = res.data.data;
        if(res.data.status == 1){
            textarea1.value="";
            ReplayBoxShow.value=false;
            getReplayList();
        }
        else{
            ElMessage.error("评论失败");
            getReplayList();
        }
    }).catch(err => {
        console.log(err);
   })
}

// 定义回复类型
interface ReplayProps {
    cid: number;
    uid: number;
    username: string;
    content: string;
    parentcommentid: number;
    commentlikecount: number;
    postid: number;
    islike: number;
    updatedate: string;
    children: ReplayProps[];
}

// 定义帖子类型
interface TieProps {
    id: number;
    userID: number;
    userName: string;
    title: string;
    likecount: number;
    content: string;
    commentcount: number;
    isLike: boolean;
    adddate: string;
    updateTime: string;
}

const TieList = ref<TieProps>()

// 帖子文本域内容字符
const textarea = ref('');

const TieMain = ref<TieProps>();

// 评论列表
let ReplayList = ref<ReplayProps[]>([]);

// 获取评论列表
function getReplayList() {
    axios.post("http://localhost:8099/Qx/Post/getPostDetail", {
        postid: route.params.id,
        uid: userID
    }, {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }).then(res => {
        console.log(res.data);
        // 处理评论列表数据
        const postData: TieProps = {
        id: res.data.result[0].postid,
        userID: res.data.result[0].uid,
        userName: res.data.result[0].username,
        title: res.data.result[0].title,
        likecount: res.data.result[0].likecount,
        content: res.data.result[0].content,
        commentcount: res.data.result[0].commentcount,
        isLike: res.data.result[0].islike,
        adddate: res.data.result[0].adddate,
        updateTime: res.data.result[0].pupdatedate,
        like: res.data.result[0].commentlikecount,
        commentNum: res.data.result[0].commentNum,
        createTime: ''
        };

        // 递归处理回复列表
        const processReplies = (replies: any[]): ReplayProps[] => {
            
            return replies.map(reply => (
            {
                cid: reply.cid,
                uid: reply.uid,
                username: reply.username,
                content: reply.content,
                commentcount: reply.commentcount,
                parentcommentid: reply.parentcommentid,
                commentlikecount: reply.commentlikecount,
                postid: reply.postid,
                islike: reply.islike,
                updatedate: reply.updatedate,
                children: processReplies(reply.children || []) // 递归处理子回复
            }));

        };

        // 处理评论回复数据
        ReplayList.value = res.data.result[2].map((item: any) => (
            // console.log(item),
            {
            cid: item.cid,
            uid: item.uid,
            username: item.username,
            content: item.content,
            commentcount: item.commentcount,
            parentcommentid: item.parentcommentid,
            commentlikecount: item.commentlikecount,
            postid: item.postid,
            replayname: item.replayname,
            islike: item.islike,
            updateupdatedateTime: item.updatedate,
            children: processReplies(item.children || []) // 处理回复列表
        }));
        
        // 设置帖子主体信息
        TieMain.value = postData;
        if (TieMain.value) {
            TieMain.value.userName = res.data.result[1].username;
        }
    });
}
async function getLike(postID?:number){
    await axios.post('http://localhost:8099/Qx/PostLike/addLike', 
    {
        uid: userID,
        postid: postID
    }, 
    {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }).then((res) => {
        const isLike= res.data.result.islike;
        if(isLike){
            getReplayList()
        }else{
            getReplayList()
        }
    });
}
// -帖子对象类型定义
interface TieProps {
    id:number
    title:string
    like:number
    content:string
    commentNum:number
    userID:number
    userName:string
    isLike:boolean
    createTime:string
    updateTime:string
}
// 评论点赞函数
async function commentLike(cid:number) {
    await axios.post(
        baseUrl+"Qx/CommentLike/addCommentLike",
        {
            uid: userID,
            commentid: cid
        },
        {
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            }
        }
    ).then(res => {
        ReplayList.value.find(item => {
            if (item.cid === cid) {
                if (res.data.result.islike) {
                    getReplayList()
                } else {
                    getReplayList() 
                }
            }
            // Check if the liked comment is a child comment
            else {
                const childComment = item.children.find(child => child.cid === cid);
                if (childComment) {
                    
                    if (childComment.islike==0) {
                        getReplayList()
                    } else {
                        getReplayList()
                    }
                }
            }
        });
    });
}
// 发表评论函数
async function addcoment(){
    await axios.post(baseUrl+'Qx/Comment/addComment',
    {
        uid: userID,
        postid: route.params.id,
        content: textarea.value,
    },
    {
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded'
        }
    }
).then(res => {
        console.log(res.data);
        if(res.data.status==1){
            // alert("评论成功");
            textarea.value="";
            getReplayList();
        }else{
            alert("评论失败");
        }
    });
}
</script>
<style>
#ReplayBox{
    width: 100%;
    height: 100%;
    position: absolute;
    top: 0;
    left: 0;
    background-color: rgba(52, 55, 56, 0.623);
}
#DetailContent{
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
#TieNavBox{
    width: 20%;
    font-size:35px;
    position: absolute;
    left: 0;
    padding-top: 0.3%;
    font-weight: 800;
}
#TieNavBox:hover{
    color: rgb(121, 176, 202);
    cursor: pointer;
}
.comment-replies{
      width: 100%;
      /* left: 5%; */
      position: relative;
      border-top: 1px solid rgba(0, 0, 0, 0.479);
      margin-top: 2rem;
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
#editorComment{
    width: 20%;
    height: 20.3rem;
    background-color: rgb(189, 229, 248);
    position: relative;
    left: 80%;
    /* margin-right: 20rem; */
}
#editorComment img{
    width:100% ;
    height: 100%;
    position: absolute;
    top: 0;
    left: 0;
    opacity: 0.4;
}
.comment-replay{
    width: 100%;
    position: relative;
    border-top: 1px solid rgba(0, 0, 0, 0.479);
    /* box-shadow: 0 0 8px rgba(36, 36, 36, 0.1); */
    margin-top: 2rem;
    /* background-color: red */
}
.comment-item{
    width: 80%;
    /* min-height: 10.3rem; */
    position: relative;
    margin-top: 10rem;
    left: 10%;
    box-shadow: 0 0 10px rgba(36, 36, 36, 0.3);
}
.comment-content{
    width: 100%;
    position: relative;
    top: 10%;
    padding-top: 2%;
    line-height: 200%;
    padding-left: 10%;
    padding-right: 10%;
    /* background-color: red; */
}
.comment-name{
    width: 100%;
    height: 3rem;
    position: relative;
    left: 80%;
    top: 10%;
    /* padding-right: 10%; */
    font-size: 1rem;
    /* margin-top: 30rem; */
    /* padding-bottom: 2em; */
    /* background-color: red; */
}
.comment-time{
    width: 100%;
    height: 3rem;
    position: relative;
    margin-left: 80%;
    font-size: 0.8rem;
}
.comment-img{
    width: 100%;
    height: 1.3rem;
    position: relative;
    left: 0;
    margin-left: 80%;
    padding-top: 1rem;
    font-size: 0.8rem;
    /* background-color: red */
}
.comment-img img{
    cursor: pointer;
}
.comment-img img{
    height: 1.3rem;
    position: relative;
    margin-left: 2%;
}
.comment-item:hover{
    background-color: rgba(255, 255, 255, 0.603);
}
#comment-list{
    width: 80%;
    position: relative;
    top: 1%;
    left: 10%;
    padding-top: 0.1rem;
    box-shadow: 0 0 10px rgba(0,0,0,0.1);
    /* background-color: red; */
}
#TieComment{
    width: 80%;
    /* height: 20%; */
    /* background-color: red; */
    position: relative;
    padding-top: 10%;
    top: 0;
    left: 10%;
    /* top: 10rem; */
}
#TieCommentInput{
    width: 100%;
    box-shadow: 0 0 10px rgba(0,0,0,0.5);
    /* background-color: red; */
    position: relative;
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
#TieMain{
    width: 80%;
    position: relative;
    top:5%;
    left: 10%;
    background-color: rgb(255, 255, 255);
    box-shadow: 0 0 10px rgba(0,0,0,0.5);
}
#TieTitleMain{
    width: 100%;
    height: 10%;
    /* background-color: rgb(255, 0, 0); */
    text-align: center;
    font-size: 45px;
    padding-top: 2%;
}
#TieContent{
    width: 100%;
    padding-top: 50px;
    padding-left: 10%;
    padding-right: 10%;
    text-indent: 2em;
    line-height: 150%;
    font-size: 22px;
    
}
#SubTitle{
    padding-top: 2%;
    font-size: 12px;
    position: relative;
    left: 20%;
    font-family: '宋体';
}
#TieFooter{
    width: 20%;
    height: 2rem;
    /* background-color: red; */
    margin-top: 5rem;
    position: relative;
    left: 80%;
}
#TieFooter img:hover{
    cursor: pointer;
}
.TieFooter{
    height: 2rem;
    /* background-color: red; */
    margin-top: 1rem;
    position: relative;
    left: 80%;
}
.TieFooter:hover{
    cursor: pointer;
}
.TieFooter img{
    height: 100%;
}
#TieFooter img{
    height: 100%;
    /* background-color: red */
}
</style>