
package com.example.sangvie.models;

public class Demande {

    private String id;
    private String nomPatient;
    private String groupeSanguin;
    private String ville;
    private String nomHopital;
    private String telephone;
    private int quantite;
    private String urgence;
    private String statut;

    // Empty constructor (required by Firestore)
    public Demande() {
    }

    // Constructor
    public Demande(String nomPatient, String groupeSanguin,
                   String ville, String nomHopital,
                   String telephone, int quantite,
                   String urgence, String statut) {

        this.nomPatient = nomPatient;
        this.groupeSanguin = groupeSanguin;
        this.ville = ville;
        this.nomHopital = nomHopital;
        this.telephone = telephone;
        this.quantite = quantite;
        this.urgence = urgence;
        this.statut = statut;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNomPatient() { return nomPatient; }
    public void setNomPatient(String nomPatient) {
        this.nomPatient = nomPatient;
    }

    public String getGroupeSanguin() { return groupeSanguin; }
    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getNomHopital() { return nomHopital; }
    public void setNomHopital(String nomHopital) {
        this.nomHopital = nomHopital;
    }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public String getUrgence() { return urgence; }
    public void setUrgence(String urgence) {
        this.urgence = urgence;
    }

    public String getStatut() { return statut; }
    public void setStatut(String statut) {
        this.statut = statut;
    }
}
