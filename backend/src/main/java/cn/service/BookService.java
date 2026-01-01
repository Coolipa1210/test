package cn.service;

import cn.entity.Book;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 图书服务接口
 */
public interface BookService {
    
    /**
     * 添加图书（管理员）
     */
    String addBook(Book book);
    
    /**
     * 删除图书（管理员）
     */
    boolean deleteBook(String bookId);
    
    /**
     * 修改图书（管理员）
     */
    boolean updateBook(Book book);
    
    /**
     * 查询图书详情
     */
    Map<String, Object> getBookDetail(String bookId);
    
    /**
     * 分页获取所有图书
     */
    Map<String, Object> getBookList(int page, int pageSize, String sortBy, String order);
    
    /**
     * 多条件搜索图书
     */
    Map<String, Object> searchBooks(String keyword, String category, BigDecimal minPrice, 
                                    BigDecimal maxPrice, Integer status, String sortBy, String order);
    
    /**
     * 按分类查询图书
     */
    Map<String, Object> getBooksByCategory(String category, int page, int pageSize);
    
    /**
     * 获取所有分类
     */
    List<String> getAllCategories();
}
