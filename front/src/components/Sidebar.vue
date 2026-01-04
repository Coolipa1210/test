<!-- components/Sidebar.vue -->
<template>
    <el-aside :width="isCollapse ? '64px' : '200px'" class="sidebar">
        <div class="logo" @click="toggleCollapse">
            <img v-if="!isCollapse" src="@/assets/logo.png" alt="logo" class="logo-img">
            <span v-if="!isCollapse" class="logo-text">图书管理系统</span>
            <el-icon v-else class="collapse-icon">
                <Expand />
            </el-icon>
        </div>

        <el-menu :default-active="activeMenu" :collapse="isCollapse" background-color="#001529" text-color="#bfcbd9"
            active-text-color="#409EFF" router unique-opened class="sidebar-menu">
            <el-menu-item index="/home">
                <el-icon>
                    <House />
                </el-icon>
                <template #title>首页</template>
            </el-menu-item>

            <el-menu-item index="/books">
                <el-icon>
                    <Reading />
                </el-icon>
                <template #title>图书管理</template>
            </el-menu-item>

            <el-menu-item index="/borrows">
                <el-icon>
                    <Collection />
                </el-icon>
                <template #title>借阅管理</template>
            </el-menu-item>

            <el-sub-menu index="statistics" v-if="isAdmin">
                <template #title>
                    <el-icon>
                        <TrendCharts />
                    </el-icon>
                    <span>数据统计</span>
                </template>
                <el-menu-item index="/statistics/book">
                    <el-icon><Reading /></el-icon>
                    <template #title>图书统计</template>
                </el-menu-item>
                <el-menu-item index="/statistics/borrow">
                    <el-icon><DataLine /></el-icon>
                    <template #title>借阅统计</template>
                </el-menu-item>
                <el-menu-item index="/statistics/ranking">
                    <el-icon><Trophy /></el-icon>
                    <template #title>热门排行</template>
                </el-menu-item>
            </el-sub-menu>

            <el-menu-item index="/users" v-if="isAdmin">
                <el-icon>
                    <UserFilled />
                </el-icon>
                <template #title>用户管理</template>
            </el-menu-item>

            <el-sub-menu index="user-menu">
                <template #title>
                    <el-icon>
                        <User />
                    </el-icon>
                    <span>{{ currentUser }}</span>
                </template>
                <el-menu-item index="/profile">
                    <template #title>个人中心</template>
                </el-menu-item>
                <el-menu-item @click="logout">
                    <template #title>退出登录</template>
                </el-menu-item>
            </el-sub-menu>

        </el-menu>
    </el-aside>
</template>

<script setup>
import { ref, computed } from 'vue'
import { storeToRefs } from 'pinia'
import { useRoute, useRouter } from 'vue-router'
import { House, User, UserFilled, Expand, Reading, Collection, TrendCharts, DataLine, Trophy } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useAuthStore } from '@/stores/auth'

const router = useRouter()
const route = useRoute()
const authStore = useAuthStore()
const { user } = storeToRefs(authStore)
const isCollapse = ref(false)
const activeMenu = computed(() => route.path)

const currentUser = computed(() => user.value?.username || '用户')
const isAdmin = computed(() => Number(user.value?.userType) === 1)

const toggleCollapse = () => {
    isCollapse.value = !isCollapse.value
}

const logout = async () => {
    try {
        await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
            confirmButtonText: '确定',
            cancelButtonText: '取消',
            type: 'warning'
        })
        await authStore.logout()
        ElMessage.success('退出成功')
        router.push('/login')
    } catch (error) {
        if (error !== 'cancel') {
            ElMessage.error('退出失败')
        }
    }
}
</script>

<style scoped>
.sidebar {
    background-color: #001529;
    transition: width 0.3s;
    overflow: hidden;
}

.logo {
    height: 60px;
    display: flex;
    align-items: center;
    justify-content: center;
    color: #fff;
    border-bottom: 1px solid #f0f0f0;
    cursor: pointer;
    transition: all 0.3s;
}

.logo:hover {
    background-color: #00284d;
}

.logo-img {
    width: 32px;
    height: 32px;
    margin-right: 8px;
}

.logo-text {
    font-size: 18px;
    font-weight: bold;
}

.collapse-icon {
    font-size: 24px;
}

.sidebar-menu {
    border: none;
    height: calc(100vh - 60px);
}

.sidebar-menu:not(.el-menu--collapse) {
    width: 200px;
}
</style>