<!-- views/statistics/BookStats.vue -->
<template>
    <div class="book-stats-container">
        <!-- 图书概览 -->
        <el-row :gutter="20" class="stats-row">
            <el-col :span="6">
                <el-card shadow="hover" class="stat-card">
                    <div class="stat-content">
                        <div class="stat-icon" style="background: #409EFF">
                            <el-icon><Reading /></el-icon>
                        </div>
                        <div class="stat-info">
                            <div class="stat-value">{{ bookStats.totalBooks }}</div>
                            <div class="stat-label">图书总数</div>
                        </div>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="6">
                <el-card shadow="hover" class="stat-card">
                    <div class="stat-content">
                        <div class="stat-icon" style="background: #67C23A">
                            <el-icon><Collection /></el-icon>
                        </div>
                        <div class="stat-info">
                            <div class="stat-value">{{ bookStats.availableBooks }}</div>
                            <div class="stat-label">可借图书</div>
                        </div>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="6">
                <el-card shadow="hover" class="stat-card">
                    <div class="stat-content">
                        <div class="stat-icon" style="background: #E6A23C">
                            <el-icon><TrendCharts /></el-icon>
                        </div>
                        <div class="stat-info">
                            <div class="stat-value">{{ bookStats.borrowedBooks }}</div>
                            <div class="stat-label">借出图书</div>
                        </div>
                    </div>
                </el-card>
            </el-col>
            <el-col :span="6">
                <el-card shadow="hover" class="stat-card">
                    <div class="stat-content">
                        <div class="stat-icon" style="background: #F56C6C">
                            <el-icon><DataAnalysis /></el-icon>
                        </div>
                        <div class="stat-info">
                            <div class="stat-value">{{ (bookStats.borrowRate * 100).toFixed(1) }}%</div>
                            <div class="stat-label">借阅率</div>
                        </div>
                    </div>
                </el-card>
            </el-col>
        </el-row>

        <!-- 分类统计 -->
        <el-card header="分类统计" class="category-card">
            <el-table :data="bookStats.categoryStats" stripe>
                <el-table-column prop="category" label="分类" />
                <el-table-column prop="count" label="图书数量" />
                <el-table-column prop="borrowCount" label="借阅次数" />
                <el-table-column label="借阅率">
                    <template #default="{ row }">
                        <el-progress 
                            :percentage="Number((row.borrowRate * 100).toFixed(1))" 
                            :color="getProgressColor(row.borrowRate)"
                        />
                    </template>
                </el-table-column>
            </el-table>
        </el-card>
    </div>
</template>

<script setup>
import { reactive, onMounted } from 'vue'
import { Reading, Collection, TrendCharts, DataAnalysis } from '@element-plus/icons-vue'
import { getBookStatistics } from '@/api'

const bookStats = reactive({
    totalBooks: 0,
    availableBooks: 0,
    borrowedBooks: 0,
    borrowRate: 0,
    categoryStats: []
})

const getProgressColor = (rate) => {
    if (rate >= 0.7) return '#F56C6C'
    if (rate >= 0.4) return '#E6A23C'
    return '#67C23A'
}

const fetchBookStatistics = async () => {
    try {
        const res = await getBookStatistics()
        if (res.code === 200 && res.data) {
            Object.assign(bookStats, res.data)
        }
    } catch (error) {
        console.error('获取图书统计失败:', error)
    }
}

onMounted(() => {
    fetchBookStatistics()
})
</script>

<style scoped>
.book-stats-container {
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
    font-size: 24px;
    font-weight: bold;
    color: #303133;
}

.stat-label {
    font-size: 14px;
    color: #909399;
    margin-top: 4px;
}

.category-card {
    margin-top: 20px;
}
</style>
