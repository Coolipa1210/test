package cn.utils;

import javax.servlet.http.HttpServletRequest;
import java.sql.Date; //add by han
import java.text.ParseException;

public class RequestUtil {
    public static Integer getIntParameter(HttpServletRequest request, String paramName, Integer defaultValue) {
        String value = request.getParameter(paramName);
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static String getStringParameter(HttpServletRequest request, String paramName, String defaultValue) {
        String value = request.getParameter(paramName);
        return (value == null || value.trim().isEmpty()) ? defaultValue : value.trim();
    }
    //add by han 20251030 用于处理日期参数-待测试
    public static Date getDateParameter(HttpServletRequest request, String paramName, Date defaultValue) {
        String value = request.getParameter(paramName);
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Date.valueOf(value.trim());//DateUtils.parseDate(value.trim());
        } catch (Exception e) {
            return defaultValue;
        }
    }
}

//    使用示例
//    int pageSize = RequestUtil.getIntParameter(request, "pageSize", 10);
//    int pageNum = RequestUtil.getIntParameter(request, "pageNum", 1);