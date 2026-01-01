package cn.service;

import cn.dao.bookDao.BookDao;
import cn.dao.bookDao.impl.BookDaoImpl;
import cn.entity.Book;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 图书服务实现类
 */
public class BookServiceImpl implements BookService {
    
    private BookDao bookDao = new BookDaoImpl();

    @Override
    public String addBook(Book book) {
        // 生成新的图书ID
        String bookId = bookDao.generateNewBookId();
        book.setBookId(bookId);
        // 设置默认值
        if (book.getIsBorrowed() == null) {
            book.setIsBorrowed(0);
        }
        if (book.getBorrowCount() == null) {
            book.setBorrowCount(0);
        }
        if (book.getAddDate() == null) {
            book.setAddDate(new Date(System.currentTimeMillis()));
        }
        boolean success = bookDao.add(book);
        return success ? bookId : null;
    }

    @Override
    public boolean deleteBook(String bookId) {
        return bookDao.delete(bookId);
    }

    @Override
    public boolean updateBook(Book book) {
        return bookDao.update(book);
    }

    @Override
    public Map<String, Object> getBookDetail(String bookId) {
        Book book = bookDao.findById(bookId);
        if (book != null) {
            return convertBookToMap(book);
        }
        return null;
    }

    @Override
    public Map<String, Object> getBookList(int page, int pageSize, String sortBy, String order) {
        List<Book> books = bookDao.findPage(page, pageSize, sortBy, order);
        int total = bookDao.getTotal();
        
        Map<String, Object> result = new HashMap<>();
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);
        result.put("books", convertBooksToList(books));
        return result;
    }

    @Override
    public Map<String, Object> searchBooks(String keyword, String category, BigDecimal minPrice,
                                           BigDecimal maxPrice, Integer status, String sortBy, String order) {
        List<Book> books = bookDao.search(keyword, category, minPrice, maxPrice, status, sortBy, order);
        
        Map<String, Object> result = new HashMap<>();
        result.put("total", books.size());
        result.put("books", convertBooksToList(books));
        return result;
    }

    @Override
    public Map<String, Object> getBooksByCategory(String category, int page, int pageSize) {
        List<Book> books = bookDao.findByCategory(category, page, pageSize);
        int total = bookDao.getTotalByCategory(category);
        
        Map<String, Object> result = new HashMap<>();
        result.put("total", total);
        result.put("category", category);
        result.put("books", convertBooksToList(books));
        return result;
    }

    @Override
    public List<String> getAllCategories() {
        return bookDao.findAllCategories();
    }
    
    /**
     * 将Book对象转换为Map
     */
    private Map<String, Object> convertBookToMap(Book book) {
        Map<String, Object> map = new HashMap<>();
        map.put("bookId", book.getBookId());
        map.put("bookName", book.getBookName());
        map.put("author", book.getAuthor());
        map.put("publisher", book.getPublisher());
        map.put("price", book.getPrice());
        map.put("category", book.getCategory());
        map.put("isBorrowed", book.getIsBorrowed() == 1);
        map.put("borrowCount", book.getBorrowCount());
        map.put("addDate", book.getAddDate() != null ? book.getAddDate().toString() : null);
        map.put("status", book.getIsBorrowed() == 0 ? "可借" : "已借");
        map.put("coverImage", book.getCoverImage());
        return map;
    }
    
    /**
     * 将Book列表转换为Map列表
     */
    private List<Map<String, Object>> convertBooksToList(List<Book> books) {
        List<Map<String, Object>> list = new ArrayList<>();
        if (books != null) {
            for (Book book : books) {
                list.add(convertBookToMap(book));
            }
        }
        return list;
    }
}
