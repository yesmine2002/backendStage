package com.example.stage.service;

import com.example.stage.entities.Personne;

import java.util.List;

public interface IServicePersonne {
    public Personne createPersonne(Personne personne);
    public Personne findPersonneById(int id);
    public List<Personne> findAllPersonnes();
    public Personne updatePersonne(Personne personne);
    public void deletePersonne(int id);
    public Personne findByEmail(String email);
}
