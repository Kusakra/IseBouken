package com.kusakra.game.isebouken.util;
import java.sql.*;

/**
 * @author KUSA
 * 建立数据库连接
 * 执行查询
 */
public class DBUtil {
    private static final String URL = "jdbc:postgresql://localhost:5432/IseBouken";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456";

    //加载驱动
    //static块：仅在类第一次被加载时执行
    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    //建立连接
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    //关闭连接
    public static void close(Connection conn, Statement st, ResultSet rs) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (st != null) {
                st.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //重载
    public static void close(Connection conn, Statement st) {close(conn, st, null);}
    public static void close(Connection conn) {close(conn, null);}

    /* 查询 */
    public static void sqlQuery(String sql) {
        try {
            Connection conn = getConnection();
            conn.prepareStatement(sql).execute();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
