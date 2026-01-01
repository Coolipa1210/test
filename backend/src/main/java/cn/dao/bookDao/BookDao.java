package cn.dao.bookDao;

import cn.entity.Book;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 图书数据访问接口
 */
public interface BookDao {
    
    /**
     * 添加图书
     */
    boolean add(Book book);
    
    /**
     * 删除图书
     */
    boolean delete(String bookId);
    
    /**
     * 更新图书
     */
    boolean update(Book book);
    
    /**
     * 根据ID查询图书
     */
    Book findById(String bookId);
    
    /**
     * 分页查询所有图书
     */
    List<Book> findPage(int pageNum, int pageSize, String sortBy, String order);
    
    /**
     * 获取图书总数
     */
    int getTotal();
    
    /**
     * 多条件搜索图书
     */
    List<Book> search(String keyword, String category, BigDecimal minPrice, BigDecimal maxPrice, 
                      Integer status, String sortBy, String order);
    
    /**
     * 按分类查询图书
     */
    List<Book> findByCategory(String category, int pageNum, int pageSize);
    
    /**
     * 获取分类下的图书总数
     */
    int getTotalByCategory(String category);
    
    /**
     * 获取所有分类
     */
    List<String> findAllCategories();
    
    /**
     * 获取可借图书数量
     */
    int getAvailableCount();
    
    /**
     * 获取已借图书数量
     */
    int getBorrowedCount();
    
    /**
     * 获取分类统计
     */
    List<Map<String, Object>> getCategoryStats();
    
    /**
     * 获取热门图书排行
     */
    List<Book> getHotBooks(int limit);
    
    /**
     * 获取热门作者排行
     */
    List<Map<String, Object>> getHotAuthors(int limit);
    
    /**
     * 生成新的图书ID
     */
    String generateNewBookId();
}
