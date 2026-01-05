package com.example.stage.entities;

import com.example.stage.entities.Personne;
import jakarta.persistence.*;

@Entity
public class Fournisseur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    @Column(name = "nom_fournisseur")
    private String nomFournisseur;

    private String contact;

    @ManyToOne
    @JoinColumn(name = "personne_id")
    private Personne ADMINISTRATEUR;


    public String getNomFournisseur() {
        return nomFournisseur;
    }

    public void setNomFournisseur(String nomFournisseur) {
        this.nomFournisseur = nomFournisseur;
    }

    public void setADMINISTRATEUR(Personne ADMINISTRATEUR) {
        this.ADMINISTRATEUR = ADMINISTRATEUR;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Personne getADMINISTRATEUR() {
        return ADMINISTRATEUR;
    }

    public String getContact() {
        return contact;
    }

    public int getId() {
        return id;
    }
}