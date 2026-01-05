package com.example.stage.dto;

public class FournisseurDTO {
    private String nomFournisseur;
    private String contact;
    private int administrateurId; // l’ID du Personne

    // Getters & Setters
    public String getNomFournisseur() {
        return nomFournisseur;
    }

    public void setNomFournisseur(String nomFournisseur) {
        this.nomFournisseur = nomFournisseur;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public int getAdministrateurId() {
        return administrateurId;
    }

    public void setAdministrateurId(int administrateurId) {
        this.administrateurId = administrateurId;
    }
}
