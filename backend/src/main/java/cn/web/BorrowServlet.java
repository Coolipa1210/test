package cn.web;

import cn.service.BorrowService;
import cn.service.BorrowServiceImpl;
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
import java.util.List;
import java.util.Map;

/**
 * 借阅管理Servlet
 * 处理: /borrow (POST借阅), /borrow/return (PUT归还), /borrow/records (GET记录), /borrow/current (GET当前借阅)
 */
@WebServlet(name = "BorrowServlet", urlPatterns = {"/borrow/*"})
public class BorrowServlet extends HttpServlet {
    
    private BorrowService borrowService = new BorrowServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        String pathInfo = request.getPathInfo();
        
        // 验证token
        String token = request.getHeader("Authorization");
        String currentUser = JwtUtil.getUsernameFromToken(token);
        if (currentUser == null) {
            JsonUtil.sendError(response, 401, "未授权访问");
            return;
        }
        
        if ("/records".equals(pathInfo)) {
            handleGetBorrowRecords(request, response, currentUser, token);
        } else if ("/current".equals(pathInfo)) {
            handleGetCurrentBorrows(request, response, currentUser);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        String pathInfo = request.getPathInfo();
        
        // 验证token
        String token = request.getHeader("Authorization");
        String currentUser = JwtUtil.getUsernameFromToken(token);
        if (currentUser == null) {
            JsonUtil.sendError(response, 401, "未授权访问");
            return;
        }
        
        if (pathInfo == null || pathInfo.equals("/")) {
            handleBorrowBook(request, response, currentUser);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        String pathInfo = request.getPathInfo();
        
        // 验证token
        String token = request.getHeader("Authorization");
        String currentUser = JwtUtil.getUsernameFromToken(token);
        if (currentUser == null) {
            JsonUtil.sendError(response, 401, "未授权访问");
            return;
        }
        
        if ("/return".equals(pathInfo)) {
            handleReturnBook(request, response);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }

    /**
     * 处理借阅图书请求
     */
    private void handleBorrowBook(HttpServletRequest request, HttpServletResponse response, String currentUser) throws IOException {
        try {
            JsonNode json = readJsonBody(request);
            String bookId = json.has("bookId") ? json.get("bookId").asText() : null;
            String username = json.has("username") ? json.get("username").asText() : currentUser;
            
            if (bookId == null) {
                JsonUtil.sendError(response, 400, "图书ID不能为空");
                return;
            }
            
            Map<String, Object> result = borrowService.borrowBook(bookId, username);
            if (result != null) {
                JsonUtil.sendJsonResponse(response, 200, "借阅成功", result);
            } else {
                JsonUtil.sendError(response, 400, "借阅失败，图书可能已被借出或已达借阅上限");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理归还图书请求
     */
    private void handleReturnBook(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            JsonNode json = readJsonBody(request);
            String recordId = json.has("recordId") ? json.get("recordId").asText() : null;
            
            if (recordId == null) {
                JsonUtil.sendError(response, 400, "记录ID不能为空");
                return;
            }
            
            boolean success = borrowService.returnBook(recordId);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "归还成功", null);
            } else {
                JsonUtil.sendError(response, 400, "归还失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理查询借阅记录请求
     */
    private void handleGetBorrowRecords(HttpServletRequest request, HttpServletResponse response, 
                                        String currentUser, String token) throws IOException {
        try {
            String username = RequestUtil.getStringParameter(request, "username", null);
            Integer status = RequestUtil.getIntParameter(request, "status", null);
            String startDate = RequestUtil.getStringParameter(request, "startDate", null);
            String endDate = RequestUtil.getStringParameter(request, "endDate", null);
            int page = RequestUtil.getIntParameter(request, "page", 1);
            int pageSize = RequestUtil.getIntParameter(request, "pageSize", 10);
            
            boolean isAdmin = JwtUtil.isAdmin(token);
            
            // 非管理员只能查询自己的记录
            if (!isAdmin) {
                username = currentUser;
            }
            
            Map<String, Object> result = borrowService.getBorrowRecords(username, status, startDate, endDate, page, pageSize, isAdmin);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理查询当前借阅请求
     */
    private void handleGetCurrentBorrows(HttpServletRequest request, HttpServletResponse response, String currentUser) throws IOException {
        try {
            String username = RequestUtil.getStringParameter(request, "username", currentUser);
            
            List<Map<String, Object>> result = borrowService.getCurrentBorrows(username);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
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
