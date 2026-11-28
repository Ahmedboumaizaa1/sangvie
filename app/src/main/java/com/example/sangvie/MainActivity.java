package com.example.sangvie;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        AuthManager authManager = new AuthManager();
        if (authManager.getCurrentUserId() == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        } else {
            FirebaseHelper.getDB().collection("users").document(authManager.getCurrentUserId()).get()
                    .addOnSuccessListener(doc -> {
                        if (doc.exists()) {
                            String role = doc.getString("role");
                            if ("HOPITAL".equals(role)) {
                                startActivity(new Intent(this, HopitalDashboardActivity.class));
                            } else if ("ADMIN".equals(role)) {
                                startActivity(new Intent(this, AdminDashboardActivity.class));
                            } else {
                                startActivity(new Intent(this, DonneurDashboardActivity.class));
                            }
                        } else {
                            startActivity(new Intent(this, LoginActivity.class));
                        }
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        startActivity(new Intent(this, LoginActivity.class));
                        finish();
                    });
        }
    }
}
