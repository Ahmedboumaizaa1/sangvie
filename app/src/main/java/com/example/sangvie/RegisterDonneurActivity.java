package com.example.sangvie;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class RegisterDonneurActivity extends AppCompatActivity {

    private TextInputEditText etNom, etPrenom, etEmail, etPassword, etTelephone, etVille;
    private Spinner spinnerGroupeSanguin;
    private Button btnRegister;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_donneur);

        authManager = new AuthManager();

        etNom = findViewById(R.id.etNom);
        etPrenom = findViewById(R.id.etPrenom);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etTelephone = findViewById(R.id.etTelephone);
        etVille = findViewById(R.id.etVille);
        spinnerGroupeSanguin = findViewById(R.id.spinnerGroupeSanguin);
        btnRegister = findViewById(R.id.btnRegister);

        String[] bloodGroups = {"O+", "O-", "A+", "A-", "B+", "B-", "AB+", "AB-"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, bloodGroups);
        spinnerGroupeSanguin.setAdapter(adapter);

        btnRegister.setOnClickListener(v -> {
            String nom = etNom.getText() != null ? etNom.getText().toString().trim() : "";
            String prenom = etPrenom.getText() != null ? etPrenom.getText().toString().trim() : "";
            String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
            String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";
            String telephone = etTelephone.getText() != null ? etTelephone.getText().toString().trim() : "";
            String ville = etVille.getText() != null ? etVille.getText().toString().trim() : "";
            String groupeSanguin = spinnerGroupeSanguin.getSelectedItem().toString();

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty() || telephone.isEmpty() || ville.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 6) {
                Toast.makeText(this, "Le mot de passe doit contenir au moins 6 caractères", Toast.LENGTH_SHORT).show();
                return;
            }

            btnRegister.setEnabled(false);

            authManager.registerDonneur(nom, prenom, email, password, telephone, ville, groupeSanguin, new AuthManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(RegisterDonneurActivity.this, "Inscription réussie !", Toast.LENGTH_SHORT).show();
                    finish();
                }

                @Override
                public void onError(String message) {
                    btnRegister.setEnabled(true);
                    Toast.makeText(RegisterDonneurActivity.this, "Erreur: " + message, Toast.LENGTH_LONG).show();
                }
            });
        });
    }
}
