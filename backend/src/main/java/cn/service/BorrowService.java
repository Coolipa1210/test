package cn.service;

import java.util.List;
import java.util.Map;

/**
 * 借阅服务接口
 */
public interface BorrowService {
    
    /**
     * 借阅图书
     * @return 包含recordId和returnDate的Map，失败返回null
     */
    Map<String, Object> borrowBook(String bookId, String username);
    
    /**
     * 归还图书
     */
    boolean returnBook(String recordId);
    
    /**
     * 查询借阅记录
     */
    Map<String, Object> getBorrowRecords(String username, Integer status, String startDate, 
                                         String endDate, int page, int pageSize, boolean isAdmin);
    
    /**
     * 查询当前借阅
     */
    List<Map<String, Object>> getCurrentBorrows(String username);
}
