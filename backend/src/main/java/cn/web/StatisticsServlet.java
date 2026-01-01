package cn.web;

import cn.service.StatisticsService;
import cn.service.StatisticsServiceImpl;
import cn.utils.JsonUtil;
import cn.utils.JwtUtil;
import cn.utils.RequestUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

/**
 * 统计模块Servlet
 * 处理: /statistics/book, /statistics/borrow, /statistics/user, /statistics/ranking
 */
@WebServlet(name = "StatisticsServlet", urlPatterns = {"/statistics/*"})
public class StatisticsServlet extends HttpServlet {
    
    private StatisticsService statisticsService = new StatisticsServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        String pathInfo = request.getPathInfo();
        
        if ("/ranking".equals(pathInfo)) {
            // 热门排行不需要管理员权限
            handleGetRanking(request, response);
            return;
        }
        
        // 其他统计接口需要管理员权限
        String token = request.getHeader("Authorization");
        if (!JwtUtil.isAdmin(token)) {
            JsonUtil.sendError(response, 403, "权限不足");
            return;
        }
        
        if ("/book".equals(pathInfo)) {
            handleGetBookStatistics(request, response);
        } else if ("/borrow".equals(pathInfo)) {
            handleGetBorrowStatistics(request, response);
        } else if ("/user".equals(pathInfo)) {
            handleGetUserStatistics(request, response);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }

    /**
     * 处理获取图书统计请求
     */
    private void handleGetBookStatistics(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            Map<String, Object> result = statisticsService.getBookStatistics();
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理获取借阅统计请求
     */
    private void handleGetBorrowStatistics(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String period = RequestUtil.getStringParameter(request, "period", "month");
            Map<String, Object> result = statisticsService.getBorrowStatistics(period);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理获取用户统计请求
     */
    private void handleGetUserStatistics(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            Map<String, Object> result = statisticsService.getUserStatistics();
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理获取热门排行请求
     */
    private void handleGetRanking(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String type = RequestUtil.getStringParameter(request, "type", "book");
            int limit = RequestUtil.getIntParameter(request, "limit", 10);
            
            Map<String, Object> result = statisticsService.getRanking(type, limit);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }
}
