package com.example.sangvie;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class HopitalDashboardActivity extends AppCompatActivity {

    private TextInputEditText etNomPatient, etGroupeSanguin, etQuantite, etUrgence, etVille;
    private Button btnPublierDemande, btnLogout;
    private FirebaseFirestore db;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hopital_dashboard);

        db = FirebaseHelper.getDB();
        authManager = new AuthManager();

        etNomPatient = findViewById(R.id.etNomPatient);
        etGroupeSanguin = findViewById(R.id.etGroupeSanguin);
        etQuantite = findViewById(R.id.etQuantite);
        etUrgence = findViewById(R.id.etUrgence);
        etVille = findViewById(R.id.etVille);
        btnPublierDemande = findViewById(R.id.btnPublierDemande);
        btnLogout = findViewById(R.id.btnLogout);

        btnLogout.setOnClickListener(v -> {
            authManager.logout();
            startActivity(new Intent(HopitalDashboardActivity.this, LoginActivity.class));
            finish();
        });

        btnPublierDemande.setOnClickListener(v -> {
            String patient = etNomPatient.getText() != null ? etNomPatient.getText().toString().trim() : "";
            String groupe = etGroupeSanguin.getText() != null ? etGroupeSanguin.getText().toString().trim() : "";
            String quantiteStr = etQuantite.getText() != null ? etQuantite.getText().toString().trim() : "";
            String urgence = etUrgence.getText() != null ? etUrgence.getText().toString().trim() : "";
            String ville = etVille.getText() != null ? etVille.getText().toString().trim() : "";

            if (patient.isEmpty() || groupe.isEmpty() || quantiteStr.isEmpty() || urgence.isEmpty() || ville.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            int quantite = Integer.parseInt(quantiteStr);
            String hopitalId = authManager.getCurrentUserId();
            String demandeId = db.collection("demandes").document().getId();

            Map<String, Object> demande = new HashMap<>();
            demande.put("idDemande", demandeId);
            demande.put("idHopital", hopitalId);
            demande.put("nomPatient", patient);
            demande.put("groupeSanguin", groupe);
            demande.put("nbPoches", quantite);
            demande.put("urgence", urgence);
            demande.put("ville", ville);
            demande.put("statut", "EN_COURS");

            db.collection("demandes").document(demandeId).set(demande)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Demande publiée avec succès", Toast.LENGTH_SHORT).show();
                        etNomPatient.setText("");
                        etGroupeSanguin.setText("");
                        etQuantite.setText("");
                        etUrgence.setText("");
                        etVille.setText("");
                    })
                    .addOnFailureListener(e -> Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });
    }
}
