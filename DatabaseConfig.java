import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {

    // Konfigurasi Database MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/hero_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Method untuk mendapatkan koneksi database
    public static Connection getConnection() throws SQLException {

        try {
            // Memuat driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver MySQL tidak ditemukan!");
            e.printStackTrace();
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}