package cn.dao.userDao;

import cn.entity.User;
import java.util.List;

/**
 * 用户数据访问接口 - 图书管理系统
 */
public interface UserDao {
    
    /**
     * 用户登录验证
     */
    User login(String username, String password);
    
    /**
     * 根据用户名查询用户
     */
    User findByUsername(String username);
    
    /**
     * 添加用户
     */
    boolean add(User user);
    
    /**
     * 更新密码
     */
    boolean updatePassword(String username, String newPassword);
    
    /**
     * 身份验证（用于忘记密码）
     */
    User verifyIdentity(String username, String idCard, String phone);
    
    /**
     * 获取所有用户
     */
    List<User> findAll();
    
    /**
     * 获取用户总数
     */
    int getTotal();
    
    /**
     * 获取活跃用户数（有借阅记录的用户）
     */
    int getActiveUserCount();

    List<User> findPage(int page, int pageSize, String usernameLike, Integer userType);

    int getTotal(String usernameLike, Integer userType);

    boolean updateProfile(String username, String phone, String avatar);

    boolean updateByAdmin(String username, Integer userType, String phone);

    boolean deleteByUsername(String username);
}
