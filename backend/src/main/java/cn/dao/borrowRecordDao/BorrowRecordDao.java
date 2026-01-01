package cn.dao.borrowRecordDao;

import cn.entity.BorrowRecord;

import java.sql.Date;
import java.util.List;
import java.util.Map;

/**
 * 借阅记录数据访问接口
 */
public interface BorrowRecordDao {
    
    /**
     * 添加借阅记录
     */
    boolean add(BorrowRecord record);
    
    /**
     * 根据记录ID查询
     */
    BorrowRecord findByRecordId(String recordId);
    
    /**
     * 归还图书（更新状态和实际归还日期）
     */
    boolean returnBook(String recordId, Date actualReturnDate);
    
    /**
     * 查询用户借阅记录
     */
    List<BorrowRecord> findByUsername(String username, Integer status, Date startDate, Date endDate, int pageNum, int pageSize);
    
    /**
     * 获取用户借阅记录总数
     */
    int getTotalByUsername(String username, Integer status, Date startDate, Date endDate);
    
    /**
     * 查询用户当前借阅（未归还）
     */
    List<BorrowRecord> findCurrentByUsername(String username);
    
    /**
     * 查询所有借阅记录（管理员用）
     */
    List<BorrowRecord> findAll(Integer status, Date startDate, Date endDate, int pageNum, int pageSize);
    
    /**
     * 获取所有借阅记录总数
     */
    int getTotal(Integer status, Date startDate, Date endDate);
    
    /**
     * 检查图书是否已被借出
     */
    boolean isBookBorrowed(String bookId);
    
    /**
     * 获取用户当前借阅数量
     */
    int getCurrentBorrowCount(String username);
    
    /**
     * 生成新的记录ID
     */
    String generateNewRecordId();
    
    /**
     * 获取今日借阅数量
     */
    int getTodayBorrowCount();
    
    /**
     * 获取本月借阅数量
     */
    int getMonthBorrowCount();
    
    /**
     * 获取本年借阅数量
     */
    int getYearBorrowCount();
    
    /**
     * 获取月度借阅趋势
     */
    List<Map<String, Object>> getMonthlyTrend();
    
    /**
     * 获取用户借阅统计（Top借阅者）
     */
    List<Map<String, Object>> getTopBorrowers(int limit);
    
    /**
     * 获取用户平均借阅数
     */
    double getAvgBorrowPerUser();
}
