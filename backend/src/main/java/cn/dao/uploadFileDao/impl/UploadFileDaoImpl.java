package cn.dao.uploadFileDao.impl;

import cn.dao.uploadFileDao.UploadFileDao;
import cn.entity.UploadFile;
import cn.utils.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * 文件上传数据访问实现类
 */
public class UploadFileDaoImpl implements UploadFileDao {

    @Override
    public boolean add(UploadFile file) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "INSERT INTO upload_file (filename, original_name, url, type, size, uploader, upload_time) VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, file.getFilename());
            ps.setString(2, file.getOriginalName());
            ps.setString(3, file.getUrl());
            ps.setString(4, file.getType());
            ps.setLong(5, file.getSize());
            ps.setString(6, file.getUploader());
            ps.setTimestamp(7, file.getUploadTime() != null ? file.getUploadTime() : new java.sql.Timestamp(System.currentTimeMillis()));
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public UploadFile findById(Long id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM upload_file WHERE id = ?";
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToUploadFile(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public UploadFile findByFilename(String filename) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM upload_file WHERE filename = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, filename);
            rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToUploadFile(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<UploadFile> findPage(String type, int page, int pageSize) {
        List<UploadFile> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("SELECT * FROM upload_file");
            if (type != null && !type.isEmpty()) {
                sql.append(" WHERE type = ?");
            }
            sql.append(" ORDER BY upload_time DESC LIMIT ?, ?");
            ps = conn.prepareStatement(sql.toString());
            int index = 1;
            if (type != null && !type.isEmpty()) {
                ps.setString(index++, type);
            }
            ps.setInt(index++, (page - 1) * pageSize);
            ps.setInt(index, pageSize);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToUploadFile(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public int getTotal(String type) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM upload_file");
            if (type != null && !type.isEmpty()) {
                sql.append(" WHERE type = ?");
            }
            ps = conn.prepareStatement(sql.toString());
            if (type != null && !type.isEmpty()) {
                ps.setString(1, type);
            }
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public boolean delete(String filename) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "DELETE FROM upload_file WHERE filename = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, filename);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<UploadFile> findByUploader(String uploader) {
        List<UploadFile> list = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new DBUtils().getConn();
            String sql = "SELECT * FROM upload_file WHERE uploader = ? ORDER BY upload_time DESC";
            ps = conn.prepareStatement(sql);
            ps.setString(1, uploader);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToUploadFile(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private UploadFile mapResultSetToUploadFile(ResultSet rs) throws Exception {
        UploadFile file = new UploadFile();
        file.setId(rs.getLong("id"));
        file.setFilename(rs.getString("filename"));
        file.setOriginalName(rs.getString("original_name"));
        file.setUrl(rs.getString("url"));
        file.setType(rs.getString("type"));
        file.setSize(rs.getLong("size"));
        file.setUploader(rs.getString("uploader"));
        file.setUploadTime(rs.getTimestamp("upload_time"));
        return file;
    }
}
