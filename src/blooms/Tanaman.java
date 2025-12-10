/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package blooms;

/**
 *
 * @author Nahlul Jamil
 */
public class Tanaman {
    protected  String  id_tanaman, nama_tanaman, deskripsi;
    protected int  harga, stok;
    
    public Tanaman(String id_tanaman, String nama_tanaman, String deskripsi, int harga, int stok) {
        this.id_tanaman = id_tanaman;
        this.nama_tanaman = nama_tanaman;
        this.deskripsi = deskripsi;
        this.harga = harga;
        this.stok = stok;
    }

    public String getId_tanaman() {
        return id_tanaman;
    }

    public void setId_tanaman(String id_tanaman) {
        this.id_tanaman = id_tanaman;
    }

    public String getNama_tanaman() {
        return nama_tanaman;
    }

    public void setNama_tanaman(String nama_tanaman) {
        this.nama_tanaman = nama_tanaman;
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
   
    
}
