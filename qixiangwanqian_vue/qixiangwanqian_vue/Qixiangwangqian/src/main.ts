// main.ts

import './assets/main.css';
import './css/home/home.css';
import './css/jquery.fullPage.css';
import App from './App.vue';
import { createApp } from 'vue';
// @ts-ignore
import Home from './assets/js/home/home.js';
Home();
createApp(App).mount('#app');