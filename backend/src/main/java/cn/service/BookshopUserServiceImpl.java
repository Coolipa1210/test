package cn.service;

import cn.dao.borrowRecordDao.BorrowRecordDao;
import cn.dao.borrowRecordDao.impl.BorrowRecordDaoImpl;
import cn.dao.userDao.UserDao;
import cn.dao.userDao.impl.UserDaoImpl;
import cn.entity.User;
import cn.utils.JwtUtil;

import java.sql.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户服务实现类 - 图书管理系统
 */
public class BookshopUserServiceImpl implements BookshopUserService {
    
    private UserDao userDao = new UserDaoImpl();
    private BorrowRecordDao borrowRecordDao = new BorrowRecordDaoImpl();
    
    // 最大借阅限制
    private static final int MAX_BORROW_LIMIT = 5;

    @Override
    public Map<String, Object> login(String username, String password) {
        User user = userDao.login(username, password);
        if (user != null) {
            Map<String, Object> result = new HashMap<>();
            result.put("username", user.getUsername());
            result.put("userType", user.getUserType());
            result.put("registerDate", user.getRegisterDate() != null ? user.getRegisterDate().toString() : null);
            result.put("avatar", user.getAvatar());
            // 生成JWT token
            String token = JwtUtil.generateToken(user.getUsername(), user.getUserType());
            result.put("token", token);
            return result;
        }
        return null;
    }

    @Override
    public boolean register(User user) {
        // 检查用户名是否已存在
        if (userDao.findByUsername(user.getUsername()) != null) {
            return false;
        }
        // 设置默认值
        if (user.getUserType() == null) {
            user.setUserType(0); // 默认普通用户
        }
        if (user.getRegisterDate() == null) {
            user.setRegisterDate(new Date(System.currentTimeMillis()));
        }
        return userDao.add(user);
    }

    @Override
    public boolean forgotPassword(String username, String idCard, String phone, String newPassword) {
        // 验证身份
        User user = userDao.verifyIdentity(username, idCard, phone);
        if (user != null) {
            return userDao.updatePassword(username, newPassword);
        }
        return false;
    }

    @Override
    public boolean changePassword(String username, String oldPassword, String newPassword) {
        // 验证旧密码
        User user = userDao.login(username, oldPassword);
        if (user != null) {
            return userDao.updatePassword(username, newPassword);
        }
        return false;
    }

    @Override
    public Map<String, Object> getUserProfile(String username) {
        User user = userDao.findByUsername(username);
        if (user != null) {
            Map<String, Object> profile = new HashMap<>();
            profile.put("username", user.getUsername());
            profile.put("idCard", user.getIdCard());
            profile.put("phone", user.getPhone());
            profile.put("userType", user.getUserType());
            profile.put("registerDate", user.getRegisterDate() != null ? user.getRegisterDate().toString() : null);
            profile.put("avatar", user.getAvatar());
            // 获取当前借阅数量
            int currentBorrowCount = borrowRecordDao.getCurrentBorrowCount(username);
            profile.put("currentBorrowCount", currentBorrowCount);
            profile.put("totalBorrowCount", borrowRecordDao.getTotalByUsername(username, null, null, null));
            profile.put("maxBorrowLimit", MAX_BORROW_LIMIT);
            return profile;
        }
        return null;
    }

    @Override
    public boolean isUsernameExists(String username) {
        return userDao.findByUsername(username) != null;
    }

    @Override
    public boolean logout(String token) {
        // 简单实现，实际可以将token加入黑名单
        return true;
    }

    @Override
    public Map<String, Object> getUserList(int page, int pageSize, String username, Integer userType) {
        Map<String, Object> result = new HashMap<>();
        List<User> users = userDao.findPage(page, pageSize, username, userType);
        int total = userDao.getTotal(username, userType);
        
        List<Map<String, Object>> userList = new ArrayList<>();
        for (User user : users) {
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("username", user.getUsername());
            userMap.put("idCard", user.getIdCard());
            userMap.put("phone", user.getPhone());
            userMap.put("userType", user.getUserType());
            userMap.put("registerDate", user.getRegisterDate() != null ? user.getRegisterDate().toString() : null);
            userMap.put("avatar", user.getAvatar());
            userMap.put("borrowCount", borrowRecordDao.getCurrentBorrowCount(user.getUsername()));
            userList.add(userMap);
        }
        
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);
        result.put("users", userList);
        return result;
    }

    @Override
    public Map<String, Object> getUserDetail(String username) {
        User user = userDao.findByUsername(username);
        if (user != null) {
            Map<String, Object> detail = new HashMap<>();
            detail.put("username", user.getUsername());
            detail.put("idCard", user.getIdCard());
            detail.put("phone", user.getPhone());
            detail.put("userType", user.getUserType());
            detail.put("registerDate", user.getRegisterDate() != null ? user.getRegisterDate().toString() : null);
            detail.put("avatar", user.getAvatar());
            int currentBorrowCount = borrowRecordDao.getCurrentBorrowCount(username);
            detail.put("currentBorrowCount", currentBorrowCount);
            detail.put("totalBorrowCount", borrowRecordDao.getTotalByUsername(username, null, null, null));
            detail.put("maxBorrowLimit", MAX_BORROW_LIMIT);
            return detail;
        }
        return null;
    }

    @Override
    public boolean updateProfile(String username, String phone, String avatar) {
        return userDao.updateProfile(username, phone, avatar);
    }

    @Override
    public boolean updateByAdmin(String username, Integer userType, String phone) {
        return userDao.updateByAdmin(username, userType, phone);
    }

    @Override
    public boolean deleteUser(String username) {
        return userDao.deleteByUsername(username);
    }
}
