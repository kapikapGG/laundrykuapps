package com.ubl.laundryku.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.ubl.laundryku.R;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialButton btnData = findViewById(R.id.btnDataLaundry);
        MaterialButton btnTambah = findViewById(R.id.btnTambahLaundry);
        MaterialButton btnAbout = findViewById(R.id.btnTentangAplikasi);
        MaterialButton btnKelolaJasa = findViewById(R.id.btnKelolaJasa);

        btnData.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ListLaundryActivity.class)));
        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormLaundryActivity.class);
            intent.putExtra("IS_EDIT", false);
            startActivity(intent);

        });
        btnAbout.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AboutActivity.class)));

        // Ubah bagian ini di MainActivity.java Anda
        btnKelolaJasa.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, KelolaJasaActivity.class); // Arahkan ke list RecyclerView
            startActivity(intent);
        });
    }
}