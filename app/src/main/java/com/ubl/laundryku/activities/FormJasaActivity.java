package com.ubl.laundryku.activities;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.ubl.laundryku.R;
import com.ubl.laundryku.api.ApiClient;
import com.ubl.laundryku.api.ApiService;
import com.ubl.laundryku.model.Jasa;
import com.ubl.laundryku.response.ResponseMessage;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormJasaActivity extends AppCompatActivity {

    private TextInputEditText etNamaJasa, etHargaJasa;
    private MaterialButton btnSimpanJasa;
    private TextView tvTitle;
    private ApiService apiService;
    private boolean isEdit = false;
    private int idJasa = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_jasa);

        tvTitle = findViewById(R.id.tvFormJasaTitle);
        etNamaJasa = findViewById(R.id.etNamaJasa);
        etHargaJasa = findViewById(R.id.etHargaJasa);
        btnSimpanJasa = findViewById(R.id.btnSimpanJasa);

        apiService = ApiClient.getClient();

        if (getIntent().hasExtra("DATA_JASA")) {
            isEdit = true;
            Jasa dataJasa = (Jasa) getIntent().getSerializableExtra("DATA_JASA");
            if (dataJasa != null) {
                idJasa = dataJasa.getId();
                etNamaJasa.setText(dataJasa.getNamaJasa());
                etHargaJasa.setText(String.valueOf(dataJasa.getHargaPerKg()));
                tvTitle.setText("Edit Data Jasa Master");
                btnSimpanJasa.setText("Update Data Jasa");
            }
        }

        btnSimpanJasa.setOnClickListener(v -> {
            String nama = etNamaJasa.getText().toString().trim();
            String hargaStr = etHargaJasa.getText().toString().trim();

            if (nama.isEmpty() || hargaStr.isEmpty()) {
                Toast.makeText(this, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show();
                return;
            }

            int harga = Integer.parseInt(hargaStr);

            if (isEdit) {
                prosesUpdateJasa(idJasa, nama, harga);
            } else {
                prosesTambahJasa(nama, harga);
            }
        });
    }

    private void prosesTambahJasa(String nama, int harga) {
        apiService.tambahJasa(nama, harga).enqueue(new Callback<ResponseMessage>() {
            @Override
            public void onResponse(Call<ResponseMessage> call, Response<ResponseMessage> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(FormJasaActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    if (response.body().isStatus()) finish();
                }
            }

            @Override
            public void onFailure(Call<ResponseMessage> call, Throwable t) {
                Toast.makeText(FormJasaActivity.this, "Gagal koneksi internet server", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void prosesUpdateJasa(int id, String nama, int harga) {
        // 🔥 KUNCI UTAMA: Selipkan string "update" di parameter pertama agar sinkron dengan ApiService dan PHP
        apiService.updateJasa("update", id, nama, harga).enqueue(new Callback<ResponseMessage>() {
            @Override
            public void onResponse(Call<ResponseMessage> call, Response<ResponseMessage> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Toast.makeText(FormJasaActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    if (response.body().isStatus()) finish();
                } else {
                    Toast.makeText(FormJasaActivity.this, "Gagal merespon data dari server", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseMessage> call, Throwable t) {
                // Diganti agar memunculkan pesan eror asli sistem jika koneksi Wi-Fi/IP bermasalah lagi
                Toast.makeText(FormJasaActivity.this, "Eror Jaringan: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}