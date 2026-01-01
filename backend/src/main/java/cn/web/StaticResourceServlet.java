package cn.web;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * 静态资源服务Servlet
 * 用于提供上传文件的访问
 */
@WebServlet(name = "StaticResourceServlet", urlPatterns = {"/uploads/*"})
public class StaticResourceServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String pathInfo = request.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        
        // 解码URL
        pathInfo = URLDecoder.decode(pathInfo, StandardCharsets.UTF_8.name());
        
        // 防止路径遍历攻击
        if (pathInfo.contains("..")) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        
        // 获取文件路径 - 与UploadServlet保持一致
        String basePath = getServletContext().getRealPath("");
        File file = new File(basePath + File.separator + "uploads" + pathInfo.replace("/", File.separator));
        
        // 调试输出
        System.out.println("[StaticResourceServlet] Looking for file: " + file.getAbsolutePath());
        System.out.println("[StaticResourceServlet] File exists: " + file.exists());
        
        if (!file.exists() || !file.isFile()) {
            System.out.println("[StaticResourceServlet] File not found: " + file.getAbsolutePath());
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        
        // 添加CORS头
        response.setHeader("Access-Control-Allow-Origin", "*");
        
        // 设置Content-Type
        String contentType = getContentType(file.getName());
        response.setContentType(contentType);
        response.setContentLength((int) file.length());
        
        // 设置缓存
        response.setHeader("Cache-Control", "max-age=86400");
        
        // 输出文件
        try (FileInputStream fis = new FileInputStream(file);
             OutputStream os = response.getOutputStream()) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
        }
    }
    
    private String getContentType(String filename) {
        String lower = filename.toLowerCase();
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
            return "image/jpeg";
        } else if (lower.endsWith(".png")) {
            return "image/png";
        } else if (lower.endsWith(".gif")) {
            return "image/gif";
        } else if (lower.endsWith(".bmp")) {
            return "image/bmp";
        } else if (lower.endsWith(".webp")) {
            return "image/webp";
        } else if (lower.endsWith(".pdf")) {
            return "application/pdf";
        } else if (lower.endsWith(".doc")) {
            return "application/msword";
        } else if (lower.endsWith(".docx")) {
            return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
        } else if (lower.endsWith(".txt")) {
            return "text/plain";
        }
        return "application/octet-stream";
    }
}
