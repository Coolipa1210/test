package cn.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal;
import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {
    private String bookId;
    private String bookName;
    private String author;
    private String publisher;
    private BigDecimal price;
    private String category;
    private Integer isBorrowed;
    private Integer borrowCount;
    private Date addDate;
    private String coverImage;
}
