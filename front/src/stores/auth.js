// stores/auth.js
import { defineStore } from "pinia";
import { ref, computed } from "vue";
import { login as loginApi, logout as logoutApi } from "@/api";

export const useAuthStore = defineStore("auth", () => {
    const token = ref(localStorage.getItem("token") || "");
    const user = ref(JSON.parse(localStorage.getItem("user") || "null"));
    const isLoggedIn = computed(() => !!token.value);
    //console.log("isLoggedIn:", isLoggedIn.value);
    const login = async (loginData) => {
        try {
            const res = await loginApi(loginData);            
            if (res.code === 200) {
                token.value = res.data.token;
                user.value = {
                    username: res.data.username,
                    userType: res.data.userType,
                    registerDate: res.data.registerDate,
                    avatar: res.data.avatar || null
                };
                localStorage.setItem("token", token.value);
                localStorage.setItem("user", JSON.stringify(user.value));
                return Promise.resolve(res);
            }
        } catch (error) {
            return Promise.reject(error);
        }
    };

    const updateAvatar = (avatarUrl) => {
        if (user.value) {
            user.value.avatar = avatarUrl;
            localStorage.setItem("user", JSON.stringify(user.value));
        }
    };

    const logout = async () => {
        try {
            const res = await logoutApi();

            if (res.code === 200) {
                token.value = "";
                user.value = null;
                localStorage.removeItem("token");
                localStorage.removeItem("user");
            }
            return Promise.resolve(res);

        } catch (error) {
            console.error("退出接口调用失败:", error);
        } finally {
            token.value = "";
            user.value = null;
            localStorage.removeItem("token");
            localStorage.removeItem("user");
        }
    };

    return {
        token,
        user,
        isLoggedIn,
        login,
        logout,
        updateAvatar,
    };
});
