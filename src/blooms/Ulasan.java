/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blooms;

/**
 *
 * @author Nahlul Jamil
 */
public class Ulasan {
    private int id_ulasan;
    private String ulasan;
    private int rating;
    private Tanaman tanaman;

    public Ulasan(int id_ulasan, String ulasan, int rating, Tanaman tanaman) {
        this.id_ulasan = id_ulasan;
        this.ulasan = ulasan;
        this.rating = rating;
        this.tanaman = tanaman;
    }

    public int getId_ulasan() {
        return id_ulasan;
    }

    public void setId_ulasan(int id_ulasan) {
        this.id_ulasan = id_ulasan;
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
    
}
