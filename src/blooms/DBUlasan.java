/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blooms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import blooms.Ulasan;

/**
 *
 * @author Nahlul Jamil
 */
public class DBUlasan {
    private Connection conn;
    private final Koneksi k = new Koneksi();

    // SELECT
    public ArrayList<Ulasan> getUlasan() throws SQLException {
        ArrayList<Ulasan> ulasan = new ArrayList<>();

        conn = k.getConnection();

        String query = "SELECT * FROM ulasan";
        PreparedStatement ps = conn.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            String id_ulasan = rs.getString("id_tanaman");
            String nama_tanaman = rs.getString("nama_tanaman");
            String deskripsi = rs.getString("deskripsi");
            int harga = rs.getInt("harga");
            int stok = rs.getInt("stok");

            Tanaman t = new Tanaman(id_tanaman, nama_tanaman, deskripsi, harga, stok);
            tanaman.add(t);
        }
        rs.close();
        ps.close();
        conn.close();
        return tanaman;
    }
}
