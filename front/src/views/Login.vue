<!-- views/Login.vue -->
<template>
    <div class="login-container">
        <div class="login-form">
            <div class="login-header">
                <h2>图书管理系统</h2>
                <p>{{ currentMode === 'login' ? '欢迎登录' : currentMode === 'register' ? '用户注册' : '找回密码' }}</p>
            </div>

            <!-- 登录表单 -->
            <el-form v-if="currentMode === 'login'" ref="loginFormRef" :model="loginForm" :rules="loginRules" class="form-content">
                <el-form-item prop="username">
                    <el-input v-model="loginForm.username" placeholder="用户名" size="large" prefix-icon="User" />
                </el-form-item>
                <el-form-item prop="password">
                    <el-input v-model="loginForm.password" type="password" placeholder="密码" size="large"
                        prefix-icon="Lock" show-password @keyup.enter="handleLogin" />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" size="large" :loading="loading" @click="handleLogin" class="submit-btn">
                        登录
                    </el-button>
                </el-form-item>
                <div class="form-links">
                    <el-link type="primary" @click="currentMode = 'register'">注册账号</el-link>
                    <el-link type="primary" @click="currentMode = 'forgot'">忘记密码</el-link>
                </div>
            </el-form>

            <!-- 注册表单 -->
            <el-form v-else-if="currentMode === 'register'" ref="registerFormRef" :model="registerForm" :rules="registerRules" class="form-content">
                <el-form-item prop="username">
                    <el-input v-model="registerForm.username" placeholder="用户名" size="large" prefix-icon="User" />
                </el-form-item>
                <el-form-item prop="password">
                    <el-input v-model="registerForm.password" type="password" placeholder="密码" size="large"
                        prefix-icon="Lock" show-password />
                </el-form-item>
                <el-form-item prop="confirmPassword">
                    <el-input v-model="registerForm.confirmPassword" type="password" placeholder="确认密码" size="large"
                        prefix-icon="Lock" show-password />
                </el-form-item>
                <el-form-item prop="idCard">
                    <el-input v-model="registerForm.idCard" placeholder="身份证号" size="large" prefix-icon="Postcard" />
                </el-form-item>
                <el-form-item prop="phone">
                    <el-input v-model="registerForm.phone" placeholder="手机号" size="large" prefix-icon="Phone" />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" size="large" :loading="loading" @click="handleRegister" class="submit-btn">
                        注册
                    </el-button>
                </el-form-item>
                <div class="form-links">
                    <el-link type="primary" @click="currentMode = 'login'">返回登录</el-link>
                </div>
            </el-form>

            <!-- 忘记密码表单 -->
            <el-form v-else ref="forgotFormRef" :model="forgotForm" :rules="forgotRules" class="form-content">
                <el-form-item prop="username">
                    <el-input v-model="forgotForm.username" placeholder="用户名" size="large" prefix-icon="User" />
                </el-form-item>
                <el-form-item prop="idCard">
                    <el-input v-model="forgotForm.idCard" placeholder="身份证号" size="large" prefix-icon="Postcard" />
                </el-form-item>
                <el-form-item prop="phone">
                    <el-input v-model="forgotForm.phone" placeholder="手机号" size="large" prefix-icon="Phone" />
                </el-form-item>
                <el-form-item prop="newPassword">
                    <el-input v-model="forgotForm.newPassword" type="password" placeholder="新密码" size="large"
                        prefix-icon="Lock" show-password />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" size="large" :loading="loading" @click="handleForgotPassword" class="submit-btn">
                        重置密码
                    </el-button>
                </el-form-item>
                <div class="form-links">
                    <el-link type="primary" @click="currentMode = 'login'">返回登录</el-link>
                </div>
            </el-form>

            <div class="demo-account" v-if="currentMode === 'login'">
                <p>管理员: admin/admin123</p>
                <p>普通用户: zhangsan/zs123456</p>
            </div>
        </div>
    </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { useAuthStore } from '@/stores/auth'
import { register, forgotPassword } from '@/api'

const router = useRouter()
const authStore = useAuthStore()

const currentMode = ref('login')
const loading = ref(false)
const loginFormRef = ref()
const registerFormRef = ref()
const forgotFormRef = ref()

// 登录表单
const loginForm = reactive({
    username: '',
    password: '',
})

const loginRules = {
    username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
    password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

// 注册表单
const registerForm = reactive({
    username: '',
    password: '',
    confirmPassword: '',
    idCard: '',
    phone: ''
})

const validateConfirmPassword = (rule, value, callback) => {
    if (value !== registerForm.password) {
        callback(new Error('两次输入的密码不一致'))
    } else {
        callback()
    }
}

const registerRules = {
    username: [
        { required: true, message: '请输入用户名', trigger: 'blur' },
        { min: 3, max: 20, message: '用户名长度为3-20个字符', trigger: 'blur' }
    ],
    password: [
        { required: true, message: '请输入密码', trigger: 'blur' },
        { min: 6, max: 20, message: '密码长度为6-20个字符', trigger: 'blur' }
    ],
    confirmPassword: [
        { required: true, message: '请确认密码', trigger: 'blur' },
        { validator: validateConfirmPassword, trigger: 'blur' }
    ],
    idCard: [
        { required: true, message: '请输入身份证号', trigger: 'blur' },
        { pattern: /^\d{17}[\dXx]$/, message: '请输入正确的身份证号', trigger: 'blur' }
    ],
    phone: [
        { required: true, message: '请输入手机号', trigger: 'blur' },
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
    ]
}

// 忘记密码表单
const forgotForm = reactive({
    username: '',
    idCard: '',
    phone: '',
    newPassword: ''
})

const forgotRules = {
    username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
    idCard: [
        { required: true, message: '请输入身份证号', trigger: 'blur' },
        { pattern: /^\d{17}[\dXx]$/, message: '请输入正确的身份证号', trigger: 'blur' }
    ],
    phone: [
        { required: true, message: '请输入手机号', trigger: 'blur' },
        { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
    ],
    newPassword: [
        { required: true, message: '请输入新密码', trigger: 'blur' },
        { min: 6, max: 20, message: '密码长度为6-20个字符', trigger: 'blur' }
    ]
}

// 登录
const handleLogin = async () => {
    if (!loginFormRef.value) return
    try {
        const valid = await loginFormRef.value.validate()
        if (!valid) return
        loading.value = true
        const res = await authStore.login(loginForm)
        if (res.code === 200) {
            ElMessage.success('登录成功')
            router.push('/')
        } else {
            ElMessage.error('用户名或密码错误')
        }
    } catch (error) {
        console.error('登录失败:', error)
        ElMessage.error('登录失败，请检查用户名和密码')
    } finally {
        loading.value = false
    }
}

// 注册
const handleRegister = async () => {
    if (!registerFormRef.value) return
    try {
        const valid = await registerFormRef.value.validate()
        if (!valid) return
        loading.value = true
        const res = await register({
            username: registerForm.username,
            password: registerForm.password,
            idCard: registerForm.idCard,
            phone: registerForm.phone
        })
        if (res.code === 200) {
            ElMessage.success('注册成功，请登录')
            currentMode.value = 'login'
            // 清空注册表单
            Object.assign(registerForm, { username: '', password: '', confirmPassword: '', idCard: '', phone: '' })
        }
    } catch (error) {
        console.error('注册失败:', error)
    } finally {
        loading.value = false
    }
}

// 忘记密码
const handleForgotPassword = async () => {
    if (!forgotFormRef.value) return
    try {
        const valid = await forgotFormRef.value.validate()
        if (!valid) return
        loading.value = true
        const res = await forgotPassword(forgotForm)
        if (res.code === 200) {
            ElMessage.success('密码重置成功，请登录')
            currentMode.value = 'login'
            // 清空表单
            Object.assign(forgotForm, { username: '', idCard: '', phone: '', newPassword: '' })
        }
    } catch (error) {
        console.error('重置密码失败:', error)
    } finally {
        loading.value = false
    }
}
</script>

<style scoped>
.login-container {
    display: flex;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    padding: 20px;
}

.login-form {
    width: 400px;
    padding: 40px;
    background: white;
    border-radius: 10px;
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

.login-header {
    text-align: center;
    margin-bottom: 30px;
}

.login-header h2 {
    color: #333;
    margin-bottom: 10px;
}

.login-header p {
    color: #666;
}

.form-content {
    margin-top: 20px;
}

.submit-btn {
    width: 100%;
    margin-top: 10px;
}

.form-links {
    display: flex;
    justify-content: space-between;
    margin-top: 15px;
}

.demo-account {
    margin-top: 20px;
    padding: 10px;
    background: #f5f7fa;
    border-radius: 4px;
    text-align: center;
    color: #666;
    font-size: 12px;
}
</style>