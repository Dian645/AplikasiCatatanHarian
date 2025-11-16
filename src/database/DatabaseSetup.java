package database;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void initialize() {
        
        String sqlCreate = "CREATE TABLE IF NOT EXISTS catatan ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "judul TEXT NOT NULL, "
                + "isi TEXT NOT NULL, "
                + "tanggal TEXT NOT NULL"
                + ");";
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            stmt.execute(sqlCreate);
            
            System.out.println("Tabel catatan siap digunakan.");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
