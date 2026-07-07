package com.ubl.laundryku.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Laundry implements Serializable {
    @SerializedName("id")
    private int id;
    @SerializedName("nama")
    private String nama;
    @SerializedName("no_hp")
    private String noHp;
    @SerializedName("jenis")
    private String jenis;
    @SerializedName("berat")
    private double berat;
    @SerializedName("harga")
    private int harga;
    @SerializedName("status")
    private String status;

    public Laundry(int id, String nama, String noHp, String jenis, double berat, int harga, String status) {
        this.id = id;
        this.nama = nama;
        this.noHp = noHp;
        this.jenis = jenis;
        this.berat = berat;
        this.harga = harga;
        this.status = status;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getNoHp() { return noHp; }
    public String getJenis() { return jenis; }
    public double getBerat() { return berat; }
    public int getHarga() { return harga; }
    public String getStatus() { return status; }
}