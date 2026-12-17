<script lang="ts" setup>
    import { onMounted } from 'vue';
	 import { RouterView } from 'vue-router';
     onMounted(() => {
        console.log('项目挂载成功，跳转相对应路径');
        console.log('/--------------------------------------/');

    });
</script>
<template>
	<RouterView></RouterView>
    <div id="footer" style="width: 100%; text-align: center; position: absolute; bottom: 1%; font-family: '宋体';font-size: 15px; color: rgb(0, 0, 0);" ><img src="@/assets/img/guohui1.png" style="width: 13px;"><a  target="_blank" href="http://beian.miit.gov.cn/">蜀ICP备2024060381号-1</a></div>
</template>
<style scoped>

</style>
