package cn.web;

import cn.service.BookshopUserService;
import cn.service.BookshopUserServiceImpl;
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
import java.util.Map;

/**
 * 管理员用户管理Servlet
 * 处理: /admin/user/list, /admin/user, /admin/user/{username}
 */
@WebServlet(name = "AdminUserServlet", urlPatterns = {"/admin/user/*"})
public class AdminUserServlet extends HttpServlet {
    
    private BookshopUserService userService = new BookshopUserServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        // 验证管理员权限
        if (!checkAdminPermission(request, response)) {
            return;
        }
        
        String pathInfo = request.getPathInfo();
        
        if ("/list".equals(pathInfo)) {
            handleGetUserList(request, response);
        } else if (pathInfo != null && pathInfo.length() > 1) {
            // /admin/user/{username}
            String username = pathInfo.substring(1);
            handleGetUserDetail(request, response, username);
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
        
        // 验证管理员权限
        if (!checkAdminPermission(request, response)) {
            return;
        }
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo == null || "/".equals(pathInfo)) {
            handleUpdateUser(request, response);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        // 验证管理员权限
        if (!checkAdminPermission(request, response)) {
            return;
        }
        
        String pathInfo = request.getPathInfo();
        
        if (pathInfo != null && pathInfo.length() > 1) {
            String username = pathInfo.substring(1);
            handleDeleteUser(request, response, username);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }

    /**
     * 检查管理员权限
     */
    private boolean checkAdminPermission(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String token = request.getHeader("Authorization");
        String username = JwtUtil.getUsernameFromToken(token);
        Integer userType = JwtUtil.getUserTypeFromToken(token);
        
        if (username == null) {
            JsonUtil.sendError(response, 401, "未授权访问");
            return false;
        }
        
        if (userType == null || userType != 1) {
            JsonUtil.sendError(response, 403, "权限不足");
            return false;
        }
        
        return true;
    }

    /**
     * 获取用户列表
     */
    private void handleGetUserList(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int page = getIntParam(request, "page", 1);
            int pageSize = getIntParam(request, "pageSize", 10);
            String username = request.getParameter("username");
            String userTypeStr = request.getParameter("userType");
            Integer userType = userTypeStr != null && !userTypeStr.isEmpty() ? Integer.parseInt(userTypeStr) : null;
            
            Map<String, Object> result = userService.getUserList(page, pageSize, username, userType);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 获取用户详情
     */
    private void handleGetUserDetail(HttpServletRequest request, HttpServletResponse response, String username) throws IOException {
        try {
            Map<String, Object> result = userService.getUserDetail(username);
            if (result != null) {
                JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
            } else {
                JsonUtil.sendError(response, 404, "用户不存在");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 管理员修改用户信息
     */
    private void handleUpdateUser(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            JsonNode json = readJsonBody(request);
            String username = json.has("username") ? json.get("username").asText() : null;
            Integer userType = json.has("userType") ? json.get("userType").asInt() : null;
            String phone = json.has("phone") ? json.get("phone").asText() : null;
            
            if (username == null) {
                JsonUtil.sendError(response, 400, "用户名不能为空");
                return;
            }
            
            boolean success = userService.updateByAdmin(username, userType, phone);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "用户信息修改成功", null);
            } else {
                JsonUtil.sendError(response, 500, "修改失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 删除用户
     */
    private void handleDeleteUser(HttpServletRequest request, HttpServletResponse response, String username) throws IOException {
        try {
            boolean success = userService.deleteUser(username);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "用户删除成功", null);
            } else {
                JsonUtil.sendError(response, 500, "删除失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    private int getIntParam(HttpServletRequest request, String name, int defaultValue) {
        String value = request.getParameter(name);
        if (value != null && !value.isEmpty()) {
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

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
