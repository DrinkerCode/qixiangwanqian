<template>
  <div id="displayContent">
	<RouterView></RouterView>
  </div>
</template>
<script setup lang="ts">
    import { ref,onUnmounted } from 'vue'
    import Vue from 'vue'
    import { RouterView } from 'vue-router'; 
    import vueRouter from 'vue-router'
    import { useRoute } from 'vue-router'
    const route = useRoute()
</script>
<style scoped>
  #displayContent{
    width: 100%;
    height: 100%;
    /* background-color: red; */
    position: absolute;
    top: 0%;
    left: 0%;
  }
</style>