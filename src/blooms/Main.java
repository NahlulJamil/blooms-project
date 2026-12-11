package blooms;

import blooms.dao.TanamanDAO;
import blooms.dao.UlasanDAO;
import blooms.model.Tanaman;
import blooms.model.Ulasan;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Entry point aplikasi Blooms (antarmuka baris perintah).
 */
public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final TanamanDAO TANAMAN_DAO = new TanamanDAO();
    private static final UlasanDAO ULASAN_DAO = new UlasanDAO();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("          BLOOMS - TOKO TANAMAN");
        System.out.println("========================================");

        boolean berjalan = true;
        while (berjalan) {
            tampilkanMenu();
            int pilihan = bacaInt("Pilih menu: ");
            try {
                switch (pilihan) {
                    case 1 -> tampilkanTanaman();
                    case 2 -> cariTanaman();
                    case 3 -> tambahTanaman();
                    case 4 -> ubahTanaman();
                    case 5 -> hapusTanaman();
                    case 6 -> tampilkanUlasan();
                    case 7 -> tambahUlasan();
                    case 8 -> hapusUlasan();
                    case 0 -> berjalan = false;
                    default -> System.out.println("Menu tidak tersedia.");
                }
            } catch (SQLException e) {
                System.out.println("Gagal mengakses database: " + e.getMessage());
            }
        }

        System.out.println("Terima kasih telah menggunakan Blooms.");
    }

    private static void tampilkanMenu() {
        System.out.println();
        System.out.println("--- MENU ---");
        System.out.println("1. Lihat semua tanaman");
        System.out.println("2. Cari tanaman");
        System.out.println("3. Tambah tanaman");
        System.out.println("4. Ubah tanaman");
        System.out.println("5. Hapus tanaman");
        System.out.println("6. Lihat semua ulasan");
        System.out.println("7. Tambah ulasan");
        System.out.println("8. Hapus ulasan");
        System.out.println("0. Keluar");
    }

    private static void tampilkanTanaman() throws SQLException {
        tampilkanDaftarTanaman(TANAMAN_DAO.findAll());
    }

    private static void cariTanaman() throws SQLException {
        String keyword = bacaTeks("Kata kunci: ");
        tampilkanDaftarTanaman(TANAMAN_DAO.search(keyword));
    }

    private static void tampilkanDaftarTanaman(List<Tanaman> daftar) {
        if (daftar.isEmpty()) {
            System.out.println("Belum ada data tanaman.");
            return;
        }

        System.out.printf("%-8s | %-25s | %12s | %6s | %s%n",
                "ID", "NAMA", "HARGA", "STOK", "DESKRIPSI");
        System.out.println("-".repeat(90));
        for (Tanaman tanaman : daftar) {
            System.out.println(tanaman);
        }
    }

    private static void tambahTanaman() throws SQLException {
        System.out.println("\n-- Tambah Tanaman --");
        String id = bacaTeks("ID tanaman: ");
        if (id.isEmpty()) {
            System.out.println("ID tanaman tidak boleh kosong.");
            return;
        }
        if (TANAMAN_DAO.findById(id).isPresent()) {
            System.out.println("ID tanaman sudah digunakan.");
            return;
        }

        String nama = bacaTeks("Nama tanaman: ");
        if (nama.isEmpty()) {
            System.out.println("Nama tanaman tidak boleh kosong.");
            return;
        }

        String deskripsi = bacaTeks("Deskripsi: ");
        int harga = bacaIntMin("Harga: ", 0);
        int stok = bacaIntMin("Stok: ", 0);

        Tanaman tanaman = new Tanaman(id, nama, deskripsi, harga, stok);
        if (TANAMAN_DAO.insert(tanaman)) {
            System.out.println("Tanaman berhasil ditambahkan.");
        } else {
            System.out.println("Tanaman gagal ditambahkan.");
        }
    }

    private static void ubahTanaman() throws SQLException {
        System.out.println("\n-- Ubah Tanaman --");
        String id = bacaTeks("ID tanaman yang diubah: ");
        Tanaman tanaman = TANAMAN_DAO.findById(id).orElse(null);
        if (tanaman == null) {
            System.out.println("Tanaman tidak ditemukan.");
            return;
        }

        String nama = bacaTeks("Nama baru [" + tanaman.getNamaTanaman() + "]: ");
        if (!nama.isEmpty()) {
            tanaman.setNamaTanaman(nama);
        }

        String deskripsi = bacaTeks("Deskripsi baru [" + tanaman.getDeskripsi() + "]: ");
        if (!deskripsi.isEmpty()) {
            tanaman.setDeskripsi(deskripsi);
        }

        tanaman.setHarga(bacaIntOptional("Harga baru", tanaman.getHarga(), 0));
        tanaman.setStok(bacaIntOptional("Stok baru", tanaman.getStok(), 0));

        if (TANAMAN_DAO.update(tanaman)) {
            System.out.println("Tanaman berhasil diperbarui.");
        } else {
            System.out.println("Tanaman gagal diperbarui.");
        }
    }

    private static void hapusTanaman() throws SQLException {
        System.out.println("\n-- Hapus Tanaman --");
        String id = bacaTeks("ID tanaman yang dihapus: ");
        if (TANAMAN_DAO.findById(id).isEmpty()) {
            System.out.println("Tanaman tidak ditemukan.");
            return;
        }
        if (!konfirmasi("Hapus tanaman " + id + " beserta ulasannya? (y/n): ")) {
            System.out.println("Dibatalkan.");
            return;
        }

        if (TANAMAN_DAO.delete(id)) {
            System.out.println("Tanaman berhasil dihapus.");
        } else {
            System.out.println("Tanaman gagal dihapus.");
        }
    }

    private static void tampilkanUlasan() throws SQLException {
        List<Ulasan> daftar = ULASAN_DAO.findAll();
        if (daftar.isEmpty()) {
            System.out.println("Belum ada data ulasan.");
            return;
        }

        System.out.printf("%-6s | %-25s | %-6s | %s%n", "ID", "TANAMAN", "RATING", "ULASAN");
        System.out.println("-".repeat(90));
        for (Ulasan ulasan : daftar) {
            System.out.printf("%-6d | %-25s | %d/5    | %s%n",
                    ulasan.getIdUlasan(),
                    ulasan.getTanaman() == null ? "-" : ulasan.getTanaman().getNamaTanaman(),
                    ulasan.getRating(),
                    ulasan.getUlasan() == null ? "" : ulasan.getUlasan());
        }
    }

    private static void tambahUlasan() throws SQLException {
        System.out.println("\n-- Tambah Ulasan --");
        String idTanaman = bacaTeks("ID tanaman: ");
        Tanaman tanaman = TANAMAN_DAO.findById(idTanaman).orElse(null);
        if (tanaman == null) {
            System.out.println("Tanaman tidak ditemukan.");
            return;
        }

        String isi = bacaTeks("Ulasan: ");
        if (isi.isEmpty()) {
            System.out.println("Ulasan tidak boleh kosong.");
            return;
        }

        int rating = bacaRating("Rating (1-5): ");
        Ulasan ulasan = new Ulasan(0, isi, rating, tanaman);
        if (ULASAN_DAO.insert(ulasan)) {
            System.out.println("Ulasan #" + ulasan.getIdUlasan() + " berhasil ditambahkan.");
        } else {
            System.out.println("Ulasan gagal ditambahkan.");
        }
    }

    private static void hapusUlasan() throws SQLException {
        System.out.println("\n-- Hapus Ulasan --");
        int id = bacaIntMin("ID ulasan yang dihapus: ", 1);
        if (!konfirmasi("Hapus ulasan #" + id + "? (y/n): ")) {
            System.out.println("Dibatalkan.");
            return;
        }

        if (ULASAN_DAO.delete(id)) {
            System.out.println("Ulasan berhasil dihapus.");
        } else {
            System.out.println("Ulasan tidak ditemukan.");
        }
    }

    private static boolean konfirmasi(String label) {
        return bacaTeks(label).equalsIgnoreCase("y");
    }

    private static String bacaTeks(String label) {
        System.out.print(label);
        if (!SCANNER.hasNextLine()) {
            return "";
        }
        return SCANNER.nextLine().trim();
    }

    private static int bacaInt(String label) {
        while (true) {
            String input = bacaTeks(label);
            if (input.isEmpty()) {
                System.out.println("Input tidak boleh kosong.");
                continue;
            }
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    private static int bacaIntMin(String label, int min) {
        while (true) {
            int nilai = bacaInt(label);
            if (nilai >= min) {
                return nilai;
            }
            System.out.println("Nilai minimal " + min + ".");
        }
    }

    private static int bacaIntOptional(String label, int nilaiSekarang, int min) {
        while (true) {
            String input = bacaTeks(label + " [" + nilaiSekarang + "]: ");
            if (input.isEmpty()) {
                return nilaiSekarang;
            }
            try {
                int nilai = Integer.parseInt(input);
                if (nilai >= min) {
                    return nilai;
                }
            } catch (NumberFormatException ignored) {
                // ditangani oleh pesan di bawah
            }
            System.out.println("Masukkan angka minimal " + min + " atau kosongkan untuk mempertahankan nilai lama.");
        }
    }

    private static int bacaRating(String label) {
        while (true) {
            int nilai = bacaInt(label);
            if (nilai >= 1 && nilai <= 5) {
                return nilai;
            }
            System.out.println("Rating harus bernilai 1 sampai 5.");
        }
    }
}
