package controller;

import config.Database;
import java.sql.*;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class AbsensiController {
    public void tampilData(JTable table){
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("NIS");
        model.addColumn("Nama");
        model.addColumn("Kelas");
        model.addColumn("Tanggal");
        model.addColumn("Status");

        try{
            Connection conn = Database.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM absensi");

            while (rs.next()) {
                model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("nis"),
                rs.getString("nama"),    
                rs.getString("kelas"),   
                rs.getDate("tanggal"),
                rs.getString("status")
            });

            }
            table.setModel(model);
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void tambah(String nis, String nama, String kelas, String tanggal, String status){
        try{
            Connection conn = Database.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO absensi VALUES (null,?,?,?,?,?)"
            );
            ps.setString(1, nis);
            ps.setString(2, nama);
            ps.setString(3, kelas);
            ps.setString(4, tanggal);
            ps.setString(5, status);
            ps.executeUpdate();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void update(int id, String nis, String nama, String kelas, String tanggal, String status){
        try{
            Connection conn = Database.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "UPDATE absensi SET nis=?, nama=?, kelas=?, tanggal=?, status=? WHERE id=?"
            );
            ps.setString(1, nis);
            ps.setString(2, nama);
            ps.setString(3, kelas);
            ps.setString(4, tanggal);
            ps.setString(5, status);
            ps.setInt(6, id);
            ps.executeUpdate();
        } catch (Exception e){
            e.printStackTrace();
        }
    } 

    public void hapus(int id){
        try{
            Connection conn = Database.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM absensi WHERE id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public int getJumlahByStatus(String status){
        int total = 0;
        try{
            Connection conn = Database.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT COUNT(*) FROM absensi WHERE status=?"
            );
            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return total;
    }

    public int getTotalAbsensi(){
        int total = 0;
        try{
            Connection conn = Database.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT COUNT(*) FROM absensi"
            );
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return total;
    }
}
