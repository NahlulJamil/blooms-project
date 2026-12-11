package blooms.model;

/**
 * Model data tanaman.
 */
public class Tanaman {

    private String idTanaman;
    private String namaTanaman;
    private String deskripsi;
    private int harga;
    private int stok;

    public Tanaman() {
    }

    public Tanaman(String idTanaman, String namaTanaman, String deskripsi, int harga, int stok) {
        this.idTanaman = idTanaman;
        this.namaTanaman = namaTanaman;
        this.deskripsi = deskripsi;
        this.harga = harga;
        this.stok = stok;
    }

    public String getIdTanaman() {
        return idTanaman;
    }

    public void setIdTanaman(String idTanaman) {
        this.idTanaman = idTanaman;
    }

    public String getNamaTanaman() {
        return namaTanaman;
    }

    public void setNamaTanaman(String namaTanaman) {
        this.namaTanaman = namaTanaman;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-25s | %,12d | %6d | %s",
                idTanaman, namaTanaman, harga, stok, deskripsi == null ? "" : deskripsi);
    }
}
