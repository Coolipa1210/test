<!-- views/Home.vue -->
<template>
    <div class="home-container">
        <!-- 欢迎卡片 -->
        <el-card class="welcome-card">
            <template #header>
                <div class="card-header">
                    <span>欢迎使用图书管理系统</span>
                </div>
            </template>
            <p>这是一个基于 Vue 3 + Element Plus + Servlet + JDBC 开发的图书管理系统</p>
            <p>主要功能包括：图书管理、借阅管理、数据统计等</p>
            <p>你可以在左侧菜单中查看系统功能，点击菜单按钮进行操作</p>
        </el-card>

        <!-- 数据统计卡片 -->
        <el-row v-if="isAdmin" :gutter="20" class="stats-row">
            <el-col :span="6" v-for="stat in stats" :key="stat.title">
                <el-card shadow="hover" class="stat-card">
                    <div class="stat-content">
                        <div class="stat-icon" :style="{ background: stat.color }">
                            <el-icon>
                                <component :is="stat.icon" />
                            </el-icon>
                        </div>
                        <div class="stat-info">
                            <div class="stat-value">{{ stat.value }}</div>
                            <div class="stat-label">{{ stat.title }}</div>
                        </div>
                    </div>
                </el-card>
            </el-col>
        </el-row>

        <!-- 快捷操作 -->
        <el-row :gutter="20" class="quick-actions-row">
            <el-col :span="12">
                <el-card header="快捷操作">
                    <div class="quick-actions">
                        <el-button type="primary" @click="$router.push('/books')">
                            <el-icon>
                                <Reading />
                            </el-icon>
                            图书管理
                        </el-button>
                        <el-button type="success" @click="$router.push('/borrows')">
                            <el-icon>
                                <Collection />
                            </el-icon>
                            借阅管理
                        </el-button>
                        <el-button v-if="isAdmin" type="warning" @click="$router.push('/statistics')">
                            <el-icon>
                                <TrendCharts />
                            </el-icon>
                            数据统计
                        </el-button>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="12">
                <el-card header="系统信息">
                    <div class="system-info">
                        <p>系统版本: v1.0.0</p>
                        <p>最后登录: {{ lastLoginTime }}</p>
                        <p>当前用户: {{ currentUser }}</p>
                    </div>
                </el-card>
            </el-col>
        </el-row>
    </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { storeToRefs } from 'pinia'
import {
    Reading,
    Collection,
    TrendCharts,
    Warning
} from '@element-plus/icons-vue'
import { getBookStatistics } from '@/api'
import { useAuthStore } from '@/stores/auth'

const stats = ref([
    {
        title: '图书总数',
        value: '0',
        icon: Reading,
        color: '#409EFF'
    },
    {
        title: '可借图书',
        value: '0',
        icon: Collection,
        color: '#67C23A'
    },
    {
        title: '借出图书',
        value: '0',
        icon: TrendCharts,
        color: '#E6A23C'
    },
    {
        title: '借阅率',
        value: '0%',
        icon: Warning,
        color: '#F56C6C'
    }
])

const lastLoginTime = ref(new Date().toLocaleString())
const authStore = useAuthStore()
const { user: authUser } = storeToRefs(authStore)
const currentUser = ref(authUser.value?.username || '未登录')
const isAdmin = computed(() => Number(authUser.value?.userType) === 1)

onMounted(async () => {
    try {
        if (!isAdmin.value) {
            return
        }
        const res = await getBookStatistics()
        if (res.code === 200 && res.data) {
            stats.value[0].value = res.data.totalBooks || 0
            stats.value[1].value = res.data.availableBooks || 0
            stats.value[2].value = res.data.borrowedBooks || 0
            stats.value[3].value = ((res.data.borrowRate || 0) * 100).toFixed(1) + '%'
        }
    } catch (error) {
        console.error('获取统计数据失败:', error)
    }
})
</script>

<style scoped>
.home-container {
    padding: 20px;
}

.welcome-card {
    margin-bottom: 20px;
}

.card-header {
    font-size: 16px;
    font-weight: bold;
}

.stats-row {
    margin-bottom: 20px;
}

.stat-card {
    margin-bottom: 0;
}

.stat-content {
    display: flex;
    align-items: center;
}

.stat-icon {
    width: 60px;
    height: 60px;
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    margin-right: 16px;
}

.stat-icon .el-icon {
    font-size: 28px;
    color: #fff;
}

.stat-value {
    font-size: 24px;
    font-weight: bold;
    color: #303133;
}

.stat-label {
    font-size: 14px;
    color: #909399;
    margin-top: 4px;
}

.quick-actions-row {
    margin-top: 20px;
}

.quick-actions {
    display: flex;
    gap: 10px;
    flex-wrap: wrap;
}

.system-info p {
    margin: 8px 0;
    color: #666;
}
</style>