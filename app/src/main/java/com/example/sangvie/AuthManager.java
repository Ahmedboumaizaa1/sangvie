
package com.example.sangvie;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AuthManager {

    private final FirebaseAuth auth;
    private final FirebaseFirestore db;

    public AuthManager() {
        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
    }

    public interface AuthCallback {
        void onSuccess();
        void onError(String message);
    }

    // REGISTER A DONOR
    public void registerDonneur(
            String nom,
            String prenom,
            String email,
            String password,
            String telephone,
            String ville,
            String groupeSanguin,
            AuthCallback callback) {

        auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(result -> {

                    String uid = result.getUser().getUid();

                    Map<String, Object> donor = new HashMap<>();
                    donor.put("idUser", uid);
                    donor.put("nom", nom);
                    donor.put("prenom", prenom);
                    donor.put("email", email);
                    donor.put("telephone", telephone);
                    donor.put("ville", ville);
                    donor.put("groupeSanguin", groupeSanguin);
                    donor.put("role", "DONNEUR");
                    donor.put("disponible", true);
                    donor.put("dernierDon", null);

                    db.collection("users")
                            .document(uid)
                            .set(donor)
                            .addOnSuccessListener(unused ->
                                    callback.onSuccess())
                            .addOnFailureListener(e -> {
                                result.getUser().delete();
                                callback.onError(e.getMessage());
                            });

                })
                .addOnFailureListener(e ->
                        callback.onError(e.getMessage()));
    }

    // REGISTER A HOSPITAL
    public void registerHopital(
            String nomHopital,
            String email,
            String password,
            String telephone,
            String adresse,
            String ville,
            String agrement,
            AuthCallback callback) {

        auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(result -> {

                    String uid = result.getUser().getUid();

                    Map<String, Object> hospital = new HashMap<>();
                    hospital.put("idHopital", uid);
                    hospital.put("nomHopital", nomHopital);
                    hospital.put("email", email);
                    hospital.put("telephone", telephone);
                    hospital.put("adresse", adresse);
                    hospital.put("ville", ville);
                    hospital.put("agrement", agrement);
                    hospital.put("valide", false);

                    Map<String, Object> user = new HashMap<>();
                    user.put("idUser", uid);
                    user.put("email", email);
                    user.put("role", "HOPITAL");

                    db.collection("hopitaux")
                            .document(uid)
                            .set(hospital)
                            .addOnSuccessListener(unused ->
                                    db.collection("users")
                                            .document(uid)
                                            .set(user)
                                            .addOnSuccessListener(done ->
                                                    callback.onSuccess())
                                            .addOnFailureListener(e ->
                                                    callback.onError(e.getMessage())))
                            .addOnFailureListener(e ->
                                    callback.onError(e.getMessage()));
                })
                .addOnFailureListener(e ->
                        callback.onError(e.getMessage()));
    }

    // LOGIN
    public void login(
            String email,
            String password,
            AuthCallback callback) {

        auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(result -> {

                    String uid = result.getUser().getUid();

                    db.collection("users")
                            .document(uid)
                            .get()
                            .addOnSuccessListener(document -> {

                                if (!document.exists()) {
                                    auth.signOut();
                                    callback.onError(
                                            "User profile not found.");
                                    return;
                                }

                                String role = document.getString("role");

                                if ("HOPITAL".equals(role)) {
                                    db.collection("hopitaux")
                                            .document(uid)
                                            .get()
                                            .addOnSuccessListener(hospital -> {
                                                if (Boolean.TRUE.equals(
                                                        hospital.getBoolean("valide"))) {
                                                    callback.onSuccess();
                                                } else {
                                                    auth.signOut();
                                                    callback.onError(
                                                            "Hospital account is awaiting administrator approval.");
                                                }
                                            })
                                            .addOnFailureListener(e -> {
                                                auth.signOut();
                                                callback.onError(e.getMessage());
                                            });
                                } else {
                                    callback.onSuccess();
                                }
                            })
                            .addOnFailureListener(e -> {
                                auth.signOut();
                                callback.onError(e.getMessage());
                            });
                })
                .addOnFailureListener(e ->
                        callback.onError(e.getMessage()));
    }

    // LOGOUT
    public void logout() {
        auth.signOut();
    }

    // CURRENT USER
    public String getCurrentUserId() {
        if (auth.getCurrentUser() != null) {
            return auth.getCurrentUser().getUid();
        }
        return null;
    }
}
