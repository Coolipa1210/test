<!-- views/statistics/Ranking.vue -->
<template>
    <div class="ranking-container">
        <el-card class="ranking-card">
            <!-- 切换按钮 -->
            <div class="tab-header">
                <el-button-group>
                    <el-button 
                        :type="activeTab === 'books' ? 'primary' : 'default'"
                        @click="activeTab = 'books'"
                        size="large"
                    >
                        <el-icon><Reading /></el-icon>
                        热门图书 TOP 10
                    </el-button>
                    <el-button 
                        :type="activeTab === 'authors' ? 'primary' : 'default'"
                        @click="activeTab = 'authors'"
                        size="large"
                    >
                        <el-icon><User /></el-icon>
                        热门作者 TOP 10
                    </el-button>
                </el-button-group>
            </div>

            <!-- 热门图书表格 -->
            <div v-show="activeTab === 'books'" class="table-wrapper">
                <el-table :data="ranking.hotBooks" stripe size="default">
                    <el-table-column prop="rank" label="排名" width="80" align="center">
                        <template #default="{ row }">
                            <el-tag :type="getRankType(row.rank)" effect="dark" round size="large">
                                {{ row.rank }}
                            </el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column prop="bookName" label="书名" min-width="200" show-overflow-tooltip />
                    <el-table-column prop="author" label="作者" min-width="150" />
                    <el-table-column prop="borrowCount" label="借阅次数" width="120" align="center">
                        <template #default="{ row }">
                            <span class="borrow-count">{{ row.borrowCount }}</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="status" label="状态" width="100" align="center">
                        <template #default="{ row }">
                            <el-tag :type="row.status === '可借' ? 'success' : 'danger'" size="default">
                                {{ row.status }}
                            </el-tag>
                        </template>
                    </el-table-column>
                </el-table>
            </div>

            <!-- 热门作者表格 -->
            <div v-show="activeTab === 'authors'" class="table-wrapper">
                <el-table :data="ranking.hotAuthors" stripe size="default">
                    <el-table-column prop="rank" label="排名" width="80" align="center">
                        <template #default="{ row }">
                            <el-tag :type="getRankType(row.rank)" effect="dark" round size="large">
                                {{ row.rank }}
                            </el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column prop="author" label="作者" min-width="250" show-overflow-tooltip />
                    <el-table-column prop="totalBooks" label="图书数量" width="150" align="center" />
                    <el-table-column prop="totalBorrowCount" label="总借阅次数" width="150" align="center">
                        <template #default="{ row }">
                            <span class="borrow-count">{{ row.totalBorrowCount }}</span>
                        </template>
                    </el-table-column>
                </el-table>
            </div>
        </el-card>
    </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Reading, User } from '@element-plus/icons-vue'
import { getRanking } from '@/api'

const activeTab = ref('books')

const ranking = reactive({
    hotBooks: [],
    hotAuthors: []
})

const getRankType = (rank) => {
    if (rank === 1) return 'danger'
    if (rank === 2) return 'warning'
    if (rank === 3) return 'success'
    return 'info'
}

const fetchRanking = async () => {
    try {
        const res = await getRanking({ limit: 10 })
        if (res.code === 200 && res.data) {
            ranking.hotBooks = res.data.hotBooks || []
            ranking.hotAuthors = res.data.hotAuthors || []
        }
    } catch (error) {
        console.error('获取排行榜失败:', error)
    }
}

onMounted(() => {
    fetchRanking()
})
</script>

<style scoped>
.ranking-container {
    padding: 20px;
}

.ranking-card {
    min-height: 500px;
}

.tab-header {
    display: flex;
    justify-content: center;
    margin-bottom: 20px;
    padding-bottom: 15px;
    border-bottom: 1px solid #ebeef5;
}

.tab-header .el-button {
    padding: 12px 30px;
}

.table-wrapper {
    padding: 0 10px;
}

.borrow-count {
    font-weight: bold;
    color: #409EFF;
    font-size: 16px;
}
</style>
