package com.example.stage.controller;

import com.example.stage.entities.Personne;
import com.example.stage.service.IServicePersonne;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personnes")

public class PersonneController {
    @Autowired
      IServicePersonne iServicePersonne;

    @PostMapping("/add")
    public Personne createPersonne(@RequestBody Personne personne){
        return iServicePersonne.createPersonne(personne);
    }

    @GetMapping("/{id}")
    public Personne findPersooneById(@PathVariable int id){
        return iServicePersonne.findPersonneById(id);
    }

    @GetMapping("/all")
    public List<Personne> findAllPersonnes(){
        return iServicePersonne.findAllPersonnes();
    }

    @DeleteMapping("/delete/{id}")
    public void deletePersonne(@PathVariable int id){
        iServicePersonne.deletePersonne(id);
    }

    @PutMapping("/update/{id}")
    public Personne updatePersonne(@PathVariable int id,@RequestBody Personne personne){
        personne.setId(id);
        return iServicePersonne.updatePersonne(personne);
    }


    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/me")
    public Personne getCurrentUser(@AuthenticationPrincipal org.springframework.security.core.userdetails.User userDetails) {
        Personne existing = iServicePersonne.findByEmail(userDetails.getUsername());
        if (existing == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }
        return existing;
    }

    @PutMapping("/me")
    public Personne updateCurrentUser(
            @AuthenticationPrincipal org.springframework.security.core.userdetails.User userDetails,
            @RequestBody Personne updatedPersonne
    ) {
        Personne existing = iServicePersonne.findByEmail(userDetails.getUsername());

        if (existing == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        // Mise à jour des champs autorisés
        existing.setNom(updatedPersonne.getNom());
        existing.setPrenom(updatedPersonne.getPrenom());

        if (updatedPersonne.getPassword() != null && !updatedPersonne.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(updatedPersonne.getPassword()));
        }

        return iServicePersonne.updatePersonne(existing);
    }



}
