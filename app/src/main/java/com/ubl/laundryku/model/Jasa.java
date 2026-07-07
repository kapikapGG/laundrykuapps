package com.ubl.laundryku.model;

import java.io.Serializable;

public class Jasa implements Serializable {
    private int id;
    private String nama_jasa;
    private int harga_per_kg;

    public int getId() { return id; }
    public String getNamaJasa() { return nama_jasa; }
    public int getHargaPerKg() { return harga_per_kg; }

    // PENTING: Method ini yang mengatur teks apa yang muncul di dalam Spinner transaksi!
    @Override
    public String toString() {
        return nama_jasa;
    }
}