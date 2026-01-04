// api/index.js - 图书管理系统API接口
import request from "../utils/request";

// ==================== 用户模块 ====================

// 用户登录
export const login = (data) => {
    return request({
        url: "/user/login",
        method: "post",
        data,
    });
};

// 用户注册
export const register = (data) => {
    return request({
        url: "/user/register",
        method: "post",
        data,
    });
};

// 忘记密码
export const forgotPassword = (data) => {
    return request({
        url: "/user/forgot-password",
        method: "post",
        data,
    });
};

// 修改密码
export const changePassword = (data) => {
    return request({
        url: "/user/change-password",
        method: "put",
        data,
    });
};

// 获取当前用户信息
export const getUserProfile = () => {
    return request({
        url: "/user/profile",
        method: "get",
    });
};

// 退出登录
export const logout = () => {
    return request({
        url: "/user/logout",
        method: "post",
    });
};

// ==================== 图书管理模块 ====================

// 获取图书列表（分页）
export const getBookList = (params) => {
    return request({
        url: "/book/list",
        method: "get",
        params,
    });
};

// 图书搜索
export const searchBooks = (params) => {
    return request({
        url: "/book/search",
        method: "get",
        params,
    });
};

// 按分类查询图书
export const getBooksByCategory = (category, params) => {
    return request({
        url: `/book/category/${encodeURIComponent(category)}`,
        method: "get",
        params,
    });
};

// 获取图书详情
export const getBookDetail = (bookId) => {
    return request({
        url: `/book/${bookId}`,
        method: "get",
    });
};

// 添加图书（管理员）
export const addBook = (data) => {
    return request({
        url: "/admin/book",
        method: "post",
        data,
    });
};

// 修改图书（管理员）
export const updateBook = (data) => {
    return request({
        url: "/admin/book",
        method: "put",
        data,
    });
};

// 删除图书（管理员）
export const deleteBook = (bookId) => {
    return request({
        url: `/admin/book/${bookId}`,
        method: "delete",
    });
};

// ==================== 借阅管理模块 ====================

// 借阅图书
export const borrowBook = (data) => {
    return request({
        url: "/borrow",
        method: "post",
        data,
    });
};

// 归还图书
export const returnBook = (data) => {
    return request({
        url: "/borrow/return",
        method: "put",
        data,
    });
};

// 查询借阅记录
export const getBorrowRecords = (params) => {
    return request({
        url: "/borrow/records",
        method: "get",
        params,
    });
};

// 查询当前借阅
export const getCurrentBorrows = (params) => {
    return request({
        url: "/borrow/current",
        method: "get",
        params,
    });
};

// ==================== 数据统计模块 ====================

// 图书统计
export const getBookStatistics = () => {
    return request({
        url: "/statistics/book",
        method: "get",
    });
};

// 借阅统计
export const getBorrowStatistics = (params) => {
    return request({
        url: "/statistics/borrow",
        method: "get",
        params,
    });
};

// 用户统计
export const getUserStatistics = () => {
    return request({
        url: "/statistics/user",
        method: "get",
    });
};

// 热门排行
export const getRanking = (params) => {
    return request({
        url: "/statistics/ranking",
        method: "get",
        params,
    });
};

// ==================== 公共接口 ====================

// 获取图书分类列表
export const getCategories = () => {
    return request({
        url: "/categories",
        method: "get",
    });
};

// ==================== 用户管理模块（管理员）====================

// 获取用户列表（管理员）
export const getUserList = (params) => {
    return request({
        url: "/admin/user/list",
        method: "get",
        params,
    });
};

// 获取用户详情
export const getUserDetail = (username) => {
    return request({
        url: `/user/${username}`,
        method: "get",
    });
};

// 修改用户个人信息
export const updateUserProfile = (data) => {
    return request({
        url: "/user/profile",
        method: "put",
        data,
    });
};

// 管理员修改用户信息
export const updateUserByAdmin = (data) => {
    return request({
        url: "/admin/user",
        method: "put",
        data,
    });
};

// 管理员删除用户
export const deleteUser = (username) => {
    return request({
        url: `/admin/user/${username}`,
        method: "delete",
    });
};

// ==================== 文件上传模块 ====================

// 上传用户头像
export const uploadAvatar = (file, username = null) => {
    const formData = new FormData();
    formData.append("file", file);
    if (username) {
        formData.append("username", username);
    }
    return request({
        url: "/upload/avatar",
        method: "post",
        data: formData,
    });
};

// 上传图书封面
export const uploadBookCover = (file, bookId = null) => {
    const formData = new FormData();
    formData.append("file", file);
    if (bookId) {
        formData.append("bookId", bookId);
    }
    return request({
        url: "/upload/book-cover",
        method: "post",
        data: formData,
    });
};

// 批量上传文件
export const batchUpload = (files, type) => {
    const formData = new FormData();
    files.forEach(file => {
        formData.append("files", file);
    });
    formData.append("type", type);
    return request({
        url: "/upload/batch",
        method: "post",
        data: formData,
    });
};

// 获取文件列表
export const getFileList = (params) => {
    return request({
        url: "/upload/files",
        method: "get",
        params,
    });
};

// 删除文件
export const deleteFile = (filename) => {
    return request({
        url: `/upload/${filename}`,
        method: "delete",
    });
};
