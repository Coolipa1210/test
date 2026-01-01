package cn.service;

import cn.dao.bookDao.BookDao;
import cn.dao.bookDao.impl.BookDaoImpl;
import cn.dao.borrowRecordDao.BorrowRecordDao;
import cn.dao.borrowRecordDao.impl.BorrowRecordDaoImpl;
import cn.entity.Book;
import cn.entity.BorrowRecord;

import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 借阅服务实现类
 */
public class BorrowServiceImpl implements BorrowService {
    
    private BorrowRecordDao borrowRecordDao = new BorrowRecordDaoImpl();
    private BookDao bookDao = new BookDaoImpl();
    
    // 借阅期限（天）
    private static final int BORROW_DAYS = 30;
    // 最大借阅数量
    private static final int MAX_BORROW_COUNT = 5;

    @Override
    public Map<String, Object> borrowBook(String bookId, String username) {
        // 检查图书是否存在
        Book book = bookDao.findById(bookId);
        if (book == null) {
            return null;
        }
        
        // 检查图书是否已被借出
        if (book.getIsBorrowed() == 1) {
            return null;
        }
        
        // 检查用户当前借阅数量是否超限
        int currentCount = borrowRecordDao.getCurrentBorrowCount(username);
        if (currentCount >= MAX_BORROW_COUNT) {
            return null;
        }
        
        // 创建借阅记录
        BorrowRecord record = new BorrowRecord();
        String recordId = borrowRecordDao.generateNewRecordId();
        record.setRecordId(recordId);
        record.setUsername(username);
        record.setBookId(bookId);
        record.setBorrowDate(new Date(System.currentTimeMillis()));
        // 计算应还日期
        LocalDate returnDate = LocalDate.now().plusDays(BORROW_DAYS);
        record.setReturnDate(Date.valueOf(returnDate));
        record.setStatus(0); // 借阅中
        
        boolean success = borrowRecordDao.add(record);
        if (success) {
            Map<String, Object> result = new HashMap<>();
            result.put("recordId", recordId);
            result.put("returnDate", returnDate.toString());
            return result;
        }
        return null;
    }

    @Override
    public boolean returnBook(String recordId) {
        // 检查借阅记录是否存在
        BorrowRecord record = borrowRecordDao.findByRecordId(recordId);
        if (record == null || record.getStatus() == 1) {
            return false;
        }
        
        // 更新借阅记录
        return borrowRecordDao.returnBook(recordId, new Date(System.currentTimeMillis()));
    }

    @Override
    public Map<String, Object> getBorrowRecords(String username, Integer status, String startDate,
                                                String endDate, int page, int pageSize, boolean isAdmin) {
        Date start = startDate != null && !startDate.isEmpty() ? Date.valueOf(startDate) : null;
        Date end = endDate != null && !endDate.isEmpty() ? Date.valueOf(endDate) : null;
        
        List<BorrowRecord> records;
        int total;
        
        if (isAdmin && (username == null || username.isEmpty())) {
            // 管理员查询所有记录
            records = borrowRecordDao.findAll(status, start, end, page, pageSize);
            total = borrowRecordDao.getTotal(status, start, end);
        } else {
            // 查询指定用户的记录
            records = borrowRecordDao.findByUsername(username, status, start, end, page, pageSize);
            total = borrowRecordDao.getTotalByUsername(username, status, start, end);
        }
        
        Map<String, Object> result = new HashMap<>();
        result.put("total", total);
        result.put("records", convertRecordsToList(records));
        return result;
    }

    @Override
    public List<Map<String, Object>> getCurrentBorrows(String username) {
        List<BorrowRecord> records = borrowRecordDao.findCurrentByUsername(username);
        List<Map<String, Object>> list = new ArrayList<>();
        
        LocalDate today = LocalDate.now();
        for (BorrowRecord record : records) {
            Map<String, Object> map = new HashMap<>();
            map.put("recordId", record.getRecordId());
            map.put("bookId", record.getBookId());
            map.put("bookName", record.getBookName());
            map.put("borrowDate", record.getBorrowDate() != null ? record.getBorrowDate().toString() : null);
            map.put("returnDate", record.getReturnDate() != null ? record.getReturnDate().toString() : null);
            map.put("coverImage", record.getCoverImage());
            
            // 计算剩余天数
            if (record.getReturnDate() != null) {
                LocalDate returnDate = record.getReturnDate().toLocalDate();
                long daysRemaining = ChronoUnit.DAYS.between(today, returnDate);
                map.put("daysRemaining", daysRemaining);
            } else {
                map.put("daysRemaining", 0);
            }
            list.add(map);
        }
        return list;
    }
    
    /**
     * 将借阅记录列表转换为Map列表
     */
    private List<Map<String, Object>> convertRecordsToList(List<BorrowRecord> records) {
        List<Map<String, Object>> list = new ArrayList<>();
        LocalDate today = LocalDate.now();
        
        for (BorrowRecord record : records) {
            Map<String, Object> map = new HashMap<>();
            map.put("recordId", record.getRecordId());
            map.put("username", record.getUsername());
            map.put("bookId", record.getBookId());
            map.put("bookName", record.getBookName());
            map.put("borrowDate", record.getBorrowDate() != null ? record.getBorrowDate().toString() : null);
            map.put("returnDate", record.getReturnDate() != null ? record.getReturnDate().toString() : null);
            map.put("actualReturnDate", record.getActualReturnDate() != null ? record.getActualReturnDate().toString() : "");
            map.put("status", record.getStatus());
            
            // 状态文本
            String statusText;
            switch (record.getStatus()) {
                case 0: statusText = "借阅中"; break;
                case 1: statusText = "已归还"; break;
                case 2: statusText = "逾期"; break;
                default: statusText = "未知";
            }
            map.put("statusText", statusText);
            
            // 计算逾期天数
            int overdueDays = 0;
            if (record.getStatus() != 1 && record.getReturnDate() != null) {
                LocalDate returnDate = record.getReturnDate().toLocalDate();
                if (today.isAfter(returnDate)) {
                    overdueDays = (int) ChronoUnit.DAYS.between(returnDate, today);
                }
            }
            map.put("overdueDays", overdueDays);
            map.put("coverImage", record.getCoverImage());
            
            list.add(map);
        }
        return list;
    }
}
