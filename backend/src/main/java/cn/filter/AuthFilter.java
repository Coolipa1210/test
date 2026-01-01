package cn.filter;

import cn.utils.JsonUtil;
import cn.utils.JwtUtil;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Token认证过滤器
 * 验证请求中的JWT Token，保护需要认证的接口
 */
@WebFilter(filterName = "AuthFilter", urlPatterns = "/*")
public class AuthFilter implements Filter {

    // 白名单：不需要认证的接口
    private static final List<String> WHITE_LIST = Arrays.asList(
            "/user/login",
            "/user/register",
            "/user/forgot-password",
            "/common/categories",
            "/common/time",
            "/uploads"
    );

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // 获取请求路径
        String uri = req.getRequestURI();
        String contextPath = req.getContextPath();
        String path = uri.substring(contextPath.length());

        // 预检请求直接放行
        if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
            chain.doFilter(request, response);
            return;
        }

        // 白名单接口直接放行
        if (isWhiteListed(path)) {
            chain.doFilter(request, response);
            return;
        }

        // 验证Token
        String token = req.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            sendUnauthorized(res, "未提供认证Token");
            return;
        }

        // 验证Token有效性并获取用户信息
        java.util.Map<String, Object> tokenInfo = JwtUtil.verifyToken(token);
        if (tokenInfo == null) {
            sendUnauthorized(res, "Token无效或已过期");
            return;
        }

        // 获取用户信息并存入request属性，供后续使用
        String username = (String) tokenInfo.get("username");
        Integer userType = (Integer) tokenInfo.get("userType");
        if (username != null) {
            req.setAttribute("currentUsername", username);
            req.setAttribute("currentUserType", userType);
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }

    /**
     * 检查路径是否在白名单中
     */
    private boolean isWhiteListed(String path) {
        if (path == null) return false;
        for (String whitePath : WHITE_LIST) {
            if (path.contains(whitePath)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 发送401未授权响应
     */
    private void sendUnauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        JsonUtil.sendError(response, 401, message);
    }
}
