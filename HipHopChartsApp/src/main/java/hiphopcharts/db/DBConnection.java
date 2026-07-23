package hiphopcharts.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/hiphop_charts_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // sesuaikan dengan password MySQL kamu (XAMPP default: kosong)

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL JDBC tidak ditemukan. Pastikan JAR sudah ditambahkan ke Libraries.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}