package com.example.stage.service;


import com.example.stage.entities.Personne;
import com.example.stage.repository.PersonneRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ServicePersonne implements IServicePersonne {
    @Autowired
    private   PersonneRepository personneRepository;

    @Override
    public Personne createPersonne(Personne personne) {
        return personneRepository.save(personne);
    }

    @Override
    public Personne findPersonneById(int id) {
        return personneRepository.findById(id).get();
    }

    @Override
    public List<Personne> findAllPersonnes() {
        return personneRepository.findAll();
    }

    @Override
    public Personne updatePersonne(Personne personne) {
        return personneRepository.save(personne);
    }

    @Override
    public void deletePersonne(int id) {
        personneRepository.deleteById(id);
    }
    @Override
    public Personne findByEmail(String email) {
        return personneRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
