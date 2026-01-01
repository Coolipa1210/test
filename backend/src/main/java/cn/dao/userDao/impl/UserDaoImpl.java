package cn.dao.userDao.impl;

import cn.dao.userDao.UserDao;
import cn.entity.User;
import cn.utils.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * 用户数据访问实现类
 */
public class UserDaoImpl implements UserDao {

    @Override
    public User login(String username, String password) {
        User user = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                user = mapResultSetToUser(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public User findByUsername(String username) {
        User user = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM user WHERE username = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            if (rs.next()) {
                user = mapResultSetToUser(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public boolean add(User user) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "INSERT INTO user (username, password, id_card, phone, user_type, register_date) VALUES (?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getIdCard());
            ps.setString(4, user.getPhone());
            ps.setInt(5, user.getUserType() != null ? user.getUserType() : 0);
            ps.setDate(6, user.getRegisterDate() != null ? user.getRegisterDate() : new java.sql.Date(System.currentTimeMillis()));
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updatePassword(String username, String newPassword) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "UPDATE user SET password = ? WHERE username = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, newPassword);
            ps.setString(2, username);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public User verifyIdentity(String username, String idCard, String phone) {
        User user = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM user WHERE username = ? AND id_card = ? AND phone = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, idCard);
            ps.setString(3, phone);
            rs = ps.executeQuery();
            if (rs.next()) {
                user = mapResultSetToUser(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }

    @Override
    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM user";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToUser(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int getTotal() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM user";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int getActiveUserCount() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(DISTINCT username) FROM borrow_record";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public List<User> findPage(int page, int pageSize, String usernameLike, Integer userType) {
        List<User> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("SELECT * FROM user WHERE 1=1");
            if (usernameLike != null && !usernameLike.isEmpty()) {
                sql.append(" AND username LIKE ?");
            }
            if (userType != null) {
                sql.append(" AND user_type = ?");
            }
            sql.append(" ORDER BY register_date DESC LIMIT ?, ?");
            ps = conn.prepareStatement(sql.toString());
            int index = 1;
            if (usernameLike != null && !usernameLike.isEmpty()) {
                ps.setString(index++, "%" + usernameLike + "%");
            }
            if (userType != null) {
                ps.setInt(index++, userType);
            }
            ps.setInt(index++, (page - 1) * pageSize);
            ps.setInt(index, pageSize);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToUser(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int getTotal(String usernameLike, Integer userType) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM user WHERE 1=1");
            if (usernameLike != null && !usernameLike.isEmpty()) {
                sql.append(" AND username LIKE ?");
            }
            if (userType != null) {
                sql.append(" AND user_type = ?");
            }
            ps = conn.prepareStatement(sql.toString());
            int index = 1;
            if (usernameLike != null && !usernameLike.isEmpty()) {
                ps.setString(index++, "%" + usernameLike + "%");
            }
            if (userType != null) {
                ps.setInt(index, userType);
            }
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public boolean updateProfile(String username, String phone, String avatar) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("UPDATE user SET ");
            boolean hasPhone = phone != null && !phone.isEmpty();
            boolean hasAvatar = avatar != null && !avatar.isEmpty();
            if (hasPhone) {
                sql.append("phone = ?");
            }
            if (hasAvatar) {
                if (hasPhone) sql.append(", ");
                sql.append("avatar = ?");
            }
            sql.append(" WHERE username = ?");
            ps = conn.prepareStatement(sql.toString());
            int index = 1;
            if (hasPhone) {
                ps.setString(index++, phone);
            }
            if (hasAvatar) {
                ps.setString(index++, avatar);
            }
            ps.setString(index, username);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean updateByAdmin(String username, Integer userType, String phone) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("UPDATE user SET ");
            List<Object> params = new ArrayList<>();
            boolean first = true;
            if (userType != null) {
                sql.append("user_type = ?");
                params.add(userType);
                first = false;
            }
            if (phone != null && !phone.isEmpty()) {
                if (!first) sql.append(", ");
                sql.append("phone = ?");
                params.add(phone);
            }
            sql.append(" WHERE username = ?");
            params.add(username);
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof Integer) {
                    ps.setInt(i + 1, (Integer) param);
                } else {
                    ps.setString(i + 1, (String) param);
                }
            }
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteByUsername(String username) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "DELETE FROM user WHERE username = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * 将ResultSet映射为User对象
     */
    private User mapResultSetToUser(ResultSet rs) throws Exception {
        User user = new User();
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setIdCard(rs.getString("id_card"));
        user.setPhone(rs.getString("phone"));
        user.setUserType(rs.getInt("user_type"));
        user.setRegisterDate(rs.getDate("register_date"));
        user.setAvatar(rs.getString("avatar"));
        return user;
    }
}
