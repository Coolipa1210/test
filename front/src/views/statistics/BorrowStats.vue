<!-- views/statistics/BorrowStats.vue -->
<template>
    <div class="borrow-stats-container">
        <!-- 借阅概览 -->
        <el-row :gutter="20" class="stats-row">
            <el-col :span="8">
                <el-card shadow="hover" class="stat-card">
                    <div class="stat-content">
                        <div class="stat-icon" style="background: #409EFF">
                            <el-icon><Calendar /></el-icon>
                        </div>
                        <div class="stat-info">
                            <div class="stat-value">{{ borrowStats.todayBorrow }}</div>
                            <div class="stat-label">今日借阅</div>
                        </div>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover" class="stat-card">
                    <div class="stat-content">
                        <div class="stat-icon" style="background: #67C23A">
                            <el-icon><DataLine /></el-icon>
                        </div>
                        <div class="stat-info">
                            <div class="stat-value">{{ borrowStats.monthBorrow }}</div>
                            <div class="stat-label">本月借阅</div>
                        </div>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="8">
                <el-card shadow="hover" class="stat-card">
                    <div class="stat-content">
                        <div class="stat-icon" style="background: #E6A23C">
                            <el-icon><TrendCharts /></el-icon>
                        </div>
                        <div class="stat-info">
                            <div class="stat-value">{{ borrowStats.yearBorrow }}</div>
                            <div class="stat-label">本年借阅</div>
                        </div>
                    </div>
                </el-card>
            </el-col>
        </el-row>

        <!-- 月度趋势 -->
        <el-card header="月度借阅趋势" class="trend-card">
            <el-table :data="borrowStats.monthlyTrend" stripe>
                <el-table-column prop="month" label="月份" />
                <el-table-column prop="count" label="借阅次数">
                    <template #default="{ row }">
                        <div class="trend-bar-wrapper">
                            <div class="trend-bar" :style="{ width: getTrendWidth(row.count) + '%' }"></div>
                            <span class="trend-value">{{ row.count }}</span>
                        </div>
                    </template>
                </el-table-column>
            </el-table>
        </el-card>
    </div>
</template>

<script setup>
import { reactive, onMounted, computed } from 'vue'
import { Calendar, DataLine, TrendCharts } from '@element-plus/icons-vue'
import { getBorrowStatistics } from '@/api'

const borrowStats = reactive({
    todayBorrow: 0,
    monthBorrow: 0,
    yearBorrow: 0,
    monthlyTrend: []
})

const maxTrendCount = computed(() => {
    if (!borrowStats.monthlyTrend.length) return 1
    return Math.max(...borrowStats.monthlyTrend.map(item => item.count)) || 1
})

const getTrendWidth = (count) => {
    return (count / maxTrendCount.value) * 100
}

const fetchBorrowStatistics = async () => {
    try {
        const res = await getBorrowStatistics()
        if (res.code === 200 && res.data) {
            Object.assign(borrowStats, res.data)
        }
    } catch (error) {
        console.error('获取借阅统计失败:', error)
    }
}

onMounted(() => {
    fetchBorrowStatistics()
})
</script>

<style scoped>
.borrow-stats-container {
    padding: 20px;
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
    font-size: 28px;
    font-weight: bold;
    color: #303133;
}

.stat-label {
    font-size: 14px;
    color: #909399;
    margin-top: 4px;
}

.trend-card {
    margin-top: 20px;
}

.trend-bar-wrapper {
    display: flex;
    align-items: center;
    gap: 10px;
}

.trend-bar {
    height: 20px;
    background: linear-gradient(90deg, #409EFF, #67C23A);
    border-radius: 4px;
    min-width: 4px;
}

.trend-value {
    font-weight: bold;
    color: #303133;
}
</style>
