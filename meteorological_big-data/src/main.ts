import './assets/main.css'

// 引入createApp用于创建应用
import { createApp } from "vue";
import 'animate.css';
import { createPinia } from 'pinia'
import '@splidejs/splide/dist/css/themes/splide-default.min.css';
const pinia = createPinia()
// 引入App根组件
import App from "./App.vue";
import ElementPlus from 'element-plus'
import locale from 'element-plus/es/locale/lang/zh-cn'
import 'element-plus/dist/index.css'
import router from "./router";
const app = createApp(App);
app.use(pinia);
// app.use(ElementPlus)
app.use(ElementPlus, { locale })
app.use(router);
app.mount("#app");
