package com.example.sangvie;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class AdminDashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerViewHopitaux;
    private Button btnLogout;
    private FirebaseFirestore db;
    private AuthManager authManager;
    private List<HospitalItem> hospitalList;
    private HospitalAdapter hospitalAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        db = FirebaseHelper.getDB();
        authManager = new AuthManager();

        recyclerViewHopitaux = findViewById(R.id.recyclerViewHopitaux);
        btnLogout = findViewById(R.id.btnLogout);

        recyclerViewHopitaux.setLayoutManager(new LinearLayoutManager(this));
        hospitalList = new ArrayList<>();

        hospitalAdapter = new HospitalAdapter(hospitalList, hospital -> {
            db.collection("hopitaux").document(hospital.id)
                    .update("valide", true)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Hôpital approuvé avec succès !", Toast.LENGTH_SHORT).show();
                        loadPendingHospitals();
                    })
                    .addOnFailureListener(e -> Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });

        recyclerViewHopitaux.setAdapter(hospitalAdapter);

        btnLogout.setOnClickListener(v -> {
            authManager.logout();
            startActivity(new Intent(AdminDashboardActivity.this, LoginActivity.class));
            finish();
        });

        loadPendingHospitals();
    }

    private void loadPendingHospitals() {
        db.collection("hopitaux").whereEqualTo("valide", false).get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    hospitalList.clear();
                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        String id = doc.getId();
                        String nom = doc.getString("nomHopital");
                        String ville = doc.getString("ville");
                        String agrement = doc.getString("agrement");
                        hospitalList.add(new HospitalItem(id, nom, ville, agrement));
                    }
                    hospitalAdapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Erreur de chargement", Toast.LENGTH_SHORT).show());
    }

    public static class HospitalItem {
        public String id, nom, ville, agrement;
        public HospitalItem(String id, String nom, String ville, String agrement) {
            this.id = id;
            this.nom = nom;
            this.ville = ville;
            this.agrement = agrement;
        }
    }

    private static class HospitalAdapter extends RecyclerView.Adapter<HospitalAdapter.ViewHolder> {
        private final List<HospitalItem> items;
        private final OnApproveListener listener;

        public interface OnApproveListener {
            void onApprove(HospitalItem item);
        }

        public HospitalAdapter(List<HospitalItem> items, OnApproveListener listener) {
            this.items = items;
            this.listener = listener;
        }

        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            android.view.View view = android.view.LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            HospitalItem item = items.get(position);
            holder.text1.setText(item.nom + " (" + item.ville + ")");
            holder.text2.setText("Agrément: " + item.agrement + " - Cliquer pour approuver");
            holder.itemView.setOnClickListener(v -> {
                if (listener != null) listener.onApprove(item);
            });
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            android.widget.TextView text1, text2;
            public ViewHolder(android.view.View itemView) {
                super(itemView);
                text1 = itemView.findViewById(android.R.id.text1);
                text2 = itemView.findViewById(android.R.id.text2);
            }
        }
    }
}
