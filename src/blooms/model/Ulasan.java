package blooms.model;

/**
 * Model data ulasan untuk sebuah tanaman.
 */
public class Ulasan {

    private int idUlasan;
    private String ulasan;
    private int rating;
    private Tanaman tanaman;

    public Ulasan() {
    }

    public Ulasan(int idUlasan, String ulasan, int rating, Tanaman tanaman) {
        this.idUlasan = idUlasan;
        this.ulasan = ulasan;
        this.rating = rating;
        this.tanaman = tanaman;
    }

    public int getIdUlasan() {
        return idUlasan;
    }

    public void setIdUlasan(int idUlasan) {
        this.idUlasan = idUlasan;
    }

    public String getUlasan() {
        return ulasan;
    }

    public void setUlasan(String ulasan) {
        this.ulasan = ulasan;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public Tanaman getTanaman() {
        return tanaman;
    }

    public void setTanaman(Tanaman tanaman) {
        this.tanaman = tanaman;
    }

    @Override
    public String toString() {
        String namaTanaman = tanaman == null ? "-" : tanaman.getNamaTanaman();
        return String.format("[%d] %s | %d/5 | %s",
                idUlasan, namaTanaman, rating, ulasan == null ? "" : ulasan);
    }
}
