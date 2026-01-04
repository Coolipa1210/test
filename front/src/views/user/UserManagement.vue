<!-- views/user/UserManagement.vue -->
<template>
    <div class="user-management-container">
        <!-- 搜索栏 -->
        <el-card class="search-card">
            <el-form :inline="true" :model="searchForm" class="search-form">
                <el-form-item label="关键词">
                    <el-input v-model="searchForm.keyword" placeholder="用户名/手机号" clearable style="width: 180px" />
                </el-form-item>
                <el-form-item label="用户类型">
                    <el-select v-model="searchForm.userType" placeholder="全部" clearable style="width: 120px">
                        <el-option label="普通用户" :value="0" />
                        <el-option label="管理员" :value="1" />
                    </el-select>
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" @click="handleSearch">搜索</el-button>
                    <el-button @click="resetSearch">重置</el-button>
                </el-form-item>
            </el-form>
        </el-card>

        <!-- 用户列表 -->
        <el-card class="table-card">
            <template #header>
                <div class="card-header">
                    <span>用户列表</span>
                    <span class="total-info">共 {{ pagination.total }} 位用户</span>
                </div>
            </template>

            <el-table :data="userList" v-loading="loading" stripe>
                <el-table-column prop="username" label="用户名" width="120" />
                <el-table-column label="头像" width="80">
                    <template #default="{ row }">
                        <el-avatar :size="40" :src="getAvatarUrl(row.avatar)">
                            <el-icon><User /></el-icon>
                        </el-avatar>
                    </template>
                </el-table-column>
                <el-table-column prop="phone" label="手机号" width="130">
                    <template #default="{ row }">
                        {{ row.phone || '-' }}
                    </template>
                </el-table-column>
                <el-table-column prop="idCard" label="身份证号" width="180">
                    <template #default="{ row }">
                        {{ maskIdCard(row.idCard) }}
                    </template>
                </el-table-column>
                <el-table-column prop="userType" label="用户类型" width="100">
                    <template #default="{ row }">
                        <el-tag :type="row.userType === 1 ? 'danger' : 'primary'">
                            {{ row.userType === 1 ? '管理员' : '普通用户' }}
                        </el-tag>
                    </template>
                </el-table-column>
                <el-table-column prop="borrowCount" label="借阅次数" width="90" />
                <el-table-column prop="registerDate" label="注册日期" width="120" />
                <el-table-column label="操作" width="150" fixed="right">
                    <template #default="{ row }">
                        <el-button type="primary" size="small" @click="handleEdit(row)">编辑</el-button>
                        <el-button type="danger" size="small" @click="handleDelete(row)" 
                            :disabled="row.username === currentUser.username">
                            删除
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

        <!-- 编辑对话框 -->
        <el-dialog v-model="dialogVisible" title="编辑用户" width="500px">
            <el-form ref="userFormRef" :model="userForm" :rules="userRules" label-width="100px">
                <el-form-item label="用户名">
                    <el-input v-model="userForm.username" disabled />
                </el-form-item>
                <el-form-item label="手机号" prop="phone">
                    <el-input v-model="userForm.phone" placeholder="请输入手机号" maxlength="11" />
                </el-form-item>
                <el-form-item label="用户类型" prop="userType">
                    <el-select v-model="userForm.userType" placeholder="选择用户类型">
                        <el-option label="普通用户" :value="0" />
                        <el-option label="管理员" :value="1" />
                    </el-select>
                </el-form-item>
            </el-form>
            <template #footer>
                <el-button @click="dialogVisible = false">取消</el-button>
                <el-button type="primary" :loading="submitLoading" @click="handleSubmit">保存</el-button>
            </template>
        </el-dialog>
    </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { storeToRefs } from 'pinia'
import { ElMessage, ElMessageBox } from 'element-plus'
import { User } from '@element-plus/icons-vue'
import { useRouter } from 'vue-router'
import { getUserList, updateUserByAdmin, deleteUser } from '@/api'
import { useAuthStore } from '@/stores/auth'

const BASE_URL = 'http://localhost:80/bookSystem'

const router = useRouter()
const authStore = useAuthStore()
const { user: authUser } = storeToRefs(authStore)

const loading = ref(false)
const userList = ref([])
const dialogVisible = ref(false)
const submitLoading = ref(false)
const userFormRef = ref()

const currentUser = authUser

const searchForm = reactive({
    keyword: '',
    userType: null
})

const pagination = reactive({
    page: 1,
    pageSize: 10,
    total: 0
})

const userForm = reactive({
    username: '',
    phone: '',
    userType: 0
})

const userRules = {
    phone: [
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
    ],
    userType: [
        { required: true, message: '请选择用户类型', trigger: 'change' }
    ]
}

const getAvatarUrl = (avatar) => {
    if (avatar) {
        return avatar.startsWith('http') ? avatar : BASE_URL + avatar
    }
    return ''
}

const maskIdCard = (idCard) => {
    if (!idCard) return '-'
    return idCard.replace(/^(.{6})(.*)(.{4})$/, '$1********$3')
}

const fetchUsers = async () => {
    loading.value = true
    try {
        const params = {
            page: pagination.page,
            pageSize: pagination.pageSize
        }
        if (searchForm.keyword) params.username = searchForm.keyword
        if (searchForm.userType !== null && searchForm.userType !== '') {
            params.userType = searchForm.userType
        }
        
        const res = await getUserList(params)
        if (res.code === 200) {
            userList.value = res.data.users || []
            pagination.total = res.data.total || 0
        }
    } catch (error) {
        console.error('获取用户列表失败:', error)
    } finally {
        loading.value = false
    }
}

const handleSearch = () => {
    pagination.page = 1
    fetchUsers()
}

const resetSearch = () => {
    searchForm.keyword = ''
    searchForm.userType = null
    pagination.page = 1
    fetchUsers()
}

const handleEdit = (row) => {
    Object.assign(userForm, {
        username: row.username,
        phone: row.phone || '',
        userType: row.userType
    })
    dialogVisible.value = true
}

const handleSubmit = async () => {
    if (!userFormRef.value) return
    try {
        const valid = await userFormRef.value.validate()
        if (!valid) return
        
        submitLoading.value = true
        const res = await updateUserByAdmin({
            username: userForm.username,
            phone: userForm.phone,
            userType: userForm.userType
        })
        
        if (res.code === 200) {
            ElMessage.success('修改成功')
            dialogVisible.value = false
            fetchUsers()
        }
    } catch (error) {
        console.error('修改用户失败:', error)
    } finally {
        submitLoading.value = false
    }
}

const handleDelete = (row) => {
    ElMessageBox.confirm(`确定要删除用户「${row.username}」吗？删除后不可恢复！`, '警告', {
        type: 'warning',
        confirmButtonText: '确定删除',
        cancelButtonText: '取消'
    }).then(async () => {
        try {
            const res = await deleteUser(row.username)
            if (res.code === 200) {
                ElMessage.success('删除成功')
                fetchUsers()
            }
        } catch (error) {
            console.error('删除用户失败:', error)
        }
    }).catch(() => {})
}

const handleSizeChange = (size) => {
    pagination.pageSize = size
    fetchUsers()
}

const handlePageChange = (page) => {
    pagination.page = page
    fetchUsers()
}

onMounted(() => {
    if (Number(authUser.value?.userType) !== 1) {
        ElMessage.error('权限不足，无法访问')
        router.replace('/home')
        return
    }
    fetchUsers()
})
</script>

<style scoped>
.user-management-container {
    padding: 20px;
}

.search-card {
    margin-bottom: 20px;
}

.search-form {
    display: flex;
    flex-wrap: wrap;
}

.card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.total-info {
    font-size: 14px;
    color: #909399;
}

.pagination {
    margin-top: 20px;
    justify-content: flex-end;
}
</style>
