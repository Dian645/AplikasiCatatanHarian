package model;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CatatanDAO {
    
    // CREATE
    public void insert(Catatan c) {
        String sql = "INSERT INTO catatan (judul, isi, tanggal) VALUES (?, ?, ?)";

        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, c.getJudul());
            pst.setString(2, c.getIsi());
            pst.setString(3, c.getTanggal());
            
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void update(Catatan c) {
        String sql = "UPDATE catatan SET judul=?, isi=?, tanggal=? WHERE id=?";

        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setString(1, c.getJudul());
            pst.setString(2, c.getIsi());
            pst.setString(3, c.getTanggal());
            pst.setInt(4, c.getId());
            
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM catatan WHERE id=?";

        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            
            pst.setInt(1, id);
            
            pst.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    public List<Catatan> getAll() {
        List<Catatan> list = new ArrayList<>();
        String sql = "SELECT * FROM catatan ORDER BY id DESC";

        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();


            while (rs.next()) {
                Catatan c = new Catatan(
                        rs.getInt("id"),
                        rs.getString("judul"),
                        rs.getString("isi"),
                        rs.getString("tanggal")
                );
                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    
}
