package com.ubl.laundryku.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.ubl.laundryku.activities.DetailActivity;
import com.ubl.laundryku.R;
import com.ubl.laundryku.model.Laundry;
import java.util.List;

public class LaundryAdapter extends RecyclerView.Adapter<LaundryAdapter.ViewHolder> {
    private Context context;
    private List<Laundry> list;

    public LaundryAdapter(Context context, List<Laundry> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_laundry, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Laundry model = list.get(position);
        holder.tvNama.setText(model.getNama());
        holder.tvJenis.setText(model.getJenis());
        holder.tvBerat.setText(model.getBerat() + " Kg");
        holder.tvHarga.setText("Rp " + String.format("%,d", model.getHarga()));
        holder.tvStatus.setText(model.getStatus());

        int colorRes;
        switch (model.getStatus()) {
            case "Diproses": colorRes = R.color.statusDiproses; break;
            case "Dicuci": colorRes = R.color.statusDicuci; break;
            case "Disetrika": colorRes = R.color.statusDisetrika; break;
            case "Selesai": colorRes = R.color.statusSelesai; break;
            default: colorRes = R.color.statusDiambil; break;
        }
        holder.tvStatus.setBackgroundColor(ContextCompat.getColor(context, colorRes));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("EXTRA_LAUNDRY", model);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvJenis, tvBerat, tvHarga, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvNamaPelanggan);
            tvJenis = itemView.findViewById(R.id.tvJenisLaundry);
            tvBerat = itemView.findViewById(R.id.tvBeratLaundry);
            tvHarga = itemView.findViewById(R.id.tvHargaLaundry);
            tvStatus = itemView.findViewById(R.id.tvStatusBadge);
        }
    }
}