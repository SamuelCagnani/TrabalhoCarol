package com.example.chamados_ejturing;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ChamadoAdapter extends RecyclerView.Adapter<ChamadoAdapter.ChamadoViewHolder> {

    private ArrayList<Chamado> listaChamados;

    public ChamadoAdapter(ArrayList<Chamado> listaChamados) {
        this.listaChamados = listaChamados;
    }

    @NonNull
    @Override
    public ChamadoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chamado, parent, false);
        return new ChamadoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChamadoViewHolder holder, int position) {
        Chamado chamado = listaChamados.get(position);
        holder.tvTitulo.setText(chamado.getTitulo());
        holder.tvData.setText(chamado.getDataCadastro());
        holder.tvLocal.setText(chamado.getLocal());
        holder.tvStatus.setText(chamado.getStatus());

        // Etiqueta colorida baseada no status usando a nova paleta moderna
        if ("Aberto".equals(chamado.getStatus())) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_open);
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_open_text));
        } else if ("Em Atendimento".equals(chamado.getStatus())) {
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending);
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_pending_text));
        } else { // Finalizado / Concluído
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_closed);
            holder.tvStatus.setTextColor(ContextCompat.getColor(holder.itemView.getContext(), R.color.status_closed_text));
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), AtendimentoActivity.class);
            intent.putExtra("CHAMADO_ID", chamado.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaChamados.size();
    }

    public static class ChamadoViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvData, tvLocal, tvStatus;

        public ChamadoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tv_item_titulo);
            tvData = itemView.findViewById(R.id.tv_item_data);
            tvLocal = itemView.findViewById(R.id.tv_item_local);
            tvStatus = itemView.findViewById(R.id.tv_item_status);
        }
    }
}