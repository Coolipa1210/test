package cn.service;

import cn.dao.uploadFileDao.UploadFileDao;
import cn.dao.uploadFileDao.impl.UploadFileDaoImpl;
import cn.entity.UploadFile;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 文件上传服务实现类
 */
public class UploadFileServiceImpl implements UploadFileService {
    
    private UploadFileDao uploadFileDao = new UploadFileDaoImpl();

    @Override
    public UploadFile saveFile(String filename, String originalName, String url, String type, long size, String uploader) {
        UploadFile file = new UploadFile();
        file.setFilename(filename);
        file.setOriginalName(originalName);
        file.setUrl(url);
        file.setType(type);
        file.setSize(size);
        file.setUploader(uploader);
        file.setUploadTime(new Timestamp(System.currentTimeMillis()));
        
        if (uploadFileDao.add(file)) {
            return file;
        }
        return null;
    }

    @Override
    public Map<String, Object> getFileList(String type, int page, int pageSize) {
        Map<String, Object> result = new HashMap<>();
        List<UploadFile> files = uploadFileDao.findPage(type, page, pageSize);
        int total = uploadFileDao.getTotal(type);
        
        List<Map<String, Object>> fileList = new ArrayList<>();
        for (UploadFile file : files) {
            Map<String, Object> fileMap = new HashMap<>();
            fileMap.put("id", file.getId());
            fileMap.put("filename", file.getFilename());
            fileMap.put("url", file.getUrl());
            fileMap.put("type", file.getType());
            fileMap.put("size", file.getSize());
            fileMap.put("uploadTime", file.getUploadTime() != null ? file.getUploadTime().toString() : null);
            fileMap.put("uploader", file.getUploader());
            fileList.add(fileMap);
        }
        
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);
        result.put("files", fileList);
        return result;
    }

    @Override
    public boolean deleteFile(String filename) {
        return uploadFileDao.delete(filename);
    }

    @Override
    public UploadFile getByFilename(String filename) {
        return uploadFileDao.findByFilename(filename);
    }
}
