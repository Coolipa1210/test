package cn.service;

import cn.entity.UploadFile;
import java.util.Map;

/**
 * 文件上传服务接口
 */
public interface UploadFileService {
    
    /**
     * 保存文件记录
     */
    UploadFile saveFile(String filename, String originalName, String url, String type, long size, String uploader);
    
    /**
     * 获取文件列表
     */
    Map<String, Object> getFileList(String type, int page, int pageSize);
    
    /**
     * 删除文件
     */
    boolean deleteFile(String filename);
    
    /**
     * 根据文件名获取文件信息
     */
    UploadFile getByFilename(String filename);
}
