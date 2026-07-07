package com.ubl.laundryku.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.ubl.laundryku.R;

public class AboutActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        TextView tvAppName = findViewById(R.id.tvAboutAppName);
        TextView tvAppVersion = findViewById(R.id.tvAboutVersion);
        TextView tvAuthor = findViewById(R.id.tvAboutAuthor);
        TextView tvUniv = findViewById(R.id.tvAboutUniv);
        TextView tvDesc = findViewById(R.id.tvAboutDesc);

        tvAppName.setText("LaundryKu");
        tvAppVersion.setText("Versi 1.0 (Build Final)");
        tvAuthor.setText("Nama Pembuat: Kafi Azfar Faadhil, Vebi Ernanda Br Sinuraya");
        tvUniv.setText("Universitas Budi Luhur");
        tvDesc.setText("Aplikasi LaundryKu dirancang khusus sebagai solusi pemrosesan manajemen data transaksi laundry harian secara digital, responsif berbasis cloud server menggunakan integrasi sistem web REST API.");
    }
}