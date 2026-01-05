package com.example.stage.service;

import com.example.stage.entities.MouvementStock;
import org.springframework.data.domain.Page;

import java.util.Date;
import java.util.List;

public interface IServiceMouvementStock {
    public MouvementStock enregistrerMouvement(MouvementStock mouvementStock);
    public List<MouvementStock> getHistoriqueMouvements();
    Page<MouvementStock> getHistoriqueMouvementsPaginated(int page, int size);
    List<MouvementStock> getDerniersMouvements();
    List<MouvementStock> findByDateBetweenOrderByDateAsc();


}
