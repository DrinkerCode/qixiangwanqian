# 气象万千 · 气象大数据可视化平台

> 气象大数据大屏：Vue3 多版本前端 + SpringBoot 后端 + 数据处理

## 简介
气象大数据可视化平台：包含 Vue3 + ECharts + Three.js 的多版本大屏前端（3D 地球版、高德地图版）、Spring Boot 后端 API 与气象数据清洗/处理脚本。

## 功能与内容
- 气象大屏前端多个版本
- Spring Boot 后端数据接口
- 气象数据清洗处理脚本（data_Handle）
- chinaEchart 中国地图数据整理

## 技术栈
Vue 3、ECharts、Three.js、Spring Boot、Python

## 目录结构
```text
qixiangwanqian/
├── chinaEchart/
├── data_Handle数据处理/
├── meteorological_big-data/
├── meteorological_big-data_-vue重复副本/
├── meteorological_big-data_vue后端/
├── Meteorological_bigData_Vue/
├── qixiangwanqian_vue/
├── .gitignore
```

## 运行说明
前端 npm install && npm run dev；后端 mvn spring-boot:run

## 备注
已剔除重复副本目录 meteorological_big-data_-vue重复副本 与 node_modules。
本仓库由本地项目整理后上传：已剔除 node_modules、虚拟环境、构建产物、模型权重、数据库等大文件，敏感配置（.env、API Key、口令）已移除或脱敏。
