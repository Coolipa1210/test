package cn.web;

import cn.entity.UploadFile;
import cn.service.UploadFileService;
import cn.service.UploadFileServiceImpl;
import cn.utils.JsonUtil;
import cn.utils.JwtUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;

/**
 * 文件上传Servlet
 * 处理: /upload/avatar, /upload/book-cover, /upload/batch, /upload/files, /upload/{filename}
 */
@WebServlet(name = "UploadServlet", urlPatterns = {"/upload/*"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,      // 1 MB
    maxFileSize = 1024 * 1024 * 10,       // 10 MB
    maxRequestSize = 1024 * 1024 * 50     // 50 MB
)
public class UploadServlet extends HttpServlet {
    
    private UploadFileService uploadFileService = new UploadFileServiceImpl();
    
    // 上传目录
    private static final String UPLOAD_DIR = "uploads";
    private static final String AVATAR_DIR = "avatars";
    private static final String BOOK_COVER_DIR = "book_covers";
    private static final String DOCUMENT_DIR = "documents";
    
    // 文件大小限制（字节）
    private static final long AVATAR_MAX_SIZE = 2 * 1024 * 1024;      // 2MB
    private static final long BOOK_COVER_MAX_SIZE = 5 * 1024 * 1024;  // 5MB
    private static final long DOCUMENT_MAX_SIZE = 10 * 1024 * 1024;   // 10MB
    
    // 允许的文件类型
    private static final Set<String> IMAGE_TYPES = new HashSet<>(Arrays.asList(
        "jpg", "jpeg", "png", "gif", "bmp", "webp"
    ));
    private static final Set<String> DOCUMENT_TYPES = new HashSet<>(Arrays.asList(
        "pdf", "doc", "docx", "txt", "zip", "rar"
    ));

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        String pathInfo = request.getPathInfo();
        
        if ("/files".equals(pathInfo)) {
            handleGetFileList(request, response);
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
        
        // 检查Content-Type是否为multipart/form-data
        String contentType = request.getContentType();
        if (contentType == null || !contentType.toLowerCase().startsWith("multipart/")) {
            JsonUtil.sendError(response, 400, "请求必须使用 multipart/form-data 格式上传文件");
            return;
        }
        
        // 验证token
        String token = request.getHeader("Authorization");
        String username = JwtUtil.getUsernameFromToken(token);
        if (username == null) {
            JsonUtil.sendError(response, 401, "未授权访问");
            return;
        }
        
        String pathInfo = request.getPathInfo();
        
        if ("/avatar".equals(pathInfo)) {
            handleUploadAvatar(request, response, username);
        } else if ("/book-cover".equals(pathInfo)) {
            handleUploadBookCover(request, response, username);
        } else if ("/batch".equals(pathInfo)) {
            handleBatchUpload(request, response, username);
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
        String token = request.getHeader("Authorization");
        Integer userType = JwtUtil.getUserTypeFromToken(token);
        if (userType == null || userType != 1) {
            JsonUtil.sendError(response, 403, "权限不足");
            return;
        }
        
        String pathInfo = request.getPathInfo();
        if (pathInfo != null && pathInfo.length() > 1) {
            String filename = pathInfo.substring(1);
            handleDeleteFile(request, response, filename);
        } else {
            JsonUtil.sendError(response, 404, "接口不存在");
        }
    }

    /**
     * 上传用户头像
     */
    private void handleUploadAvatar(HttpServletRequest request, HttpServletResponse response, String uploader) throws IOException, ServletException {
        try {
            Part filePart = request.getPart("file");
            if (filePart == null) {
                JsonUtil.sendError(response, 400, "请选择文件");
                return;
            }
            
            // 检查文件大小
            if (filePart.getSize() > AVATAR_MAX_SIZE) {
                JsonUtil.sendError(response, 413, "头像文件大小不能超过2MB");
                return;
            }
            
            String originalFilename = getFileName(filePart);
            String extension = getFileExtension(originalFilename).toLowerCase();
            
            // 检查文件类型
            if (!IMAGE_TYPES.contains(extension)) {
                JsonUtil.sendError(response, 415, "不支持的文件类型，仅支持: " + IMAGE_TYPES);
                return;
            }
            
            // 可选：指定用户名（管理员可为其他用户上传）
            String targetUsername = request.getParameter("username");
            if (targetUsername == null || targetUsername.isEmpty()) {
                targetUsername = uploader;
            }
            
            // 生成文件名
            String newFilename = targetUsername + "_" + System.currentTimeMillis() + "." + extension;
            String url = "/" + UPLOAD_DIR + "/" + AVATAR_DIR + "/" + newFilename;
            
            // 保存文件
            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR + File.separator + AVATAR_DIR;
            saveFile(filePart, uploadPath, newFilename);
            
            // 保存记录
            UploadFile file = uploadFileService.saveFile(newFilename, originalFilename, url, "avatar", filePart.getSize(), uploader);
            
            if (file != null) {
                Map<String, Object> data = new HashMap<>();
                data.put("url", url);
                data.put("filename", newFilename);
                data.put("size", filePart.getSize());
                data.put("type", "image/" + extension);
                JsonUtil.sendJsonResponse(response, 200, "头像上传成功", data);
            } else {
                JsonUtil.sendError(response, 500, "保存文件记录失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 上传图书封面
     */
    private void handleUploadBookCover(HttpServletRequest request, HttpServletResponse response, String uploader) throws IOException, ServletException {
        try {
            // 检查管理员权限
            String token = request.getHeader("Authorization");
            Integer userType = JwtUtil.getUserTypeFromToken(token);
            if (userType == null || userType != 1) {
                JsonUtil.sendError(response, 403, "权限不足");
                return;
            }
            
            Part filePart = request.getPart("file");
            if (filePart == null) {
                JsonUtil.sendError(response, 400, "请选择文件");
                return;
            }
            
            // 检查文件大小
            if (filePart.getSize() > BOOK_COVER_MAX_SIZE) {
                JsonUtil.sendError(response, 413, "图书封面文件大小不能超过5MB");
                return;
            }
            
            String originalFilename = getFileName(filePart);
            String extension = getFileExtension(originalFilename).toLowerCase();
            
            // 检查文件类型
            if (!IMAGE_TYPES.contains(extension)) {
                JsonUtil.sendError(response, 415, "不支持的文件类型，仅支持: " + IMAGE_TYPES);
                return;
            }
            
            // 可选：指定图书ID
            String bookId = request.getParameter("bookId");
            String newFilename;
            if (bookId != null && !bookId.isEmpty()) {
                newFilename = bookId + "_cover." + extension;
            } else {
                newFilename = "book_" + System.currentTimeMillis() + "." + extension;
            }
            
            String url = "/" + UPLOAD_DIR + "/" + BOOK_COVER_DIR + "/" + newFilename;
            
            // 保存文件
            String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR + File.separator + BOOK_COVER_DIR;
            saveFile(filePart, uploadPath, newFilename);
            
            // 保存记录
            UploadFile file = uploadFileService.saveFile(newFilename, originalFilename, url, "book_cover", filePart.getSize(), uploader);
            
            if (file != null) {
                Map<String, Object> data = new HashMap<>();
                data.put("url", url);
                data.put("filename", newFilename);
                data.put("size", filePart.getSize());
                data.put("type", "image/" + extension);
                JsonUtil.sendJsonResponse(response, 200, "图书封面上传成功", data);
            } else {
                JsonUtil.sendError(response, 500, "保存文件记录失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 批量上传文件
     */
    private void handleBatchUpload(HttpServletRequest request, HttpServletResponse response, String uploader) throws IOException, ServletException {
        try {
            // 检查管理员权限
            String token = request.getHeader("Authorization");
            Integer userType = JwtUtil.getUserTypeFromToken(token);
            if (userType == null || userType != 1) {
                JsonUtil.sendError(response, 403, "权限不足");
                return;
            }
            
            String fileType = request.getParameter("type");
            if (fileType == null) {
                fileType = "document";
            }
            
            Collection<Part> fileParts = request.getParts();
            List<Map<String, Object>> uploadedFiles = new ArrayList<>();
            int success = 0;
            int failed = 0;
            
            for (Part part : fileParts) {
                if (part.getName().equals("files") && part.getSize() > 0) {
                    try {
                        String originalFilename = getFileName(part);
                        String extension = getFileExtension(originalFilename).toLowerCase();
                        
                        // 根据类型确定目录和大小限制
                        String subDir;
                        long maxSize;
                        if ("avatar".equals(fileType)) {
                            subDir = AVATAR_DIR;
                            maxSize = AVATAR_MAX_SIZE;
                        } else if ("book_cover".equals(fileType)) {
                            subDir = BOOK_COVER_DIR;
                            maxSize = BOOK_COVER_MAX_SIZE;
                        } else {
                            subDir = DOCUMENT_DIR;
                            maxSize = DOCUMENT_MAX_SIZE;
                        }
                        
                        if (part.getSize() > maxSize) {
                            failed++;
                            continue;
                        }
                        
                        String newFilename = fileType + "_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8) + "." + extension;
                        String url = "/" + UPLOAD_DIR + "/" + subDir + "/" + newFilename;
                        
                        String uploadPath = getServletContext().getRealPath("") + File.separator + UPLOAD_DIR + File.separator + subDir;
                        saveFile(part, uploadPath, newFilename);
                        
                        uploadFileService.saveFile(newFilename, originalFilename, url, fileType, part.getSize(), uploader);
                        
                        Map<String, Object> fileInfo = new HashMap<>();
                        fileInfo.put("url", url);
                        fileInfo.put("filename", newFilename);
                        fileInfo.put("size", part.getSize());
                        uploadedFiles.add(fileInfo);
                        success++;
                    } catch (Exception e) {
                        failed++;
                    }
                }
            }
            
            Map<String, Object> data = new HashMap<>();
            data.put("success", success);
            data.put("failed", failed);
            data.put("files", uploadedFiles);
            JsonUtil.sendJsonResponse(response, 200, "文件批量上传成功", data);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 获取文件列表
     */
    private void handleGetFileList(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            // 检查管理员权限
            String token = request.getHeader("Authorization");
            Integer userType = JwtUtil.getUserTypeFromToken(token);
            if (userType == null || userType != 1) {
                JsonUtil.sendError(response, 403, "权限不足");
                return;
            }
            
            String type = request.getParameter("type");
            int page = getIntParam(request, "page", 1);
            int pageSize = getIntParam(request, "pageSize", 10);
            
            Map<String, Object> result = uploadFileService.getFileList(type, page, pageSize);
            JsonUtil.sendJsonResponse(response, 200, "查询成功", result);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 删除文件
     */
    private void handleDeleteFile(HttpServletRequest request, HttpServletResponse response, String filename) throws IOException {
        try {
            UploadFile file = uploadFileService.getByFilename(filename);
            if (file == null) {
                JsonUtil.sendError(response, 404, "文件不存在");
                return;
            }
            
            // 删除物理文件
            String filePath = getServletContext().getRealPath("") + file.getUrl().replace("/", File.separator);
            File physicalFile = new File(filePath);
            if (physicalFile.exists()) {
                physicalFile.delete();
            }
            
            // 删除数据库记录
            boolean success = uploadFileService.deleteFile(filename);
            if (success) {
                JsonUtil.sendJsonResponse(response, 200, "文件删除成功", null);
            } else {
                JsonUtil.sendError(response, 500, "删除失败");
            }
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }

    /**
     * 保存文件到指定路径
     */
    private void saveFile(Part filePart, String uploadPath, String filename) throws IOException {
        Path path = Paths.get(uploadPath);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
        }
        
        Path filePath = Paths.get(uploadPath, filename);
        try (InputStream input = filePart.getInputStream()) {
            Files.copy(input, filePath, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    /**
     * 获取上传文件的原始文件名
     */
    private String getFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        for (String content : contentDisposition.split(";")) {
            if (content.trim().startsWith("filename")) {
                return content.substring(content.indexOf('=') + 1).trim().replace("\"", "");
            }
        }
        return "unknown";
    }

    /**
     * 获取文件扩展名
     */
    private String getFileExtension(String filename) {
        int dotIndex = filename.lastIndexOf('.');
        if (dotIndex > 0) {
            return filename.substring(dotIndex + 1);
        }
        return "";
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
}
