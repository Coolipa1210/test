<!-- components/Layout.vue -->
<template>
    <div class="layout-container">
        <el-container class="layout-wrapper">
            <!-- 侧边栏 -->
            <Sidebar />

            <el-container>
                <!-- 顶部导航 -->
                <!-- <Header /> -->

                <!-- 主要内容 -->
                <el-main class="main-content">
                    <!-- 面包屑导航 - 显示当前页面路径 -->
                    <!-- <Breadcrumb /> -->

                    <!-- 页面内容区域 -->
                    <div class="content-wrapper">
                        <router-view />
                    </div>
                </el-main>
            </el-container>
        </el-container>
    </div>
</template>

<script setup>
import Sidebar from './Sidebar.vue'
</script>

<style scoped>
.layout-container {
    height: 100vh;
    overflow: hidden;
}

.layout-wrapper {
    height: 100%;
}

.main-content {
    padding: 0;
    background-color: #f5f7fa;
    overflow-y: auto;
}

.content-wrapper {
    padding: 5px;
    min-height: calc(100vh - 94px);
}
</style>