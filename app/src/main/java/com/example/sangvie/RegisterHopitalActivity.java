package com.example.sangvie;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class RegisterHopitalActivity extends AppCompatActivity {

    private TextInputEditText etNomHopital, etEmail, etPassword, etTelephone, etAdresse, etVille, etAgrement;
    private Button btnRegister;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_hopital);

        authManager = new AuthManager();

        etNomHopital = findViewById(R.id.etNomHopital);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etTelephone = findViewById(R.id.etTelephone);
        etAdresse = findViewById(R.id.etAdresse);
        etVille = findViewById(R.id.etVille);
        etAgrement = findViewById(R.id.etAgrement);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String nomHopital = etNomHopital.getText() != null ? etNomHopital.getText().toString().trim() : "";
            String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
            String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";
            String telephone = etTelephone.getText() != null ? etTelephone.getText().toString().trim() : "";
            String adresse = etAdresse.getText() != null ? etAdresse.getText().toString().trim() : "";
            String ville = etVille.getText() != null ? etVille.getText().toString().trim() : "";
            String agrement = etAgrement.getText() != null ? etAgrement.getText().toString().trim() : "";

            if (nomHopital.isEmpty() || email.isEmpty() || password.isEmpty() || telephone.isEmpty() || adresse.isEmpty() || ville.isEmpty() || agrement.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 6) {
                Toast.makeText(this, "Le mot de passe doit contenir au moins 6 caractères", Toast.LENGTH_SHORT).show();
                return;
            }

            btnRegister.setEnabled(false);

            authManager.registerHopital(nomHopital, email, password, telephone, adresse, ville, agrement, new AuthManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(RegisterHopitalActivity.this, "Inscription réussie ! En attente de validation par l'administrateur.", Toast.LENGTH_LONG).show();
                    finish();
                }

                @Override
                public void onError(String message) {
                    btnRegister.setEnabled(true);
                    Toast.makeText(RegisterHopitalActivity.this, "Erreur: " + message, Toast.LENGTH_LONG).show();
                }
            });
        });
    }
}
