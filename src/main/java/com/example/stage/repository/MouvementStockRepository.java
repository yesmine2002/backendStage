package com.example.stage.repository;

import com.example.stage.entities.MouvementStock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface MouvementStockRepository extends JpaRepository<MouvementStock,Integer> {
    Page<MouvementStock> findAll(Pageable pageable);
    List<MouvementStock> findTop5ByOrderByDateDesc();
    List<MouvementStock> findByDateBetweenOrderByDateAsc(Date debut, Date fin);


}
