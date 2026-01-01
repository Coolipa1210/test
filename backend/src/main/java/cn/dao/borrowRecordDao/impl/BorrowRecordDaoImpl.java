package cn.dao.borrowRecordDao.impl;

import cn.dao.borrowRecordDao.BorrowRecordDao;
import cn.entity.BorrowRecord;
import cn.utils.DBUtils;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 借阅记录数据访问实现类
 */
public class BorrowRecordDaoImpl implements BorrowRecordDao {

    @Override
    public boolean add(BorrowRecord record) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "INSERT INTO borrow_record (record_id, username, book_id, borrow_date, return_date, status) VALUES (?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, record.getRecordId());
            ps.setString(2, record.getUsername());
            ps.setString(3, record.getBookId());
            ps.setDate(4, record.getBorrowDate());
            ps.setDate(5, record.getReturnDate());
            ps.setInt(6, record.getStatus() != null ? record.getStatus() : 0);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public BorrowRecord findByRecordId(String recordId) {
        BorrowRecord record = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT br.*, b.book_name, b.cover_image FROM borrow_record br " +
                        "LEFT JOIN book b ON br.book_id = b.book_id WHERE br.record_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, recordId);
            rs = ps.executeQuery();
            if (rs.next()) {
                record = mapResultSetToBorrowRecord(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return record;
    }

    @Override
    public boolean returnBook(String recordId, Date actualReturnDate) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "UPDATE borrow_record SET status = 1, actual_return_date = ? WHERE record_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setDate(1, actualReturnDate);
            ps.setString(2, recordId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<BorrowRecord> findByUsername(String username, Integer status, Date startDate, Date endDate, int pageNum, int pageSize) {
        List<BorrowRecord> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder(
                "SELECT br.*, b.book_name, b.cover_image FROM borrow_record br " +
                "LEFT JOIN book b ON br.book_id = b.book_id WHERE br.username = ?");
            List<Object> params = new ArrayList<>();
            params.add(username);
            
            if (status != null) {
                sql.append(" AND br.status = ?");
                params.add(status);
            }
            if (startDate != null) {
                sql.append(" AND br.borrow_date >= ?");
                params.add(startDate);
            }
            if (endDate != null) {
                sql.append(" AND br.borrow_date <= ?");
                params.add(endDate);
            }
            sql.append(" ORDER BY br.borrow_date DESC LIMIT ?, ?");
            params.add((pageNum - 1) * pageSize);
            params.add(pageSize);
            
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToBorrowRecord(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int getTotalByUsername(String username, Integer status, Date startDate, Date endDate) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM borrow_record WHERE username = ?");
            List<Object> params = new ArrayList<>();
            params.add(username);
            
            if (status != null) {
                sql.append(" AND status = ?");
                params.add(status);
            }
            if (startDate != null) {
                sql.append(" AND borrow_date >= ?");
                params.add(startDate);
            }
            if (endDate != null) {
                sql.append(" AND borrow_date <= ?");
                params.add(endDate);
            }
            
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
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
    public List<BorrowRecord> findCurrentByUsername(String username) {
        List<BorrowRecord> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT br.*, b.book_name, b.cover_image FROM borrow_record br " +
                        "LEFT JOIN book b ON br.book_id = b.book_id " +
                        "WHERE br.username = ? AND br.status IN (0, 2) ORDER BY br.borrow_date DESC";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToBorrowRecord(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<BorrowRecord> findAll(Integer status, Date startDate, Date endDate, int pageNum, int pageSize) {
        List<BorrowRecord> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder(
                "SELECT br.*, b.book_name, b.cover_image FROM borrow_record br " +
                "LEFT JOIN book b ON br.book_id = b.book_id WHERE 1=1");
            List<Object> params = new ArrayList<>();
            
            if (status != null) {
                sql.append(" AND br.status = ?");
                params.add(status);
            }
            if (startDate != null) {
                sql.append(" AND br.borrow_date >= ?");
                params.add(startDate);
            }
            if (endDate != null) {
                sql.append(" AND br.borrow_date <= ?");
                params.add(endDate);
            }
            sql.append(" ORDER BY br.borrow_date DESC LIMIT ?, ?");
            params.add((pageNum - 1) * pageSize);
            params.add(pageSize);
            
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToBorrowRecord(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int getTotal(Integer status, Date startDate, Date endDate) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM borrow_record WHERE 1=1");
            List<Object> params = new ArrayList<>();
            
            if (status != null) {
                sql.append(" AND status = ?");
                params.add(status);
            }
            if (startDate != null) {
                sql.append(" AND borrow_date >= ?");
                params.add(startDate);
            }
            if (endDate != null) {
                sql.append(" AND borrow_date <= ?");
                params.add(endDate);
            }
            
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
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
    public boolean isBookBorrowed(String bookId) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM borrow_record WHERE book_id = ? AND status IN (0, 2)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, bookId);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public int getCurrentBorrowCount(String username) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM borrow_record WHERE username = ? AND status IN (0, 2)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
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
    public String generateNewRecordId() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT MAX(CAST(SUBSTRING(record_id, 2) AS UNSIGNED)) as maxId FROM borrow_record";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return String.format("R%03d", maxId + 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "R001";
    }

    @Override
    public int getTodayBorrowCount() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM borrow_record WHERE DATE(borrow_date) = CURDATE()";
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
    public int getMonthBorrowCount() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM borrow_record WHERE YEAR(borrow_date) = YEAR(CURDATE()) AND MONTH(borrow_date) = MONTH(CURDATE())";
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
    public int getYearBorrowCount() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM borrow_record WHERE YEAR(borrow_date) = YEAR(CURDATE())";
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
    public List<Map<String, Object>> getMonthlyTrend() {
        List<Map<String, Object>> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT DATE_FORMAT(borrow_date, '%Y-%m') as month, COUNT(*) as count " +
                        "FROM borrow_record " +
                        "WHERE borrow_date >= DATE_SUB(CURDATE(), INTERVAL 12 MONTH) " +
                        "GROUP BY DATE_FORMAT(borrow_date, '%Y-%m') " +
                        "ORDER BY month";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("month", rs.getString("month"));
                map.put("count", rs.getInt("count"));
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> getTopBorrowers(int limit) {
        List<Map<String, Object>> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT username, COUNT(*) as borrowCount, " +
                        "SUM(CASE WHEN status = 1 THEN 1 ELSE 0 END) as totalBorrowed " +
                        "FROM borrow_record GROUP BY username ORDER BY borrowCount DESC LIMIT ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("username", rs.getString("username"));
                map.put("borrowCount", rs.getInt("borrowCount"));
                map.put("totalBorrowed", rs.getInt("totalBorrowed"));
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public double getAvgBorrowPerUser() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT AVG(cnt) as avg FROM (SELECT COUNT(*) as cnt FROM borrow_record GROUP BY username) t";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("avg");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * 将ResultSet映射为BorrowRecord对象
     */
    private BorrowRecord mapResultSetToBorrowRecord(ResultSet rs) throws Exception {
        BorrowRecord record = new BorrowRecord();
        record.setId(rs.getLong("id"));
        record.setRecordId(rs.getString("record_id"));
        record.setUsername(rs.getString("username"));
        record.setBookId(rs.getString("book_id"));
        record.setBorrowDate(rs.getDate("borrow_date"));
        record.setReturnDate(rs.getDate("return_date"));
        record.setActualReturnDate(rs.getDate("actual_return_date"));
        record.setStatus(rs.getInt("status"));
        // 尝试获取关联的图书名称
        try {
            record.setBookName(rs.getString("book_name"));
        } catch (Exception ignored) {}
        try {
            record.setCoverImage(rs.getString("cover_image"));
        } catch (Exception ignored) {}
        return record;
    }
}
