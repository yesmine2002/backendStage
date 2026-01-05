package com.example.stage.service;

import com.example.stage.entities.Fournisseur;
import com.example.stage.repository.FournisseurRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceFournisseur  implements IServiceFournisseur{
    private final FournisseurRepository fournisseurRepository;
    @Autowired
    public ServiceFournisseur(FournisseurRepository fournisseurRepository) {
        this.fournisseurRepository = fournisseurRepository;
    }

    @Override
    public Fournisseur createFournisseur(Fournisseur fournisseur) {
        return fournisseurRepository.save(fournisseur);
    }

    @Override
    public Fournisseur findFournisseurById(int id) {
        return fournisseurRepository.findById(id).get();
    }

    @Override
    public List<Fournisseur> findAllFournisseurs() {
        return fournisseurRepository.findAll();
    }

    @Override
    public Fournisseur updateFournisseur(Fournisseur fournisseur) {
        return fournisseurRepository.save(fournisseur);
    }

    @Override
    public void deleteFournisseur(int id) {
        fournisseurRepository.deleteById(id);
    }
}
