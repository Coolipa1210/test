package cn.utils;
import java.sql.*;
public class DBUtils {
    private Connection conn = null;
    public Connection getConn() {
        if (null == conn) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");  //1 加载驱动
                conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/bookshop?serverTimezone=UTC&useUnicode=true&characterEncoding=UTF-8",
                        "root", "123456");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return conn;
    }

    public void closeAll(Connection conn,
                         PreparedStatement ps, ResultSet rs) {
        try {
//            if (null != rs)
//                rs.close();
//            if (null != ps)
//                ps.close();
//            if (null != conn)
//                conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
