package cn.service;

import cn.entity.User;

import java.util.Map;

/**
 * 用户服务接口 - 图书管理系统
 */
public interface BookshopUserService {
    
    /**
     * 用户登录
     * @return 包含用户信息和token的Map，失败返回null
     */
    Map<String, Object> login(String username, String password);
    
    /**
     * 用户注册
     */
    boolean register(User user);
    
    /**
     * 忘记密码 - 重置密码
     */
    boolean forgotPassword(String username, String idCard, String phone, String newPassword);
    
    /**
     * 修改密码
     */
    boolean changePassword(String username, String oldPassword, String newPassword);
    
    /**
     * 获取用户信息
     */
    Map<String, Object> getUserProfile(String username);
    
    /**
     * 检查用户名是否存在
     */
    boolean isUsernameExists(String username);
    
    /**
     * 退出登录
     */
    boolean logout(String token);
    
    /**
     * 获取用户列表（管理员）
     */
    Map<String, Object> getUserList(int page, int pageSize, String username, Integer userType);
    
    /**
     * 获取用户详情
     */
    Map<String, Object> getUserDetail(String username);
    
    /**
     * 修改用户信息
     */
    boolean updateProfile(String username, String phone, String avatar);
    
    /**
     * 管理员修改用户信息
     */
    boolean updateByAdmin(String username, Integer userType, String phone);
    
    /**
     * 删除用户（管理员）
     */
    boolean deleteUser(String username);
}
