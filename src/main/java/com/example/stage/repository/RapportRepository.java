package com.example.stage.repository;

import com.example.stage.entities.Rapport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RapportRepository extends JpaRepository<Rapport,Integer> {
}
