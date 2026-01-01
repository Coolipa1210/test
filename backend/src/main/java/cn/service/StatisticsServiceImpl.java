package cn.service;

import cn.dao.bookDao.BookDao;
import cn.dao.bookDao.impl.BookDaoImpl;
import cn.dao.borrowRecordDao.BorrowRecordDao;
import cn.dao.borrowRecordDao.impl.BorrowRecordDaoImpl;
import cn.dao.userDao.UserDao;
import cn.dao.userDao.impl.UserDaoImpl;
import cn.entity.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 统计服务实现类
 */
public class StatisticsServiceImpl implements StatisticsService {
    
    private BookDao bookDao = new BookDaoImpl();
    private BorrowRecordDao borrowRecordDao = new BorrowRecordDaoImpl();
    private UserDao userDao = new UserDaoImpl();

    @Override
    public Map<String, Object> getBookStatistics() {
        Map<String, Object> result = new HashMap<>();
        
        int totalBooks = bookDao.getTotal();
        int availableBooks = bookDao.getAvailableCount();
        int borrowedBooks = bookDao.getBorrowedCount();
        double borrowRate = totalBooks > 0 ? (double) borrowedBooks / totalBooks : 0;
        
        result.put("totalBooks", totalBooks);
        result.put("availableBooks", availableBooks);
        result.put("borrowedBooks", borrowedBooks);
        result.put("borrowRate", Math.round(borrowRate * 100) / 100.0);
        result.put("categoryStats", bookDao.getCategoryStats());
        
        return result;
    }

    @Override
    public Map<String, Object> getBorrowStatistics(String period) {
        Map<String, Object> result = new HashMap<>();
        
        result.put("todayBorrow", borrowRecordDao.getTodayBorrowCount());
        result.put("monthBorrow", borrowRecordDao.getMonthBorrowCount());
        result.put("yearBorrow", borrowRecordDao.getYearBorrowCount());
        result.put("monthlyTrend", borrowRecordDao.getMonthlyTrend());
        
        return result;
    }

    @Override
    public Map<String, Object> getUserStatistics() {
        Map<String, Object> result = new HashMap<>();
        
        int totalUsers = userDao.getTotal();
        int activeUsers = userDao.getActiveUserCount();
        double avgBorrowPerUser = borrowRecordDao.getAvgBorrowPerUser();
        
        result.put("totalUsers", totalUsers);
        result.put("activeUsers", activeUsers);
        result.put("avgBorrowPerUser", Math.round(avgBorrowPerUser * 10) / 10.0);
        result.put("topBorrowers", borrowRecordDao.getTopBorrowers(10));
        
        return result;
    }

    @Override
    public Map<String, Object> getRanking(String type, int limit) {
        Map<String, Object> result = new HashMap<>();
        
        // 热门图书排行
        List<Book> hotBooks = bookDao.getHotBooks(limit);
        List<Map<String, Object>> hotBooksList = new ArrayList<>();
        int rank = 1;
        for (Book book : hotBooks) {
            Map<String, Object> map = new HashMap<>();
            map.put("rank", rank++);
            map.put("bookId", book.getBookId());
            map.put("bookName", book.getBookName());
            map.put("author", book.getAuthor());
            map.put("borrowCount", book.getBorrowCount());
            map.put("status", book.getIsBorrowed() == 0 ? "可借" : "已借");
            hotBooksList.add(map);
        }
        result.put("hotBooks", hotBooksList);
        
        // 热门作者排行
        List<Map<String, Object>> hotAuthors = bookDao.getHotAuthors(limit);
        int authorRank = 1;
        for (Map<String, Object> author : hotAuthors) {
            author.put("rank", authorRank++);
        }
        result.put("hotAuthors", hotAuthors);
        
        return result;
    }
}
