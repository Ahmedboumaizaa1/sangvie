
package com.example.sangvie.models;

public class Donneur {

    private String id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String groupeSanguin;
    private String ville;
    private boolean disponible;

    // Empty constructor (required by Firestore)
    public Donneur() {
    }

    // Constructor
    public Donneur(String nom, String prenom, String email,
                   String telephone, String groupeSanguin,
                   String ville, boolean disponible) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.groupeSanguin = groupeSanguin;
        this.ville = ville;
        this.disponible = disponible;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getGroupeSanguin() { return groupeSanguin; }
    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
