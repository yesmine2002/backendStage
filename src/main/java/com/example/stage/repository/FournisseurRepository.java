package com.example.stage.repository;

import com.example.stage.entities.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FournisseurRepository  extends JpaRepository<Fournisseur,Integer> {
}
