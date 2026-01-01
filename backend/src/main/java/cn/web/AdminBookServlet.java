package cn.web;

import cn.entity.Book;
import cn.service.BookService;
import cn.service.BookServiceImpl;
import cn.utils.JsonUtil;
import cn.utils.JwtUtil;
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
import java.util.HashMap;
import java.util.Map;

/**
 * 管理员图书管理Servlet
 * 处理: /admin/book (POST添加, PUT修改, DELETE删除)
 */
@WebServlet(name = "AdminBookServlet", urlPatterns = {"/admin/book/*"})
public class AdminBookServlet extends HttpServlet {
    
    private BookService bookService = new BookServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        // 验证管理员权限
        if (!checkAdminAuth(request, response)) {
            return;
        }
        
        handleAddBook(request, response);
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        // 验证管理员权限
        if (!checkAdminAuth(request, response)) {
            return;
        }
        
        handleUpdateBook(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        // 验证管理员权限
        if (!checkAdminAuth(request, response)) {
            return;
        }
        
        String pathInfo = request.getPathInfo();
        if (pathInfo != null && pathInfo.length() > 1) {
            String bookId = pathInfo.substring(1);
            handleDeleteBook(request, response, bookId);
        } else {
            JsonUtil.sendError(response, 400, "缺少图书ID");
        }
    }

    /**
     * 检查管理员权限
     */
    private boolean checkAdminAuth(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String token = request.getHeader("Authorization");
        if (!JwtUtil.isAdmin(token)) {
            JsonUtil.sendError(response, 403, "权限不足");
            return false;
        }
        return true;
    }

    /**
     * 处理添加图书请求
     */
    private void handleAddBook(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            JsonNode json = readJsonBody(request);
            
            Book book = new Book();
            book.setBookName(json.has("bookName") ? json.get("bookName").asText() : null);
            book.setAuthor(json.has("author") ? json.get("author").asText() : null);
            book.setPublisher(json.has("publisher") ? json.get("publisher").asText() : null);
            book.setPrice(json.has("price") ? new BigDecimal(json.get("price").asText()) : null);
            book.setCategory(json.has("category") ? json.get("category").asText() : null);
            book.setCoverImage(json.has("coverImage") ? json.get("coverImage").asText() : null);
            if (json.has("addDate")) {
                book.setAddDate(Date.valueOf(json.get("addDate").asText()));
            }
            
            // 参数验证
            if (book.getBookName() == null || book.getAuthor() == null || 
                book.getPublisher() == null || book.getPrice() == null || book.getCategory() == null) {
                JsonUtil.sendError(response, 400, "必填参数不能为空");
                return;
            }
            
            String bookId = bookService.addBook(book);
            if (bookId != null) {
                Map<String, Object> data = new HashMap<>();
                data.put("bookId", bookId);
                JsonUtil.sendJsonResponse(response, 200, "图书添加成功", data);
            } else {
                JsonUtil.sendError(response, 500, "图书添加失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理修改图书请求
     */
    private void handleUpdateBook(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            JsonNode json = readJsonBody(request);
            
            String bookId = json.has("bookId") ? json.get("bookId").asText() : null;
            if (bookId == null) {
                JsonUtil.sendError(response, 400, "图书ID不能为空");
                return;
            }
            
            Book book = new Book();
            book.setBookId(bookId);
            book.setBookName(json.has("bookName") ? json.get("bookName").asText() : null);
            book.setAuthor(json.has("author") ? json.get("author").asText() : null);
            book.setPublisher(json.has("publisher") ? json.get("publisher").asText() : null);
            book.setPrice(json.has("price") ? new BigDecimal(json.get("price").asText()) : null);
            book.setCategory(json.has("category") ? json.get("category").asText() : null);
            book.setCoverImage(json.has("coverImage") ? json.get("coverImage").asText() : null);
            
            boolean success = bookService.updateBook(book);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "图书修改成功", null);
            } else {
                JsonUtil.sendError(response, 500, "图书修改失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理删除图书请求
     */
    private void handleDeleteBook(HttpServletRequest request, HttpServletResponse response, String bookId) throws IOException {
        try {
            boolean success = bookService.deleteBook(bookId);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "图书删除成功", null);
            } else {
                JsonUtil.sendError(response, 500, "图书删除失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 读取请求体中的JSON数据
     */
    private JsonNode readJsonBody(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        return objectMapper.readTree(sb.toString());
    }
}
