package blooms.dao;

import blooms.config.Koneksi;
import blooms.model.Tanaman;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Operasi CRUD untuk tabel tanaman.
 */
public class TanamanDAO {

    private static final String SELECT_ALL =
            "SELECT id_tanaman, nama_tanaman, deskripsi, harga, stok FROM tanaman";
    private static final String SELECT_BY_ID = SELECT_ALL + " WHERE id_tanaman = ?";
    private static final String SELECT_BY_KEYWORD =
            SELECT_ALL + " WHERE nama_tanaman LIKE ? OR deskripsi LIKE ? ORDER BY nama_tanaman";
    private static final String INSERT =
            "INSERT INTO tanaman (id_tanaman, nama_tanaman, deskripsi, harga, stok) VALUES (?, ?, ?, ?, ?)";
    private static final String UPDATE =
            "UPDATE tanaman SET nama_tanaman = ?, deskripsi = ?, harga = ?, stok = ? WHERE id_tanaman = ?";
    private static final String DELETE = "DELETE FROM tanaman WHERE id_tanaman = ?";

    public List<Tanaman> findAll() throws SQLException {
        List<Tanaman> daftar = new ArrayList<>();
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(mapRow(rs));
            }
        }
        return daftar;
    }

    public Optional<Tanaman> findById(String idTanaman) throws SQLException {
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID)) {
            ps.setString(1, idTanaman);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    public List<Tanaman> search(String keyword) throws SQLException {
        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }

        List<Tanaman> daftar = new ArrayList<>();
        String pola = "%" + keyword.trim() + "%";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_KEYWORD)) {
            ps.setString(1, pola);
            ps.setString(2, pola);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(mapRow(rs));
                }
            }
        }
        return daftar;
    }

    public boolean insert(Tanaman tanaman) throws SQLException {
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT)) {
            ps.setString(1, tanaman.getIdTanaman());
            ps.setString(2, tanaman.getNamaTanaman());
            ps.setString(3, tanaman.getDeskripsi());
            ps.setInt(4, tanaman.getHarga());
            ps.setInt(5, tanaman.getStok());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean update(Tanaman tanaman) throws SQLException {
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {
            ps.setString(1, tanaman.getNamaTanaman());
            ps.setString(2, tanaman.getDeskripsi());
            ps.setInt(3, tanaman.getHarga());
            ps.setInt(4, tanaman.getStok());
            ps.setString(5, tanaman.getIdTanaman());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(String idTanaman) throws SQLException {
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {
            ps.setString(1, idTanaman);
            return ps.executeUpdate() == 1;
        }
    }

    private Tanaman mapRow(ResultSet rs) throws SQLException {
        return new Tanaman(
                rs.getString("id_tanaman"),
                rs.getString("nama_tanaman"),
                rs.getString("deskripsi"),
                rs.getInt("harga"),
                rs.getInt("stok"));
    }
}
