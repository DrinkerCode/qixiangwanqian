<template>
    <div>
      <!-- 循环渲染每个回复 -->
      <div v-for="(reply, index) in replies" :key="index" class="comment-replies">
        <!-- 显示回复内容 -->
        <p class="comment-content"><strong>{{ reply.username  }}</strong></p>
        <p class="comment-content"><strong>回复内容</strong>：{{ reply.content }}</p>
        <span class="comment-name">回复者：{{ reply.username }}</span>
        <!-- <span class="comment-time">{{reply.updatedate.split('T')[0] +" "+ reply.updatedate.split('T')[1]}}</span> -->
        <div class="TieFooter">
          <img  @click="getLikeReplay(reply.cid)"v-show="reply.islike==0" src="@/assets/img/community/none.svg" alt="">
          <img  @click="getLikeReplay(reply.cid)" v-show="reply.islike==1" src="@/assets/img/community/love.svg" alt="">
          {{reply?.commentlikecount}}
          <img @click="getReplayBox(reply.cid)"  src="@/assets/img/community/comment.svg" alt="">
        </div>
        <!-- 递归渲染子回复 -->
        <recursive-comment :getReplayList  :commentLike :getReplayBox  v-if="reply.children && reply.children.length > 0" :replies="reply.children"></recursive-comment>
      </div>
    </div>
  </template>
  
  <script setup lang="ts">
  import axios from 'axios';
import { defineProps, ref } from 'vue';
  
  // 定义组件的 props
  const props = defineProps<{
    replies: any[]; // 回复数组
    getReplayBox: Function; // 父组件的方法
    commentLike: Function;
    getReplayList: Function;
  }>();

  function getLikeReplay(id:number){
    props.getReplayList()
    props.commentLike(id)
  }
  // console.log(props.replies);
  </script>
  
  <style scoped>
  .comment-replies {
      /* 根据需要自定义样式 */
      width: 100%;
      position: relative;
      border-top: 1px solid rgba(0, 0, 0, 0.479);
      margin-top: 2rem;
  }
  
  .comment-content {
      width: 100%;
      position: relative;
      top: 10%;
      padding-top: 2%;
      line-height: 200%;
      padding-left: 10%;
      padding-right: 10%;
  }
  
  .comment-name {
      width: 100%;
      height: 3rem;
      position: relative;
      margin-left: 80%;
      top: 10%;
      font-size: 1rem;
  }
  
  .comment-time {
      width: 100%;
      height: 3rem;
      position: relative;
      margin-left: 80%;
      font-size: 0.8rem;
  }
  .TieFooter{
    height: 2rem;
    /* background-color: red; */
    margin-top: 5rem;
    position: relative;
    left: 80%;
}
.TieFooter img{
    height: 100%;
}
  </style>
  
  