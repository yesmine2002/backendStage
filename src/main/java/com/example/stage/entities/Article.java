package com.example.stage.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

 @NoArgsConstructor
@AllArgsConstructor
@Entity
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nomArticle;
    private String reference;
    private int quantite;
    private float prix;
    private int seuilAlerte;

    @ManyToOne
    @JoinColumn(name = "fournisseur_id")
    private Fournisseur fournisseur;


    public void setId(int idA) {
        this.id = idA;
    }

    public int getId() {
        return id;
    }


     public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public int getQuantite() {
        return quantite;
    }

    public float getPrix() {
        return prix;
    }

    public String getReference() {
        return reference;
    }

    public String getNomArticle() {
        return nomArticle;
    }

    public int getSeuilAlerte() {
        return seuilAlerte;
    }

     public Fournisseur getFournisseur() {
         return fournisseur;
     }
 }
