package com.ubl.laundryku.api;

import com.ubl.laundryku.response.ResponseJasa;
import com.ubl.laundryku.response.ResponseLaundry;
import com.ubl.laundryku.response.ResponseMessage;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {
    @GET("read.php")
    Call<ResponseLaundry> getLaundryData(
            @Query("search") String search,
            @Query("status") String status
    );

    @GET("detail.php")
    Call<ResponseLaundry> getLaundryDetail(
            @Query("id") int id
    );

    @FormUrlEncoded
    @POST("create.php")
    Call<ResponseMessage> createLaundry(
            @Field("nama") String nama,
            @Field("no_hp") String noHp,
            @Field("jenis") String jenis,
            @Field("berat") double berat,
            @Field("harga") int harga,
            @Field("status") String status
    );

    @FormUrlEncoded
    @POST("update.php")
    Call<ResponseMessage> updateLaundry(
            @Field("id") int id,
            @Field("nama") String nama,
            @Field("no_hp") String noHp,
            @Field("jenis") String jenis,
            @Field("berat") double berat,
            @Field("harga") int harga,
            @Field("status") String status
    );

    @GET("delete.php")
    Call<ResponseMessage> deleteLaundry(
            @Query("id") int id
    );

    // ==========================================
    // 📌 BAGIAN MANAGE JASA (SUDAH DISELARASKAN)
    // ==========================================

    @GET("manage_jasa.php")
    Call<ResponseJasa> getDaftarJasa();

    @FormUrlEncoded
    @POST("manage_jasa.php") // Tanpa action, otomatis masuk ke 'AKSI TAMBAH JASA BARU' di PHP
    Call<ResponseMessage> tambahJasa(
            @Field("nama_jasa") String namaJasa,
            @Field("harga_per_kg") int hargaPerKg
    );

    @FormUrlEncoded
    @POST("manage_jasa.php") // Diubah dari @PUT menjadi @POST agar sesuai dengan ($action === 'update')
    Call<ResponseMessage> updateJasa(
            @Field("action") String action, // Harus mengirim teks "update"
            @Field("id") int id,
            @Field("nama_jasa") String namaJasa,
            @Field("harga_per_kg") int hargaPerKg
    );

    @FormUrlEncoded
    @POST("manage_jasa.php") // Menembak file yang sama dengan parameter action 'delete'
    Call<ResponseMessage> hapusJasa(
            @Field("action") String action, // Harus mengirim teks "delete"
            @Field("id") int id
    );
}