package com.ubl.laundryku.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.ubl.laundryku.R;
import com.ubl.laundryku.adapter.LaundryAdapter;
import com.ubl.laundryku.api.ApiClient;
import com.ubl.laundryku.model.Laundry;
import com.ubl.laundryku.response.ResponseLaundry;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListLaundryActivity extends AppCompatActivity {
    private RecyclerView rvData;
    private ProgressBar progress;
    private SwipeRefreshLayout swipe;
    private EditText etSearch;
    private Spinner spFilterStatus;
    private TextView tvEmpty;
    private LaundryAdapter adapter;
    private List<Laundry> listLaundry = new ArrayList<>();
    private String currentSearch = "", currentStatus = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        rvData = findViewById(R.id.rvListLaundry);
        progress = findViewById(R.id.progressBarList);
        swipe = findViewById(R.id.swipeRefresh);
        etSearch = findViewById(R.id.etSearch);
        spFilterStatus = findViewById(R.id.spFilterStatus);
        tvEmpty = findViewById(R.id.tvEmptyState);
        FloatingActionButton fab = findViewById(R.id.fabAdd);

        rvData.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LaundryAdapter(this, listLaundry);
        rvData.setAdapter(adapter);

        setupFilterSpinner();

        fab.setOnClickListener(v -> {
            Intent intent = new Intent(ListLaundryActivity.this, FormLaundryActivity.class);
            intent.putExtra("IS_EDIT", false);
            startActivity(intent);
        });

        swipe.setOnRefreshListener(this::loadData);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentSearch = s.toString();
                loadData();
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void setupFilterSpinner() {
        String[] statuses = {"Semua Status", "Diproses", "Dicuci", "Disetrika", "Selesai", "Sudah Diambil"};
        ArrayAdapter<String> arrAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, statuses);
        arrAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spFilterStatus.setAdapter(arrAdapter);
        spFilterStatus.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                currentStatus = position == 0 ? "" : statuses[position];
                loadData();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadData() {
        progress.setVisibility(View.VISIBLE);
        ApiClient.getClient().getLaundryData(currentSearch, currentStatus).enqueue(new Callback<ResponseLaundry>() {
            @Override
            public void onResponse(Call<ResponseLaundry> call, Response<ResponseLaundry> response) {
                progress.setVisibility(View.GONE);
                swipe.setRefreshing(false);
                if (response.body() != null && response.body().isStatus()) {
                    listLaundry.clear();
                    listLaundry.addAll(response.body().getData());
                    adapter.notifyDataSetChanged();
                    if (listLaundry.isEmpty()) {
                        tvEmpty.setVisibility(View.VISIBLE);
                        rvData.setVisibility(View.GONE);
                    } else {
                        tvEmpty.setVisibility(View.GONE);
                        rvData.setVisibility(View.VISIBLE);
                    }
                } else {
                    Toast.makeText(ListLaundryActivity.this, "Gagal memuat data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseLaundry> call, Throwable t) {
                progress.setVisibility(View.GONE);
                swipe.setRefreshing(false);
                Toast.makeText(ListLaundryActivity.this, "Error Jaringan: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}