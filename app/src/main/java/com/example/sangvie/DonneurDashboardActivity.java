package com.example.sangvie;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sangvie.adapters.DemandeAdapter;
import com.example.sangvie.models.Demande;
import com.example.sangvie.utils.BloodCompatibilityUtil;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DonneurDashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerViewDemandes;
    private Button btnLogout, btnAiChat;
    private DemandeAdapter demandeAdapter;
    private List<Demande> demandeList;
    private FirebaseFirestore db;
    private AuthManager authManager;
    private String donorBloodGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donneur_dashboard);

        db = FirebaseHelper.getDB();
        authManager = new AuthManager();

        recyclerViewDemandes = findViewById(R.id.recyclerViewDemandes);
        btnLogout = findViewById(R.id.btnLogout);
        btnAiChat = findViewById(R.id.btnAiChat);

        recyclerViewDemandes.setLayoutManager(new LinearLayoutManager(this));
        demandeList = new ArrayList<>();

        demandeAdapter = new DemandeAdapter(demandeList, demande -> {
            // Handle respond to request
            if (donorBloodGroup == null) {
                Toast.makeText(this, "Chargement du profil donnut en cours...", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!BloodCompatibilityUtil.canDonate(donorBloodGroup, demande.getGroupeSanguin())) {
                Toast.makeText(this, "Incompatible: Votre groupe (" + donorBloodGroup + ") ne peut pas donner à (" + demande.getGroupeSanguin() + ")", Toast.LENGTH_LONG).show();
                return;
            }

            // Create rendezvous appointment
            String currentUserId = authManager.getCurrentUserId();
            String rdvId = db.collection("rendezvous").document().getId();

            Map<String, Object> rdv = new HashMap<>();
            rdv.put("idRdv", rdvId);
            rdv.put("idDemande", demande.getId() != null ? demande.getId() : "");
            rdv.put("idDonneur", currentUserId);
            rdv.put("dateRdv", "2025-05-10"); // Default appointment slot
            rdv.put("creneau", "10:00 - 11:00");
            rdv.put("statut", "PENDING");

            db.collection("rendezvous").document(rdvId).set(rdv)
                    .addOnSuccessListener(unused -> Toast.makeText(this, "Réponse enregistrée ! Rendez-vous créé.", Toast.LENGTH_LONG).show())
                    .addOnFailureListener(e -> Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });

        recyclerViewDemandes.setAdapter(demandeAdapter);

        btnLogout.setOnClickListener(v -> {
            authManager.logout();
            startActivity(new Intent(DonneurDashboardActivity.this, LoginActivity.class));
            finish();
        });

        btnAiChat.setOnClickListener(v -> {
            startActivity(new Intent(DonneurDashboardActivity.this, AiChatActivity.class));
        });

        loadDonorProfile();
        loadDemandes();
    }

    private void loadDonorProfile() {
        String uid = authManager.getCurrentUserId();
        if (uid == null) return;

        db.collection("users").document(uid).get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        donorBloodGroup = documentSnapshot.getString("groupeSanguin");
                    }
                });
    }

    private void loadDemandes() {
        db.collection("demandes").get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    demandeList.clear();
                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        Demande demande = doc.toObject(Demande.class);
                        demande.setId(doc.getId());
                        demandeList.add(demande);
                    }
                    demandeAdapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Erreur de chargement des demandes", Toast.LENGTH_SHORT).show());
    }
}
