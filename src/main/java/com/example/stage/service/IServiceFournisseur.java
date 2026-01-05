package com.example.stage.service;

import com.example.stage.entities.Fournisseur;

import java.util.List;

public interface IServiceFournisseur {
    public Fournisseur createFournisseur(Fournisseur fournisseur);
    public Fournisseur findFournisseurById(int id);
    public List<Fournisseur> findAllFournisseurs();
    public Fournisseur updateFournisseur(Fournisseur fournisseur);
    public void deleteFournisseur(int id);
}
