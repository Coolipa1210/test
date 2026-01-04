<!-- views/borrow/BorrowList.vue -->
<template>
    <div class="borrow-container">
        <!-- 搜索栏 -->
        <el-card class="search-card">
            <el-form :inline="true" :model="searchForm" class="search-form">
                <el-form-item label="用户名" v-if="isAdmin">
                    <el-input v-model="searchForm.username" placeholder="用户名" clearable />
                </el-form-item>
                <el-form-item label="状态">
                    <el-select v-model="searchForm.status" placeholder="借阅状态" clearable  style="width: 100px;">
                        <el-option label="借阅中" :value="0" />
                        <el-option label="已归还" :value="1" />
                        <el-option label="逾期" :value="2" />
                    </el-select>
                </el-form-item>
                <el-form-item label="开始日期">
                    <el-date-picker v-model="searchForm.startDate" type="date" value-format="YYYY-MM-DD" placeholder="开始日期" />
                </el-form-item>
                <el-form-item label="结束日期">
                    <el-date-picker v-model="searchForm.endDate" type="date" value-format="YYYY-MM-DD" placeholder="结束日期" />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" @click="handleSearch">搜索</el-button>
                    <el-button @click="resetSearch">重置</el-button>
                </el-form-item>
            </el-form>
        </el-card>

        <!-- 当前借阅 -->
        <el-card class="current-card" v-if="!isAdmin">
            <template #header>
                <span>我的当前借阅</span>
            </template>
            <el-table :data="currentBorrows" v-loading="currentLoading" stripe>
                <el-table-column prop="bookId" label="图书编号" width="100" />
                <el-table-column prop="bookName" label="书名" min-width="180" />
                <el-table-column prop="borrowDate" label="借阅日期" width="120" />
                <el-table-column prop="returnDate" label="应还日期" width="120" />
                <el-table-column prop="daysRemaining" label="剩余天数" width="100">
                    <template #default="{ row }">
                        <el-tag :type="row.daysRemaining < 0 ? 'danger' : row.daysRemaining < 7 ? 'warning' : 'success'">
                            {{ row.daysRemaining }}天
                        </el-tag>
                    </template>
                </el-table-column>
                <el-table-column label="操作" width="100">
                    <template #default="{ row }">
                        <el-button type="primary" size="small" @click="handleReturn(row)">归还</el-button>
                    </template>
                </el-table-column>
            </el-table>
        </el-card>

        <!-- 借阅记录 -->
        <el-card class="table-card">
            <template #header>
                <span>{{ isAdmin ? '所有借阅记录' : '我的借阅历史' }}</span>
            </template>

            <el-table :data="borrowList" v-loading="loading" stripe>
                <el-table-column prop="recordId" label="记录编号" width="100" />
                <el-table-column prop="username" label="用户名" width="100" v-if="isAdmin" />
                <el-table-column prop="bookId" label="图书编号" width="100" />
                <el-table-column prop="bookName" label="书名" min-width="150" />
                <el-table-column prop="borrowDate" label="借阅日期" width="110" />
                <el-table-column prop="returnDate" label="应还日期" width="110" />
                <el-table-column prop="actualReturnDate" label="实际归还" width="110">
                    <template #default="{ row }">
                        {{ row.actualReturnDate || '-' }}
                    </template>
                </el-table-column>
                <el-table-column prop="statusText" label="状态" width="80">
                    <template #default="{ row }">
                        <el-tag :type="getStatusType(row.status)">
                            {{ row.statusText }}
                        </el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="overdueDays" label="逾期天数" width="90">
                    <template #default="{ row }">
                        <span :class="{ 'text-danger': row.overdueDays > 0 }">
                            {{ row.overdueDays > 0 ? row.overdueDays + '天' : '-' }}
                        </span>
                    </template>
                </el-table-column>
                <el-table-column label="操作" width="100" v-if="isAdmin">
                    <template #default="{ row }">
                        <el-button type="primary" size="small" @click="handleReturn(row)" 
                            :disabled="row.status !== 0">
                            归还
                        </el-button>
                    </template>
                </el-table-column>
            </el-table>

            <!-- 分页 -->
            <el-pagination
                v-model:current-page="pagination.page"
                v-model:page-size="pagination.pageSize"
                :page-sizes="[10, 20, 50]"
                :total="pagination.total"
                layout="total, sizes, prev, pager, next"
                @size-change="handleSizeChange"
                @current-change="handlePageChange"
                class="pagination"
            />
        </el-card>
    </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getBorrowRecords, getCurrentBorrows, returnBook } from '@/api'

const loading = ref(false)
const currentLoading = ref(false)
const borrowList = ref([])
const currentBorrows = ref([])

const user = JSON.parse(localStorage.getItem('user') || '{}')
const isAdmin = computed(() => user.userType === 1)

const searchForm = reactive({
    username: '',
    status: null,
    startDate: '',
    endDate: ''
})

const pagination = reactive({
    page: 1,
    pageSize: 10,
    total: 0
})

const getStatusType = (status) => {
    const types = { 0: 'primary', 1: 'success', 2: 'danger' }
    return types[status] || 'info'
}

const fetchBorrowRecords = async () => {
    loading.value = true
    try {
        const params = {
            page: pagination.page,
            pageSize: pagination.pageSize
        }
        if (!isAdmin.value) {
            params.username = user.username
        }
        const res = await getBorrowRecords(params)
        if (res.code === 200) {
            borrowList.value = res.data.records || []
            pagination.total = res.data.total || 0
        }
    } catch (error) {
        console.error('获取借阅记录失败:', error)
    } finally {
        loading.value = false
    }
}

const fetchCurrentBorrows = async () => {
    if (isAdmin.value) return
    currentLoading.value = true
    try {
        const res = await getCurrentBorrows({ username: user.username })
        if (res.code === 200) {
            currentBorrows.value = res.data || []
        }
    } catch (error) {
        console.error('获取当前借阅失败:', error)
    } finally {
        currentLoading.value = false
    }
}

const handleSearch = async () => {
    loading.value = true
    try {
        const params = {
            page: pagination.page,
            pageSize: pagination.pageSize
        }
        if (searchForm.username) params.username = searchForm.username
        if (searchForm.status !== null) params.status = searchForm.status
        if (searchForm.startDate) params.startDate = searchForm.startDate
        if (searchForm.endDate) params.endDate = searchForm.endDate
        if (!isAdmin.value) params.username = user.username
        
        const res = await getBorrowRecords(params)
        if (res.code === 200) {
            borrowList.value = res.data.records || []
            pagination.total = res.data.total || 0
        }
    } catch (error) {
        console.error('搜索失败:', error)
    } finally {
        loading.value = false
    }
}

const resetSearch = () => {
    searchForm.username = ''
    searchForm.status = null
    searchForm.startDate = ''
    searchForm.endDate = ''
    pagination.page = 1
    fetchBorrowRecords()
}

const handleReturn = (row) => {
    ElMessageBox.confirm(`确定要归还《${row.bookName}》吗？`, '提示', {
        type: 'warning'
    }).then(async () => {
        try {
            const res = await returnBook({ recordId: row.recordId })
            if (res.code === 200) {
                ElMessage.success('归还成功')
                fetchBorrowRecords()
                fetchCurrentBorrows()
            }
        } catch (error) {
            console.error('归还失败:', error)
        }
    }).catch(() => {})
}

const handleSizeChange = (size) => {
    pagination.pageSize = size
    fetchBorrowRecords()
}

const handlePageChange = (page) => {
    pagination.page = page
    fetchBorrowRecords()
}

onMounted(() => {
    fetchBorrowRecords()
    fetchCurrentBorrows()
})
</script>

<style scoped>
.borrow-container {
    padding: 20px;
}

.search-card,
.current-card {
    margin-bottom: 20px;
}

.search-form {
    display: flex;
    flex-wrap: wrap;
}

.pagination {
    margin-top: 20px;
    justify-content: flex-end;
}

.text-danger {
    color: #F56C6C;
    font-weight: bold;
}
</style>
