package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    // 資料庫連線設定（上傳 GitHub 時請保留範例密碼，避免真實密碼外洩）
    private static final String URL = "jdbc:mysql://localhost:3306/toast_group_buy?useSSL=false&serverTimezone=Asia/Taipei&characterEncoding=utf8";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    static {
        try {
            // 載入 MySQL JDBC 驅動程式
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("找不到 MySQL JDBC 驅動程式，請確認已匯入 mysql-connector-j！");
            e.printStackTrace();
        }
    }

    /**
     * 取得資料庫連線物件
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
