package com.ubl.laundryku.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.ubl.laundryku.R;
import com.ubl.laundryku.adapter.JasaAdapter;
import com.ubl.laundryku.api.ApiClient;
import com.ubl.laundryku.model.Jasa;
import com.ubl.laundryku.response.ResponseJasa;
import com.ubl.laundryku.response.ResponseMessage;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class KelolaJasaActivity extends AppCompatActivity {

    private RecyclerView rvJasa;
    private MaterialButton btnTambah;
    private JasaAdapter adapter;
    private List<Jasa> listJasa = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kelola_jasa);

        rvJasa = findViewById(R.id.rvJasa);
        btnTambah = findViewById(R.id.btnTambahJasaBaru);

        rvJasa.setLayoutManager(new LinearLayoutManager(this));

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(KelolaJasaActivity.this, FormJasaActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDataJasa(); // Memastikan data selalu segar saat kembali dari form input/edit
    }

    private void loadDataJasa() {
        ApiClient.getClient().getDaftarJasa().enqueue(new Callback<ResponseJasa>() {
            @Override
            public void onResponse(Call<ResponseJasa> call, Response<ResponseJasa> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isStatus()) {
                    listJasa = response.body().getData();

                    adapter = new JasaAdapter(listJasa, new JasaAdapter.OnJasaClickListener() {
                        @Override
                        public void onEditClick(Jasa jasa) {
                            // Lempar data ke FormJasaActivity untuk diedit
                            Intent intent = new Intent(KelolaJasaActivity.this, FormJasaActivity.class);
                            intent.putExtra("DATA_JASA", jasa);
                            startActivity(intent);
                        }

                        @Override
                        public void onHapusClick(Jasa jasa) {
                            // Konfirmasi Dialog sebelum menghapus data
                            new AlertDialog.Builder(KelolaJasaActivity.this)
                                    .setTitle("Hapus Data Jasa")
                                    .setMessage("Apakah Anda yakin ingin menghapus paket '" + jasa.getNamaJasa() + "'?")
                                    .setPositiveButton("Ya", (dialog, which) -> prosesHapusJasa(jasa.getId()))
                                    .setNegativeButton("Batal", null)
                                    .show();
                        }
                    });
                    rvJasa.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<ResponseJasa> call, Throwable t) {
                Toast.makeText(KelolaJasaActivity.this, "Gagal memuat data server", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void prosesHapusJasa(int id) {
        ApiClient.getClient().hapusJasa("delete", id).enqueue(new Callback<ResponseMessage>() {
            @Override
            public void onResponse(Call<ResponseMessage> call, Response<ResponseMessage> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(KelolaJasaActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    loadDataJasa(); // Refresh List RecyclerView setelah dihapus
                }
            }

            @Override
            public void onFailure(Call<ResponseMessage> call, Throwable t) {
                Toast.makeText(KelolaJasaActivity.this, "Gagal menghapus data jaringan", Toast.LENGTH_SHORT).show();
            }
        });
    }
}