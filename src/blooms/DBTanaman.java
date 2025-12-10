package blooms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DBTanaman {
    private Connection conn;
    private final Koneksi k = new Koneksi();

    // SELECT
    public ArrayList<Tanaman> getTanaman() throws SQLException {
        ArrayList<Tanaman> tanaman = new ArrayList<>();

        conn = k.getConnection();

        String query = "SELECT * FROM tanaman";
        PreparedStatement ps = conn.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            String id_tanaman = rs.getString("id_tanaman");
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

    // INSERT
    public boolean insertTanaman(Tanaman t) throws SQLException {
        conn = k.getConnection();

        String kueri = "INSERT INTO tanaman(id_tanaman ,nama_tanaman, deskripsi, harga, stok) VALUES(?,?,?,?)";
        PreparedStatement ps = conn.prepareStatement(kueri);
        ps.setString(1, t.getId_tanaman());
        ps.setString(2, t.getNama_tanaman());
        ps.setString(3, t.getDeskripsi());
        ps.setInt(2, t.getHarga());
        ps.setInt(2, t.getStok());
       
        int rowAffected = ps.executeUpdate();

        ps.close();
        conn.close();
        return rowAffected == 1;
    }

    // UPDATE
    public boolean updateTanaman(Tanaman t) throws SQLException {
        conn = k.getConnection();

        String kueri = "UPDATE tanaman SET nama_tanaman=?, deskripsi=?, harga=?, stok=? WHERE id_tanaman=?";
        PreparedStatement ps = conn.prepareStatement(kueri);
        ps.setString(1, t.getId_tanaman());
        ps.setString(2, t.getNama_tanaman());
        ps.setString(3, t.getDeskripsi());
        ps.setInt(2, t.getHarga());
        ps.setInt(2, t.getStok());

        int rowAffected = ps.executeUpdate();

        ps.close();
        conn.close();
        return rowAffected == 1;
    }

     // DELETE
    public boolean deleteTanaman(String id) throws SQLException {
        conn = k.getConnection();

        String kueri = "DELETE FROM tanaman WHERE id_tanaman=?";
        PreparedStatement ps = conn.prepareStatement(kueri);
        ps.setString(1, id);

        int rowAffected = ps.executeUpdate();

        ps.close();
        conn.close();
        return rowAffected == 1;
    }

       // SEARCH
    public ArrayList<Tanaman> cariTanaman(String keyword) throws SQLException {
        ArrayList<Tanaman> tanaman = new ArrayList<>();

        conn = k.getConnection();

        String kueri = "SELECT * FROM tanaman WHERE nama_tanaman LIKE ? OR deskripsi = ? OR harga = ? OR stok = ?";
        PreparedStatement ps = conn.prepareStatement(kueri);
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, keyword);
        ps.setString(3, keyword);

        ResultSet rs = ps.executeQuery();

         while (rs.next()) {
            String id_tanaman = rs.getString("id_tanaman");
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
