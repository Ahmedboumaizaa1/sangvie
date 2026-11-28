package com.example.sangvie;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etEmail, etPassword;
    private Button btnLogin, btnRegisterDonor, btnRegisterHospital;
    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        authManager = new AuthManager();

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegisterDonor = findViewById(R.id.btnRegisterDonor);
        btnRegisterHospital = findViewById(R.id.btnRegisterHospital);

        // Check if user is already logged in
        if (authManager.getCurrentUserId() != null) {
            checkUserRoleAndRedirect(authManager.getCurrentUserId());
        }

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
            String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            authManager.login(email, password, new AuthManager.AuthCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(LoginActivity.this, "Connexion réussie", Toast.LENGTH_SHORT).show();
                    checkUserRoleAndRedirect(authManager.getCurrentUserId());
                }

                @Override
                public void onError(String message) {
                    Toast.makeText(LoginActivity.this, "Erreur: " + message, Toast.LENGTH_LONG).show();
                }
            });
        });

        btnRegisterDonor.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, RegisterDonneurActivity.class)));

        btnRegisterHospital.setOnClickListener(v -> startActivity(new Intent(LoginActivity.this, RegisterHopitalActivity.class)));
    }

    private void checkUserRoleAndRedirect(String uid) {
        FirebaseHelper.getDB().collection("users").document(uid).get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        String role = documentSnapshot.getString("role");
                        if ("ADMIN".equals(role)) {
                            startActivity(new Intent(LoginActivity.this, AdminDashboardActivity.class));
                        } else if ("HOPITAL".equals(role)) {
                            startActivity(new Intent(LoginActivity.this, HopitalDashboardActivity.class));
                        } else {
                            startActivity(new Intent(LoginActivity.this, DonneurDashboardActivity.class));
                        }
                        finish();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Erreur de chargement du profil: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
