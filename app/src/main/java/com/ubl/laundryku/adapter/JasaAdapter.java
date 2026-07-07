package com.ubl.laundryku.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.ubl.laundryku.R;
import com.ubl.laundryku.model.Jasa;
import java.util.List;

public class JasaAdapter extends RecyclerView.Adapter<JasaAdapter.JasaViewHolder> {

    private List<Jasa> listJasa;
    private OnJasaClickListener listener;

    public interface OnJasaClickListener {
        void onEditClick(Jasa jasa);
        void onHapusClick(Jasa jasa);
    }

    public JasaAdapter(List<Jasa> listJasa, OnJasaClickListener listener) {
        this.listJasa = listJasa;
        this.listener = listener;
    }

    @NonNull
    @Override
    public JasaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_jasa, parent, false);
        return new JasaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JasaViewHolder holder, int position) {
        Jasa jasa = listJasa.get(position);
        holder.tvNama.setText(jasa.getNamaJasa());
        holder.tvHarga.setText("Rp " + jasa.getHargaPerKg() + " / Kg");

        holder.btnEdit.setOnClickListener(v -> listener.onEditClick(jasa));
        holder.btnHapus.setOnClickListener(v -> listener.onHapusClick(jasa));
    }

    @Override
    public int getItemCount() {
        return listJasa.size();
    }

    public static class JasaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvHarga;
        ImageButton btnEdit, btnHapus;

        public JasaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tvItemNamaJasa);
            tvHarga = itemView.findViewById(R.id.tvItemHargaJasa);
            btnEdit = itemView.findViewById(R.id.btnItemEdit);
            btnHapus = itemView.findViewById(R.id.btnItemHapus);
        }
    }
}