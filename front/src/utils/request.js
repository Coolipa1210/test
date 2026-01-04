// utils/request.js
import axios from "axios";
import { ElMessage, ElMessageBox } from "element-plus";
import router from "@/router";

// 创建 axios 实例
const service = axios.create({
    baseURL: "http://localhost:80/bookSystem",
    timeout: 15000,
    headers: {
        "Content-Type": "application/json;charset=UTF-8",
    },
    withCredentials: false,
});

// 请求拦截器
service.interceptors.request.use(
    (config) => {
        // 1. 添加Token到请求头
        const token = localStorage.getItem("token");
        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }

        // 2. 处理FormData类型请求
        if (config.data instanceof FormData) {
            delete config.headers["Content-Type"];
        }

        // 3. 添加请求时间戳（防止缓存）
        if (config.method === 'get') {
            config.params = {
                ...config.params,
                _t: Date.now()
            };
        }

        // 4. 请求日志（开发环境）
        if (process.env.NODE_ENV === 'development') {
            console.log(`[Request] ${config.method?.toUpperCase()} ${config.url}`, config.data || config.params || '');
        }

        return config;
    },
    (error) => {
        console.error('[Request Error]', error);
        return Promise.reject(error);
    }
);

// 响应拦截器
service.interceptors.response.use(
    (response) => {
        const res = response.data;

        // 响应日志（开发环境）
        if (process.env.NODE_ENV === 'development') {
            console.log(`[Response] ${response.config.url}`, res);
        }

        // 业务状态码处理
        if (res.code !== undefined && res.code !== 200 && res.code !== 0) {
            ElMessage.error(res.message || "请求失败");

            // 401: Token无效或过期
            if (res.code === 401) {
                handleUnauthorized();
            }
            // 403: 权限不足
            if (res.code === 403) {
                ElMessage.error("权限不足，无法访问");
            }

            return Promise.reject(new Error(res.message || "Error"));
        }

        return res;
    },
    (error) => {
        // HTTP状态码错误处理
        if (error.response) {
            const status = error.response.status;
            switch (status) {
                case 401:
                    handleUnauthorized();
                    break;
                case 403:
                    ElMessage.error("权限不足，无法访问");
                    break;
                case 404:
                    ElMessage.error("请求的资源不存在");
                    break;
                case 500:
                    ElMessage.error("服务器内部错误");
                    break;
                default:
                    ElMessage.error(error.response.data?.message || "请求失败");
            }
        } else if (error.code === 'ECONNABORTED') {
            ElMessage.error("请求超时，请稍后重试");
        } else if (!window.navigator.onLine) {
            ElMessage.error("网络连接已断开");
        } else {
            ElMessage.error("网络错误，请稍后重试");
        }

        return Promise.reject(error);
    }
);

/**
 * 处理未授权（Token失效）
 */
let isShowingLoginDialog = false;
function handleUnauthorized() {
    // 如果已经在登录页面，不弹窗
    if (window.location.pathname === '/login' || window.location.hash.includes('/login')) {
        return;
    }

    if (isShowingLoginDialog) return;
    isShowingLoginDialog = true;

    // 清除本地存储
    localStorage.removeItem("token");
    localStorage.removeItem("user");

    ElMessageBox.confirm("登录状态已过期，请重新登录", "提示", {
        confirmButtonText: "重新登录",
        cancelButtonText: "取消",
        type: "warning"
    }).then(() => {
        router.push("/login");
    }).catch(() => {
        router.push("/login");
    }).finally(() => {
        isShowingLoginDialog = false;
    });
}

export default service;
