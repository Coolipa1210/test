package cn.web;

import cn.entity.Book;
import cn.service.BookService;
import cn.service.BookServiceImpl;
import cn.utils.JsonUtil;
import cn.utils.JwtUtil;
import cn.utils.RequestUtil;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import java.util.Map;

/**
 * 图书模块Servlet
 * 处理: /book/list, /book/search, /book/category/{category}, /book/{bookId}
 */
@WebServlet(name = "BookServlet", urlPatterns = {"/book/*"})
public class BookServlet extends HttpServlet {
    
    private BookService bookService = new BookServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || pathInfo.equals("/")) {
            JsonUtil.sendError(response, 404, "接口不存在");
            return;
        }
        
        if ("/list".equals(pathInfo)) {
            handleGetBookList(request, response);
        } else if ("/search".equals(pathInfo)) {
            handleSearchBooks(request, response);
        } else if (pathInfo.startsWith("/category/")) {
            String category = pathInfo.substring("/category/".length());
            handleGetBooksByCategory(request, response, category);
        } else {
            // 获取图书详情 /book/{bookId}
            String bookId = pathInfo.substring(1);
            handleGetBookDetail(request, response, bookId);
        }
    }

    /**
     * 处理获取图书列表请求
     */
    private void handleGetBookList(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int page = RequestUtil.getIntParameter(request, "page", 1);
            int pageSize = RequestUtil.getIntParameter(request, "pageSize", 10);
            String sortBy = RequestUtil.getStringParameter(request, "sortBy", "bookId");
            String order = RequestUtil.getStringParameter(request, "order", "asc");
            
            Map<String, Object> result = bookService.getBookList(page, pageSize, sortBy, order);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理搜索图书请求
     */
    private void handleSearchBooks(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String keyword = RequestUtil.getStringParameter(request, "keyword", null);
            String category = RequestUtil.getStringParameter(request, "category", null);
            String minPriceStr = RequestUtil.getStringParameter(request, "minPrice", null);
            String maxPriceStr = RequestUtil.getStringParameter(request, "maxPrice", null);
            Integer status = RequestUtil.getIntParameter(request, "status", null);
            String sortBy = RequestUtil.getStringParameter(request, "sortBy", "bookId");
            String order = RequestUtil.getStringParameter(request, "order", "asc");
            
            BigDecimal minPrice = minPriceStr != null ? new BigDecimal(minPriceStr) : null;
            BigDecimal maxPrice = maxPriceStr != null ? new BigDecimal(maxPriceStr) : null;
            
            Map<String, Object> result = bookService.searchBooks(keyword, category, minPrice, maxPrice, status, sortBy, order);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理按分类查询图书请求
     */
    private void handleGetBooksByCategory(HttpServletRequest request, HttpServletResponse response, String category) throws IOException {
        try {
            int page = RequestUtil.getIntParameter(request, "page", 1);
            int pageSize = RequestUtil.getIntParameter(request, "pageSize", 10);
            
            // URL解码
            category = java.net.URLDecoder.decode(category, "UTF-8");
            
            Map<String, Object> result = bookService.getBooksByCategory(category, page, pageSize);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理获取图书详情请求
     */
    private void handleGetBookDetail(HttpServletRequest request, HttpServletResponse response, String bookId) throws IOException {
        try {
            Map<String, Object> result = bookService.getBookDetail(bookId);
            if (result != null) {
                JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
            } else {
                JsonUtil.sendError(response, 404, "图书不存在");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }
}
