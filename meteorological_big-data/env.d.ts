/// <reference types="vite/client" />
declare module '*.vue' {
    import { ComponentOptions } from 'vue';
    const component: ComponentOptions;
    export default component;
  }

// shims-vuex.d.ts
declare module 'vuex' {
  // 提供Vuex模块的基本类型声明
  export * from 'vuex/types/index';
}