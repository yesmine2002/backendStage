package com.example.stage.controller;

import com.example.stage.entities.MouvementStock;
import com.example.stage.service.IServiceMouvementStock;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/mouvements")

public class MouvementStockController {
    @Autowired
    IServiceMouvementStock iServiceMouvementStock;
    @PostMapping("/ajouter")
    public MouvementStock enregistrerMouvement(@RequestBody MouvementStock mouvementStock){
        System.out.println("✅ Requête reçue pour /ajouter");
        return iServiceMouvementStock.enregistrerMouvement(mouvementStock);
    }
    @GetMapping("/historique")
    public List<MouvementStock> getHistoriqueMouvements(){
        return iServiceMouvementStock.getHistoriqueMouvements();
    }

    @GetMapping("/pagination")
    public Page<MouvementStock> getHistoriqueMouvementsPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return iServiceMouvementStock.getHistoriqueMouvementsPaginated(page, size);
    }
    @GetMapping("/derniers")
    public List<MouvementStock> getDerniersMouvements() {
        return iServiceMouvementStock.getDerniersMouvements();
    }
    @GetMapping("/semaine")
    public List<MouvementStock> getMouvementsSemaine() {
        return iServiceMouvementStock.findByDateBetweenOrderByDateAsc();
    }

}
