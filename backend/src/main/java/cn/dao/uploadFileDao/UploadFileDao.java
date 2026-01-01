package cn.dao.uploadFileDao;

import cn.entity.UploadFile;
import java.util.List;

/**
 * 文件上传数据访问接口
 */
public interface UploadFileDao {
    
    /**
     * 添加文件记录
     */
    boolean add(UploadFile file);
    
    /**
     * 根据ID查询
     */
    UploadFile findById(Long id);
    
    /**
     * 根据文件名查询
     */
    UploadFile findByFilename(String filename);
    
    /**
     * 分页查询文件列表
     */
    List<UploadFile> findPage(String type, int page, int pageSize);
    
    /**
     * 获取文件总数
     */
    int getTotal(String type);
    
    /**
     * 删除文件记录
     */
    boolean delete(String filename);
    
    /**
     * 根据上传者查询
     */
    List<UploadFile> findByUploader(String uploader);
}
