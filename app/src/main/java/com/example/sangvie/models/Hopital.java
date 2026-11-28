
package com.example.sangvie.models;

public class Hopital {

    private String id;
    private String nom;
    private String adresse;
    private String ville;
    private String telephone;
    private String email;

    // Empty constructor (required by Firestore)
    public Hopital() {
    }

    // Constructor
    public Hopital(String nom, String adresse,
                   String ville, String telephone,
                   String email) {

        this.nom = nom;
        this.adresse = adresse;
        this.ville = ville;
        this.telephone = telephone;
        this.email = email;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getVille() { return ville; }
    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        this.email = email;
    }
}

