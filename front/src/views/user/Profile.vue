<!-- views/user/Profile.vue -->
<template>
    <div class="profile-container">
        <!-- 用户信息卡片 -->
        <el-card class="info-card">
            <template #header>
                <div class="card-header">
                    <span>个人信息</span>
                    <el-button type="primary" size="small" @click="showEditDialog">编辑资料</el-button>
                </div>
            </template>
            <div class="user-info-wrapper">
                <!-- 头像区域 -->
                <div class="avatar-section">
                    <el-upload
                        class="avatar-uploader"
                        :show-file-list="false"
                        :before-upload="beforeAvatarUpload"
                        :http-request="handleAvatarUpload"
                    >
                        <el-avatar :size="120" :src="avatarUrl" class="avatar">
                            <el-icon :size="40"><User /></el-icon>
                        </el-avatar>
                        <div class="avatar-hover">
                            <el-icon><Camera /></el-icon>
                            <span>更换头像</span>
                        </div>
                    </el-upload>
                    <div class="avatar-tip">点击头像更换（支持jpg/png，最大2MB）</div>
                </div>
                <!-- 信息区域 -->
                <div class="info-section">
                    <el-descriptions :column="1" border>
                        <el-descriptions-item label="用户名">{{ userInfo.username }}</el-descriptions-item>
                        <el-descriptions-item label="用户类型">
                            <el-tag :type="userInfo.userType === 1 ? 'danger' : 'primary'">
                                {{ userInfo.userType === 1 ? '管理员' : '普通用户' }}
                            </el-tag>
                        </el-descriptions-item>
                        <el-descriptions-item label="手机号">{{ userInfo.phone || '-' }}</el-descriptions-item>
                        <el-descriptions-item label="身份证号">{{ maskIdCard(userInfo.idCard) }}</el-descriptions-item>
                        <el-descriptions-item label="注册日期">{{ userInfo.registerDate || '-' }}</el-descriptions-item>
                        <el-descriptions-item label="当前借阅">{{ userInfo.currentBorrowCount || 0 }} / {{ userInfo.maxBorrowLimit || 5 }} 本</el-descriptions-item>
                        <el-descriptions-item label="累计借阅">{{ userInfo.totalBorrowCount || 0 }} 次</el-descriptions-item>
                    </el-descriptions>
                </div>
            </div>
        </el-card>

        <!-- 修改密码卡片 -->
        <el-card header="修改密码" class="password-card">
            <el-form ref="passwordFormRef" :model="passwordForm" :rules="passwordRules" label-width="100px" style="max-width: 500px">
                <el-form-item label="原密码" prop="oldPassword">
                    <el-input v-model="passwordForm.oldPassword" type="password" placeholder="请输入原密码" show-password />
                </el-form-item>
                <el-form-item label="新密码" prop="newPassword">
                    <el-input v-model="passwordForm.newPassword" type="password" placeholder="请输入新密码" show-password />
                </el-form-item>
                <el-form-item label="确认新密码" prop="confirmPassword">
                    <el-input v-model="passwordForm.confirmPassword" type="password" placeholder="请再次输入新密码" show-password />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" :loading="loading" @click="handleChangePassword">确认修改</el-button>
                    <el-button @click="resetForm">重置</el-button>
                </el-form-item>
            </el-form>
        </el-card>

        <!-- 编辑资料对话框 -->
        <el-dialog v-model="editDialogVisible" title="编辑资料" width="450px">
            <el-form ref="editFormRef" :model="editForm" :rules="editRules" label-width="80px">
                <el-form-item label="手机号" prop="phone">
                    <el-input v-model="editForm.phone" placeholder="请输入手机号" maxlength="11" />
                </el-form-item>
            </el-form>
            <template #footer>
                <el-button @click="editDialogVisible = false">取消</el-button>
                <el-button type="primary" :loading="editLoading" @click="handleEditSubmit">保存</el-button>
            </template>
        </el-dialog>
    </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { User, Camera } from '@element-plus/icons-vue'
import { changePassword, getUserProfile, updateUserProfile, uploadAvatar } from '@/api'

const BASE_URL = 'http://localhost:80/bookSystem'

const loading = ref(false)
const passwordFormRef = ref()
const editFormRef = ref()
const editDialogVisible = ref(false)
const editLoading = ref(false)

const userInfo = reactive({
    username: '',
    userType: 0,
    registerDate: '',
    phone: '',
    idCard: '',
    avatar: '',
    currentBorrowCount: 0,
    totalBorrowCount: 0,
    maxBorrowLimit: 5
})

const avatarUrl = computed(() => {
    if (userInfo.avatar) {
        return userInfo.avatar.startsWith('http') ? userInfo.avatar : BASE_URL + userInfo.avatar
    }
    return ''
})

const editForm = reactive({
    phone: ''
})

const editRules = {
    phone: [
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
    ]
}

const passwordForm = reactive({
    oldPassword: '',
    newPassword: '',
    confirmPassword: ''
})

const validateConfirmPassword = (rule, value, callback) => {
    if (value !== passwordForm.newPassword) {
        callback(new Error('两次输入的密码不一致'))
    } else {
        callback()
    }
}

const passwordRules = {
    oldPassword: [
        { required: true, message: '请输入原密码', trigger: 'blur' }
    ],
    newPassword: [
        { required: true, message: '请输入新密码', trigger: 'blur' },
        { min: 6, max: 20, message: '密码长度为6-20个字符', trigger: 'blur' }
    ],
    confirmPassword: [
        { required: true, message: '请确认新密码', trigger: 'blur' },
        { validator: validateConfirmPassword, trigger: 'blur' }
    ]
}

// 身份证号码脱敏
const maskIdCard = (idCard) => {
    if (!idCard) return '-'
    return idCard.replace(/^(.{6})(.*)(.{4})$/, '$1********$3')
}

const fetchUserProfile = async () => {
    try {
        const res = await getUserProfile()
        if (res.code === 200 && res.data) {
            Object.assign(userInfo, res.data)
        }
    } catch (error) {
        console.error('获取用户信息失败:', error)
        const localUser = JSON.parse(localStorage.getItem('user') || '{}')
        Object.assign(userInfo, localUser)
    }
}

// 头像上传前校验
const beforeAvatarUpload = (file) => {
    const isImage = ['image/jpeg', 'image/png', 'image/jpg', 'image/gif'].includes(file.type)
    const isLt2M = file.size / 1024 / 1024 < 2

    if (!isImage) {
        ElMessage.error('头像只能是 JPG/PNG/GIF 格式!')
        return false
    }
    if (!isLt2M) {
        ElMessage.error('头像大小不能超过 2MB!')
        return false
    }
    return true
}

// 上传头像
const handleAvatarUpload = async (options) => {
    try {
        const res = await uploadAvatar(options.file)
        if (res.code === 200) {
            userInfo.avatar = res.data.url
            // 更新用户信息中的头像
            await updateUserProfile({ avatar: res.data.url })
            ElMessage.success('头像上传成功')
            // 更新本地存储
            const localUser = JSON.parse(localStorage.getItem('user') || '{}')
            localUser.avatar = res.data.url
            localStorage.setItem('user', JSON.stringify(localUser))
        }
    } catch (error) {
        console.error('头像上传失败:', error)
    }
}

// 显示编辑对话框
const showEditDialog = () => {
    editForm.phone = userInfo.phone || ''
    editDialogVisible.value = true
}

// 提交编辑
const handleEditSubmit = async () => {
    if (!editFormRef.value) return
    try {
        const valid = await editFormRef.value.validate()
        if (!valid) return
        editLoading.value = true
        const res = await updateUserProfile({
            phone: editForm.phone
        })
        if (res.code === 200) {
            userInfo.phone = editForm.phone
            editDialogVisible.value = false
            ElMessage.success('资料修改成功')
        }
    } catch (error) {
        console.error('修改资料失败:', error)
    } finally {
        editLoading.value = false
    }
}

const handleChangePassword = async () => {
    if (!passwordFormRef.value) return
    try {
        const valid = await passwordFormRef.value.validate()
        if (!valid) return
        loading.value = true
        const res = await changePassword({
            oldPassword: passwordForm.oldPassword,
            newPassword: passwordForm.newPassword
        })
        if (res.code === 200) {
            ElMessage.success('密码修改成功')
            resetForm()
        }
    } catch (error) {
        console.error('修改密码失败:', error)
    } finally {
        loading.value = false
    }
}

const resetForm = () => {
    passwordForm.oldPassword = ''
    passwordForm.newPassword = ''
    passwordForm.confirmPassword = ''
    passwordFormRef.value?.resetFields()
}

onMounted(() => {
    fetchUserProfile()
})
</script>

<style scoped>
.profile-container {
    padding: 20px;
}

.info-card {
    margin-bottom: 20px;
}

.card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.user-info-wrapper {
    display: flex;
    gap: 40px;
}

.avatar-section {
    display: flex;
    flex-direction: column;
    align-items: center;
}

.avatar-uploader {
    position: relative;
    cursor: pointer;
}

.avatar-uploader .avatar {
    border: 3px solid #e4e7ed;
    transition: all 0.3s;
}

.avatar-uploader:hover .avatar {
    border-color: #409eff;
}

.avatar-hover {
    position: absolute;
    top: 0;
    left: 0;
    width: 120px;
    height: 120px;
    border-radius: 50%;
    background: rgba(0, 0, 0, 0.5);
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    color: #fff;
    font-size: 12px;
    opacity: 0;
    transition: opacity 0.3s;
}

.avatar-uploader:hover .avatar-hover {
    opacity: 1;
}

.avatar-hover .el-icon {
    font-size: 24px;
    margin-bottom: 5px;
}

.avatar-tip {
    margin-top: 10px;
    font-size: 12px;
    color: #909399;
}

.info-section {
    flex: 1;
}

.password-card {
    margin-bottom: 20px;
}
</style>
