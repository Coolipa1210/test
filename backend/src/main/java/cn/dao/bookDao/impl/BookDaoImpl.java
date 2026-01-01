package cn.dao.bookDao.impl;

import cn.entity.Book;
import cn.dao.bookDao.BookDao;
import cn.utils.DBUtils;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 图书数据访问实现类
 */
public class BookDaoImpl implements BookDao {

    @Override
    public boolean add(Book book) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "INSERT INTO book (book_id, book_name, author, publisher, price, category, is_borrowed, borrow_count, add_date, cover_image) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setString(4, book.getPublisher());
            ps.setBigDecimal(5, book.getPrice());
            ps.setString(6, book.getCategory());
            ps.setInt(7, book.getIsBorrowed() != null ? book.getIsBorrowed() : 0);
            ps.setInt(8, book.getBorrowCount() != null ? book.getBorrowCount() : 0);
            ps.setDate(9, book.getAddDate() != null ? book.getAddDate() : new java.sql.Date(System.currentTimeMillis()));
            ps.setString(10, book.getCoverImage());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(String bookId) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "DELETE FROM book WHERE book_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, bookId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(Book book) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "UPDATE book SET book_name = ?, author = ?, publisher = ?, price = ?, category = ?, cover_image = ? WHERE book_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, book.getBookName());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getPublisher());
            ps.setBigDecimal(4, book.getPrice());
            ps.setString(5, book.getCategory());
            ps.setString(6, book.getCoverImage());
            ps.setString(7, book.getBookId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Book findById(String bookId) {
        Book book = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM book WHERE book_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, bookId);
            rs = ps.executeQuery();
            if (rs.next()) {
                book = mapResultSetToBook(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return book;
    }

    @Override
    public List<Book> findPage(int pageNum, int pageSize, String sortBy, String order) {
        List<Book> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            // 验证排序字段
            String validSortBy = validateSortField(sortBy);
            String validOrder = "desc".equalsIgnoreCase(order) ? "DESC" : "ASC";
            
            String sql = "SELECT * FROM book ORDER BY " + validSortBy + " " + validOrder + " LIMIT ?, ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, (pageNum - 1) * pageSize);
            ps.setInt(2, pageSize);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToBook(rs));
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
            String sql = "SELECT COUNT(*) FROM book";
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
    public List<Book> search(String keyword, String category, BigDecimal minPrice, BigDecimal maxPrice,
                             Integer status, String sortBy, String order) {
        List<Book> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("SELECT * FROM book WHERE 1=1");
            List<Object> params = new ArrayList<>();
            
            if (keyword != null && !keyword.trim().isEmpty()) {
                sql.append(" AND (book_name LIKE ? OR author LIKE ? OR publisher LIKE ?)");
                String likeKeyword = "%" + keyword.trim() + "%";
                params.add(likeKeyword);
                params.add(likeKeyword);
                params.add(likeKeyword);
            }
            if (category != null && !category.trim().isEmpty()) {
                sql.append(" AND category = ?");
                params.add(category.trim());
            }
            if (minPrice != null) {
                sql.append(" AND price >= ?");
                params.add(minPrice);
            }
            if (maxPrice != null) {
                sql.append(" AND price <= ?");
                params.add(maxPrice);
            }
            if (status != null) {
                sql.append(" AND is_borrowed = ?");
                params.add(status);
            }
            
            String validSortBy = validateSortField(sortBy);
            String validOrder = "desc".equalsIgnoreCase(order) ? "DESC" : "ASC";
            sql.append(" ORDER BY ").append(validSortBy).append(" ").append(validOrder);
            
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToBook(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Book> findByCategory(String category, int pageNum, int pageSize) {
        List<Book> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM book WHERE category = ? LIMIT ?, ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, category);
            ps.setInt(2, (pageNum - 1) * pageSize);
            ps.setInt(3, pageSize);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToBook(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int getTotalByCategory(String category) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM book WHERE category = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, category);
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
    public List<String> findAllCategories() {
        List<String> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT DISTINCT category FROM book ORDER BY category";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(rs.getString("category"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int getAvailableCount() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM book WHERE is_borrowed = 0";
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
    public int getBorrowedCount() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT COUNT(*) FROM book WHERE is_borrowed = 1";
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
    public List<Map<String, Object>> getCategoryStats() {
        List<Map<String, Object>> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT category, COUNT(*) as count, SUM(borrow_count) as borrowCount, " +
                        "SUM(is_borrowed) as borrowedCount FROM book GROUP BY category";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("category", rs.getString("category"));
                map.put("count", rs.getInt("count"));
                map.put("borrowCount", rs.getInt("borrowCount"));
                int count = rs.getInt("count");
                int borrowedCount = rs.getInt("borrowedCount");
                double borrowRate = count > 0 ? (double) borrowedCount / count : 0;
                map.put("borrowRate", Math.round(borrowRate * 100) / 100.0);
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Book> getHotBooks(int limit) {
        List<Book> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM book ORDER BY borrow_count DESC LIMIT ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToBook(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Map<String, Object>> getHotAuthors(int limit) {
        List<Map<String, Object>> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT author, COUNT(*) as totalBooks, SUM(borrow_count) as totalBorrowCount " +
                        "FROM book GROUP BY author ORDER BY totalBorrowCount DESC LIMIT ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, limit);
            rs = ps.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("author", rs.getString("author"));
                map.put("totalBooks", rs.getInt("totalBooks"));
                map.put("totalBorrowCount", rs.getInt("totalBorrowCount"));
                list.add(map);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public String generateNewBookId() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT MAX(CAST(SUBSTRING(book_id, 2) AS UNSIGNED)) as maxId FROM book";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                return String.format("B%03d", maxId + 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "B001";
    }

    /**
     * 验证排序字段
     */
    private String validateSortField(String sortBy) {
        if (sortBy == null) return "book_id";
        switch (sortBy.toLowerCase()) {
            case "bookid":
            case "book_id":
                return "book_id";
            case "bookname":
            case "book_name":
                return "book_name";
            case "author":
                return "author";
            case "borrowcount":
            case "borrow_count":
                return "borrow_count";
            case "price":
                return "price";
            case "adddate":
            case "add_date":
                return "add_date";
            default:
                return "book_id";
        }
    }

    /**
     * 将ResultSet映射为Book对象
     */
    private Book mapResultSetToBook(ResultSet rs) throws Exception {
        Book book = new Book();
        book.setBookId(rs.getString("book_id"));
        book.setBookName(rs.getString("book_name"));
        book.setAuthor(rs.getString("author"));
        book.setPublisher(rs.getString("publisher"));
        book.setPrice(rs.getBigDecimal("price"));
        book.setCategory(rs.getString("category"));
        book.setIsBorrowed(rs.getInt("is_borrowed"));
        book.setBorrowCount(rs.getInt("borrow_count"));
        book.setAddDate(rs.getDate("add_date"));
        try {
            book.setCoverImage(rs.getString("cover_image"));
        } catch (Exception ignored) {}
        return book;
    }
}
