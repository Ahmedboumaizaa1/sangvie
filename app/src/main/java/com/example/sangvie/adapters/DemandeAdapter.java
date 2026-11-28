package com.example.sangvie.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sangvie.R;
import com.example.sangvie.models.Demande;

import java.util.List;

public class DemandeAdapter extends RecyclerView.Adapter<DemandeAdapter.DemandeViewHolder> {

    private final List<Demande> demandeList;
    private final OnDemandeClickListener listener;

    public interface OnDemandeClickListener {
        void onRepondreClick(Demande demande);
    }

    public DemandeAdapter(List<Demande> demandeList, OnDemandeClickListener listener) {
        this.demandeList = demandeList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public DemandeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_demande, parent, false);
        return new DemandeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DemandeViewHolder holder, int position) {
        Demande demande = demandeList.get(position);
        holder.tvHopital.setText(demande.getNomHopital() != null ? demande.getNomHopital() : "Hôpital");
        holder.tvGroupeSanguin.setText("Groupe Sanguin : " + demande.getGroupeSanguin());
        holder.tvQuantite.setText("Poches demandées : " + demande.getQuantite());
        holder.tvVille.setText("Ville : " + demande.getVille());
        holder.tvUrgence.setText(demande.getUrgence() != null ? demande.getUrgence() : "NORMALE");

        holder.btnRepondre.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRepondreClick(demande);
            }
        });
    }

    @Override
    public int getItemCount() {
        return demandeList.size();
    }

    public static class DemandeViewHolder extends RecyclerView.ViewHolder {
        TextView tvHopital, tvGroupeSanguin, tvQuantite, tvVille, tvUrgence;
        Button btnRepondre;

        public DemandeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHopital = itemView.findViewById(R.id.tvHopital);
            tvGroupeSanguin = itemView.findViewById(R.id.tvGroupeSanguin);
            tvQuantite = itemView.findViewById(R.id.tvQuantite);
            tvVille = itemView.findViewById(R.id.tvVille);
            tvUrgence = itemView.findViewById(R.id.tvUrgence);
            btnRepondre = itemView.findViewById(R.id.btnRepondre);
        }
    }
}
