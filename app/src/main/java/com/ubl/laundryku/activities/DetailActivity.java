package com.ubl.laundryku.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.ubl.laundryku.R;
import com.ubl.laundryku.api.ApiClient;
import com.ubl.laundryku.model.Laundry;
import com.ubl.laundryku.response.ResponseMessage;
import com.google.android.material.button.MaterialButton;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailActivity extends AppCompatActivity {
    private TextView tvNama, tvNoHp, tvJenis, tvBerat, tvHarga, tvStatus;
    private Laundry currentLaundry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvNama = findViewById(R.id.tvDetNama);
        tvNoHp = findViewById(R.id.tvDetNoHp);
        tvJenis = findViewById(R.id.tvDetJenis);
        tvBerat = findViewById(R.id.tvDetBerat);
        tvHarga = findViewById(R.id.tvDetHarga);
        tvStatus = findViewById(R.id.tvDetStatus);
        MaterialButton btnEdit = findViewById(R.id.btnEditDetail);
        MaterialButton btnHapus = findViewById(R.id.btnHapusDetail);

        currentLaundry = (Laundry) getIntent().getSerializableExtra("EXTRA_LAUNDRY");
        if (currentLaundry != null) {
            displayData();
        }

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(DetailActivity.this, FormLaundryActivity.class);
            intent.putExtra("IS_EDIT", true);
            intent.putExtra("EXTRA_LAUNDRY", currentLaundry);
            startActivity(intent);
            finish();
        });

        btnHapus.setOnClickListener(v -> showDeleteDialog());
    }

    private void displayData() {
        tvNama.setText(currentLaundry.getNama());
        tvNoHp.setText(currentLaundry.getNoHp());
        tvJenis.setText(currentLaundry.getJenis());
        tvBerat.setText(currentLaundry.getBerat() + " Kg");
        tvHarga.setText("Rp " + String.format("%,d", currentLaundry.getHarga()));
        tvStatus.setText(currentLaundry.getStatus());
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Hapus")
                .setMessage("Apakah Anda yakin ingin menghapus transaksi ini?")
                .setPositiveButton("Ya", (dialog, which) -> deleteData())
                .setNegativeButton("Tidak", null)
                .show();
    }

    private void deleteData() {
        ApiClient.getClient().deleteLaundry(currentLaundry.getId()).enqueue(new Callback<ResponseMessage>() {
            @Override
            public void onResponse(Call<ResponseMessage> call, Response<ResponseMessage> response) {
                if (response.body() != null && response.body().isStatus()) {
                    Toast.makeText(DetailActivity.this, "Data Berhasil Dihapus", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(DetailActivity.this, "Gagal Hapus Data", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<ResponseMessage> call, Throwable t) {
                Toast.makeText(DetailActivity.this, "Error Jaringan: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}