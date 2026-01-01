package cn.web;

import cn.service.BookService;
import cn.service.BookServiceImpl;
import cn.utils.JsonUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 图书分类Servlet
 * 处理: /categories
 */
@WebServlet(name = "BookCategoriesServlet", urlPatterns = {"/categories"})
public class BookCategoriesServlet extends HttpServlet {
    
    private BookService bookService = new BookServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        
        try {
            List<String> categories = bookService.getAllCategories();
            JsonUtil.sendJsonResponse(response, 200, "获取成功", categories);
        } catch (Exception e) {
            JsonUtil.sendError(response, 500, "服务器内部错误: " + e.getMessage());
        }
    }
}
