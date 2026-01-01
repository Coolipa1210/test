package cn.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRecord {
    private Long id;
    private String recordId;
    private String username;
    private String bookId;
    private Date borrowDate;
    private Date returnDate;
    private Date actualReturnDate;
    private Integer status;
    private String bookName;
    private String coverImage;
}
