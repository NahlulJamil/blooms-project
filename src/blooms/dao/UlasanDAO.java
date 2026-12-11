package blooms.dao;

import blooms.config.Koneksi;
import blooms.model.Tanaman;
import blooms.model.Ulasan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Operasi CRUD untuk tabel ulasan.
 */
public class UlasanDAO {

    private static final String SELECT_ALL =
            "SELECT u.id_ulasan, u.ulasan, u.rating, "
            + "t.id_tanaman, t.nama_tanaman, t.deskripsi, t.harga, t.stok "
            + "FROM ulasan u JOIN tanaman t ON t.id_tanaman = u.id_tanaman "
            + "ORDER BY u.id_ulasan";
    private static final String SELECT_BY_TANAMAN =
            "SELECT u.id_ulasan, u.ulasan, u.rating, "
            + "t.id_tanaman, t.nama_tanaman, t.deskripsi, t.harga, t.stok "
            + "FROM ulasan u JOIN tanaman t ON t.id_tanaman = u.id_tanaman "
            + "WHERE u.id_tanaman = ? ORDER BY u.id_ulasan";
    private static final String INSERT =
            "INSERT INTO ulasan (id_tanaman, ulasan, rating) VALUES (?, ?, ?)";
    private static final String DELETE = "DELETE FROM ulasan WHERE id_ulasan = ?";

    public List<Ulasan> findAll() throws SQLException {
        List<Ulasan> daftar = new ArrayList<>();
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(mapRow(rs));
            }
        }
        return daftar;
    }

    public List<Ulasan> findByTanaman(String idTanaman) throws SQLException {
        List<Ulasan> daftar = new ArrayList<>();
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_TANAMAN)) {
            ps.setString(1, idTanaman);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(mapRow(rs));
                }
            }
        }
        return daftar;
    }

    /**
     * Menyimpan ulasan baru. ID ulasan dihasilkan oleh database dan
     * ditulis kembali ke objek {@code ulasan}.
     */
    public boolean insert(Ulasan ulasan) throws SQLException {
        if (ulasan.getTanaman() == null) {
            throw new IllegalArgumentException("Ulasan harus memiliki tanaman.");
        }

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, ulasan.getTanaman().getIdTanaman());
            ps.setString(2, ulasan.getUlasan());
            ps.setInt(3, ulasan.getRating());

            if (ps.executeUpdate() != 1) {
                return false;
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    ulasan.setIdUlasan(keys.getInt(1));
                }
            }
            return true;
        }
    }

    public boolean delete(int idUlasan) throws SQLException {
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {
            ps.setInt(1, idUlasan);
            return ps.executeUpdate() == 1;
        }
    }

    private Ulasan mapRow(ResultSet rs) throws SQLException {
        Tanaman tanaman = new Tanaman(
                rs.getString("id_tanaman"),
                rs.getString("nama_tanaman"),
                rs.getString("deskripsi"),
                rs.getInt("harga"),
                rs.getInt("stok"));

        return new Ulasan(
                rs.getInt("id_ulasan"),
                rs.getString("ulasan"),
                rs.getInt("rating"),
                tanaman);
    }
}
