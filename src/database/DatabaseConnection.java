package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    
    private static final String URL = "jdbc:sqlite:catatan.db";
    private static Connection conn = null;
    
    public static Connection getConnection() {
        if (conn == null) {
            try {
                conn = DriverManager.getConnection(URL);
                System.out.println("Koneksi ke SQLite berhasil.");
            } catch (SQLException ex) {
                System.out.println("Error koneksi database: " + ex.getMessage());
            }
        }
        return conn;
    }
}
