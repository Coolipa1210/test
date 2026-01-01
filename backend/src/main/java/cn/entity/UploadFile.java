package cn.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.sql.Timestamp;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UploadFile {
    private Long id;
    private String filename;
    private String originalName;
    private String url;
    private String type;
    private Long size;
    private String uploader;
    private Timestamp uploadTime;
}
