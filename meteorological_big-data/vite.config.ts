import { fileURLToPath, URL } from 'node:url'

import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// https://vitejs.dev/config/
export default defineConfig({
  base: "./",
  plugins: [
    vue(),
  ],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  server: {
    host: '0.0.0.0', // 允许从任何地方访问
    proxy: {
      '/*': {
        // 所要代理的目标地址
        target: 'http://localhost:8089', 
        // 重写要代理到远程服务器的path,比如在本地项目, baseUrl是 `/api/xxx`, 被重写之后就变成 `/xxx`,被重写之后的path也正是我们要代理到远程的接口路径
        rewrite: path => path.replace(/^\/api/, ''), 
        changeOrigin: true,  // true/false, Default: false - changes the origin of the host header to the target URL
        ws: true,
        secure: false
      },
      '/AIService': {
        target: 'http://139.199.154.132:9991',
        changeOrigin: true,
        // rewrite: (path) => path.replace(/^\/AIService/, '')
      }
    }
  }
})
