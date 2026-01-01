package cn.service;

import java.util.Map;

/**
 * 统计服务接口
 */
public interface StatisticsService {
    
    /**
     * 获取图书统计信息
     */
    Map<String, Object> getBookStatistics();
    
    /**
     * 获取借阅统计信息
     */
    Map<String, Object> getBorrowStatistics(String period);
    
    /**
     * 获取用户统计信息
     */
    Map<String, Object> getUserStatistics();
    
    /**
     * 获取热门排行
     */
    Map<String, Object> getRanking(String type, int limit);
}
