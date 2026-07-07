package com.ubl.laundryku.activities;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.ubl.laundryku.R;
import com.ubl.laundryku.api.ApiClient;
import com.ubl.laundryku.model.Laundry;
import com.ubl.laundryku.model.Jasa; // ➕ Import Model Jasa Baru
import com.ubl.laundryku.response.ResponseJasa; // ➕ Import ResponseJasa
import com.ubl.laundryku.response.ResponseMessage;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormLaundryActivity extends AppCompatActivity {
    private EditText etNama, etNoHp, etBerat, etHarga;
    private Spinner spJenis, spStatus;
    private MaterialButton btnSimpan, btnUpdate;
    private boolean isEdit = false;
    private int idLaundry = 0;

    // 🔄 1. UBAH jenisOptions dari String Array menjadi List Objek Jasa
    private List<Jasa> listJasaDatabase = new ArrayList<>();
    private final String[] statusOptions = {"Diproses", "Dicuci", "Disetrika", "Selesai", "Sudah Diambil"};
    private int tarifTerpilih = 0; // Tambahan untuk memegang harga per kg dinamis

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        etNama = findViewById(R.id.etNamaPelanggan);
        etNoHp = findViewById(R.id.etNoHp);
        etBerat = findViewById(R.id.etBerat);
        etHarga = findViewById(R.id.etHargaOtomatis);
        spJenis = findViewById(R.id.spJenisLaundry);
        spStatus = findViewById(R.id.spStatusForm);
        btnSimpan = findViewById(R.id.btnSimpanForm);
        btnUpdate = findViewById(R.id.btnUpdateForm);

        // 🔄 2. Set status spinner bawaan dulu, data jasa di-load via API
        setupStatusSpinner();
        loadDataJasaKeSpinner();

        isEdit = getIntent().getBooleanExtra("IS_EDIT", false);

        etBerat.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { hitungHarga(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        // 🔄 3. Update Listener Spinner Jenis Jasa agar dinamis membaca Objek Jasa
        spJenis.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!listJasaDatabase.isEmpty()) {
                    Jasa jasa = (Jasa) parent.getItemAtPosition(position);
                    tarifTerpilih = jasa.getHargaPerKg(); // Ambil tarif langsung dari DB!
                    hitungHarga();
                }
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        btnSimpan.setOnClickListener(v -> prosesAksi(false));
        btnUpdate.setOnClickListener(v -> prosesAksi(true));
    }

    private void setupStatusSpinner() {
        ArrayAdapter<String> adapterStatus = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, statusOptions);
        adapterStatus.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spStatus.setAdapter(adapterStatus);
    }

    // 🔄 4. AMBIL DATA JASA DARI MYSQL SECARA REAL-TIME
    private void loadDataJasaKeSpinner() {
        ApiClient.getClient().getDaftarJasa().enqueue(new Callback<ResponseJasa>() {
            @Override
            public void onResponse(Call<ResponseJasa> call, Response<ResponseJasa> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isStatus()) {
                    listJasaDatabase = response.body().getData();

                    ArrayAdapter<Jasa> adapterJenis = new ArrayAdapter<>(
                            FormLaundryActivity.this,
                            android.R.layout.simple_spinner_item,
                            listJasaDatabase
                    );
                    adapterJenis.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spJenis.setAdapter(adapterJenis);

                    // Jika dalam mode EDIT transaksi, arahkan pilihan spinner ke data lama
                    if (isEdit) {
                        Laundry model = (Laundry) getIntent().getSerializableExtra("EXTRA_LAUNDRY");
                        if (model != null) {
                            idLaundry = model.getId();
                            etNama.setText(model.getNama());
                            etNoHp.setText(model.getNoHp());
                            etBerat.setText(String.valueOf(model.getBerat()));
                            etHarga.setText(String.valueOf(model.getHarga()));
                            setSpinnerValueStatus(spStatus, model.getStatus(), statusOptions);

                            // Set nilai spinner Jasa dinamis sesuai nama jasanya
                            for (int i = 0; i < listJasaDatabase.size(); i++) {
                                if (listJasaDatabase.get(i).getNamaJasa().equalsIgnoreCase(model.getJenis())) {
                                    spJenis.setSelection(i);
                                    break;
                                }
                            }
                        }
                        btnSimpan.setVisibility(View.GONE);
                        btnUpdate.setVisibility(View.VISIBLE);
                    } else {
                        btnSimpan.setVisibility(View.VISIBLE);
                        btnUpdate.setVisibility(View.GONE);
                    }
                }
            }

            @Override
            public void onFailure(Call<ResponseJasa> call, Throwable t) {
                Toast.makeText(FormLaundryActivity.this, "Gagal sinkronisasi data master jasa", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setSpinnerValueStatus(Spinner spinner, String value, String[] options) {
        for (int i = 0; i < options.length; i++) {
            if (options[i].equalsIgnoreCase(value)) {
                spinner.setSelection(i);
                break;
            }
        }
    }

    // 🔄 5. HITUNG HARGA JADI SANGAT SEDERHANA TANPA IF-ELSE BERUNTUN
    private void hitungHarga() {
        String beratStr = etBerat.getText().toString().trim();
        if (beratStr.isEmpty()) {
            etHarga.setText("0");
            return;
        }
        try {
            double berat = Double.parseDouble(beratStr);
            int total = (int) (berat * tarifTerpilih); // Langsung dikalikan dengan tarif dinamis
            etHarga.setText(String.valueOf(total));
        } catch (NumberFormatException e) {
            etHarga.setText("0");
        }
    }

    private void prosesAksi(boolean isUpdateAction) {
        String nama = etNama.getText().toString().trim();
        String noHp = etNoHp.getText().toString().trim();
        String beratStr = etBerat.getText().toString().trim();

        // Ambil string nama jasa dari item spinner yang sedang aktif
        String jenis = spJenis.getSelectedItem().toString();
        String status = spStatus.getSelectedItem().toString();

        if (nama.isEmpty()) { etNama.setError("Nama tidak boleh kosong"); return; }
        if (noHp.length() < 10) { etNoHp.setError("No HP minimal 10 digit"); return; }
        if (beratStr.isEmpty() || Double.parseDouble(beratStr) <= 0) { etBerat.setError("Berat harus lebih besar dari 0"); return; }

        double berat = Double.parseDouble(beratStr);
        int harga = Integer.parseInt(etHarga.getText().toString());

        Call<ResponseMessage> clientCall;
        if (isUpdateAction) {
            clientCall = ApiClient.getClient().updateLaundry(idLaundry, nama, noHp, jenis, berat, harga, status);
        } else {
            clientCall = ApiClient.getClient().createLaundry(nama, noHp, jenis, berat, harga, status);
        }

        clientCall.enqueue(new Callback<ResponseMessage>() {
            @Override
            public void onResponse(Call<ResponseMessage> call, Response<ResponseMessage> response) {
                if (response.body() != null && response.body().isStatus()) {
                    Toast.makeText(FormLaundryActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(FormLaundryActivity.this, "Gagal memproses data", Toast.LENGTH_SHORT).show();
                }
            }
            @Override
            public void onFailure(Call<ResponseMessage> call, Throwable t) {
                Toast.makeText(FormLaundryActivity.this, "Koneksi Bermasalah", Toast.LENGTH_SHORT).show();
            }
        });
    }
}