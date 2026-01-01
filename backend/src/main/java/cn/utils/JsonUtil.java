package cn.utils;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class JsonUtil {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static void sendJsonResponse(HttpServletResponse response,
                                        int statusCode,
                                        String message,
                                        Object data) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(statusCode);
        Map<String, Object> responseMap = new HashMap<>();
        responseMap.put("code", statusCode);
        responseMap.put("message", message);
        responseMap.put("data", data);
        String json = objectMapper.writeValueAsString(responseMap);
        PrintWriter out = response.getWriter();
        out.print(json);
        out.flush();
    }
    public static void sendSuccess(HttpServletResponse response, Object data) throws IOException {
        sendJsonResponse(response, 200, "操作成功", data);
    }
    public static void sendError(HttpServletResponse response, int code, String message) throws IOException {
        sendJsonResponse(response, code, message, null);
    }
    //注解用，将对象转换为JSON字符串，用于API文档中的示例
    public static String toJson(Object obj) {
        try {
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException("JSON conversion error", e);
        }
    }
    //注解用，将JSON字符串转换为对象，用于API文档中的示例
    public static <T> T fromJson(String json, Class<T> clazz) {
        try {
            return objectMapper.readValue(json, clazz);
        } catch (Exception e) {
            throw new RuntimeException("JSON conversion error", e);
        }
    }
}
