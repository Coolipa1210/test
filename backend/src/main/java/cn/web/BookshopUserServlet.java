package cn.web;

import cn.entity.User;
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
 * 用户模块Servlet
 * 处理: /user/login, /user/register, /user/forgot-password, /user/change-password, /user/profile, /user/logout
 */
@WebServlet(name = "BookshopUserServlet", urlPatterns = {"/user/*"})
public class BookshopUserServlet extends HttpServlet {
    
    private BookshopUserService userService = new BookshopUserServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        String pathInfo = request.getPathInfo();
        
        if ("/profile".equals(pathInfo)) {
            handleGetProfile(request, response);
        } else if (pathInfo != null && pathInfo.length() > 1) {
            // /user/{username} - 查询用户详情
            String username = pathInfo.substring(1);
            handleGetUserDetail(request, response, username);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }
    
    /**
     * 处理查询用户详情请求
     */
    private void handleGetUserDetail(HttpServletRequest request, HttpServletResponse response, String username) throws IOException {
        try {
            // 验证token
            String token = request.getHeader("Authorization");
            if (JwtUtil.getUsernameFromToken(token) == null) {
                JsonUtil.sendError(response, 401, "未授权访问");
                return;
            }
            
            Map<String, Object> detail = userService.getUserDetail(username);
            if (detail != null) {
                JsonUtil.sendJsonResponse(response, 200, "查询成功", detail);
            } else {
                JsonUtil.sendError(response, 404, "用户不存在");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        String pathInfo = request.getPathInfo();
        
        if ("/login".equals(pathInfo)) {
            handleLogin(request, response);
        } else if ("/register".equals(pathInfo)) {
            handleRegister(request, response);
        } else if ("/forgot-password".equals(pathInfo)) {
            handleForgotPassword(request, response);
        } else if ("/logout".equals(pathInfo)) {
            handleLogout(request, response);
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
        
        if ("/change-password".equals(pathInfo)) {
            handleChangePassword(request, response);
        } else if ("/profile".equals(pathInfo)) {
            handleUpdateProfile(request, response);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }

    /**
     * 处理登录请求
     */
    private void handleLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            JsonNode json = readJsonBody(request);
            String username = json.has("username") ? json.get("username").asText() : null;
            String password = json.has("password") ? json.get("password").asText() : null;
            
            if (username == null || password == null) {
                JsonUtil.sendError(response, 400, "用户名和密码不能为空");
                return;
            }
            
            Map<String, Object> result = userService.login(username, password);
            if (result != null) {
                JsonUtil.sendJsonResponse(response, 200, "登录成功", result);
            } else {
                JsonUtil.sendError(response, 401, "用户名或密码错误");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理注册请求
     */
    private void handleRegister(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            JsonNode json = readJsonBody(request);
            String username = json.has("username") ? json.get("username").asText() : null;
            String password = json.has("password") ? json.get("password").asText() : null;
            String confirmPassword = json.has("confirmPassword") ? json.get("confirmPassword").asText() : null;
            String idCard = json.has("idCard") ? json.get("idCard").asText() : null;
            String phone = json.has("phone") ? json.get("phone").asText() : null;
            Integer userType = json.has("userType") ? json.get("userType").asInt() : 0;
            
            // 参数验证
            if (username == null || password == null || idCard == null || phone == null) {
                JsonUtil.sendError(response, 400, "必填参数不能为空");
                return;
            }
            
            if (!password.equals(confirmPassword)) {
                JsonUtil.sendError(response, 400, "两次密码输入不一致");
                return;
            }
            
            // 检查用户名是否已存在
            if (userService.isUsernameExists(username)) {
                JsonUtil.sendError(response, 409, "用户名已存在");
                return;
            }
            
            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setIdCard(idCard);
            user.setPhone(phone);
            user.setUserType(userType);
            
            boolean success = userService.register(user);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "注册成功", null);
            } else {
                JsonUtil.sendError(response, 500, "注册失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理忘记密码请求
     */
    private void handleForgotPassword(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            JsonNode json = readJsonBody(request);
            String username = json.has("username") ? json.get("username").asText() : null;
            String idCard = json.has("idCard") ? json.get("idCard").asText() : null;
            String phone = json.has("phone") ? json.get("phone").asText() : null;
            String newPassword = json.has("newPassword") ? json.get("newPassword").asText() : null;
            
            if (username == null || idCard == null || phone == null || newPassword == null) {
                JsonUtil.sendError(response, 400, "必填参数不能为空");
                return;
            }
            
            boolean success = userService.forgotPassword(username, idCard, phone, newPassword);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "密码重置成功", null);
            } else {
                JsonUtil.sendError(response, 400, "身份验证失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理修改密码请求
     */
    private void handleChangePassword(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            // 验证token
            String token = request.getHeader("Authorization");
            String username = JwtUtil.getUsernameFromToken(token);
            if (username == null) {
                JsonUtil.sendError(response, 401, "未授权访问");
                return;
            }
            
            JsonNode json = readJsonBody(request);
            String oldPassword = json.has("oldPassword") ? json.get("oldPassword").asText() : null;
            String newPassword = json.has("newPassword") ? json.get("newPassword").asText() : null;
            
            if (oldPassword == null || newPassword == null) {
                JsonUtil.sendError(response, 400, "必填参数不能为空");
                return;
            }
            
            boolean success = userService.changePassword(username, oldPassword, newPassword);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "密码修改成功", null);
            } else {
                JsonUtil.sendError(response, 400, "原密码错误");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理获取用户信息请求
     */
    private void handleGetProfile(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            // 验证token
            String token = request.getHeader("Authorization");
            String username = JwtUtil.getUsernameFromToken(token);
            if (username == null) {
                JsonUtil.sendError(response, 401, "未授权访问");
                return;
            }
            
            Map<String, Object> profile = userService.getUserProfile(username);
            if (profile != null) {
                JsonUtil.sendJsonResponse(response, 200, "获取成功", profile);
            } else {
                JsonUtil.sendError(response, 404, "用户不存在");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理退出登录请求
     */
    private void handleLogout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String token = request.getHeader("Authorization");
            userService.logout(token);
            JsonUtil.sendJsonResponse(response, 200, "退出成功", null);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 处理修改用户信息请求
     */
    private void handleUpdateProfile(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            // 验证token
            String token = request.getHeader("Authorization");
            String username = JwtUtil.getUsernameFromToken(token);
            if (username == null) {
                JsonUtil.sendError(response, 401, "未授权访问");
                return;
            }
            
            JsonNode json = readJsonBody(request);
            String phone = json.has("phone") ? json.get("phone").asText() : null;
            String avatar = json.has("avatar") ? json.get("avatar").asText() : null;
            
            boolean success = userService.updateProfile(username, phone, avatar);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "信息修改成功", null);
            } else {
                JsonUtil.sendError(response, 500, "修改失败");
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
