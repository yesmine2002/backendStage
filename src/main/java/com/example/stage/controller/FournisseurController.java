package com.example.stage.controller;




import com.example.stage.dto.FournisseurDTO;
import com.example.stage.entities.Fournisseur;
import com.example.stage.entities.Personne;
import com.example.stage.service.IServiceFournisseur;
import com.example.stage.service.IServicePersonne;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/fournisseurs")
public class FournisseurController {

    private final IServiceFournisseur iServiceFournisseur;
    private final IServicePersonne iServicePersonne;

    @Autowired
    public FournisseurController(
            IServiceFournisseur iServiceFournisseur,
            IServicePersonne iServicePersonne
    ) {
        this.iServiceFournisseur = iServiceFournisseur;
        this.iServicePersonne = iServicePersonne;
    }

    @PostMapping("/add")
    public Fournisseur createFournisseur(@RequestBody FournisseurDTO dto) {
        Personne admin = iServicePersonne.findPersonneById(dto.getAdministrateurId());

        Fournisseur fournisseur = new Fournisseur();
        fournisseur.setNomFournisseur(dto.getNomFournisseur());
        fournisseur.setContact(dto.getContact());
        fournisseur.setADMINISTRATEUR(admin);

        return iServiceFournisseur.createFournisseur(fournisseur);
    }


    @GetMapping("/{id}")
public Fournisseur findFournisseurById(@PathVariable int id){
    return iServiceFournisseur.findFournisseurById(id);
}
@GetMapping("/all")
public List<Fournisseur> findAllFournisseurs(){
    return iServiceFournisseur.findAllFournisseurs();
}
@DeleteMapping("/delete/{id}")
public void deleteFournisseur(@PathVariable int id){
    iServiceFournisseur.deleteFournisseur(id);
}
@PutMapping("/update/{id}")
public Fournisseur updateFournisseur(@PathVariable int id,@RequestBody Fournisseur fournisseur){
    fournisseur.setId(id);
    return iServiceFournisseur.updateFournisseur(fournisseur);
}}


