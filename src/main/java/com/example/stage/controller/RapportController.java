package com.example.stage.controller;

import com.example.stage.entities.Rapport;
import com.example.stage.entities.RapportType;
import com.example.stage.service.IServiceRapport;
import com.example.stage.service.RapportExportService;
import lombok.AllArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rapports")
@AllArgsConstructor
public class RapportController {

    IServiceRapport iServiceRapport;
    RapportExportService rapportExportService;
    @Autowired
    public RapportController(RapportExportService rapportExportService,IServiceRapport iServiceRapport) {
        this.rapportExportService = rapportExportService;
        this.iServiceRapport=iServiceRapport;
    }

    @PostMapping("/create")
    public Rapport createRapport(@RequestBody Rapport rapport){
        return iServiceRapport.createRapport(rapport.getType());
    }
    @GetMapping("/all")
    public List<Rapport> getAllRapports(){
        return iServiceRapport.getAllRapports();
    }
    @GetMapping("/{id}")
    public Rapport getRapportById(@PathVariable int id){
        return iServiceRapport.getRapportById(id);
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportRapport(@RequestParam String type) throws Exception {
        System.out.println("🔍 Paramètre brut reçu : [" + type + "]");

        RapportType rapportType;
        try {
            rapportType = RapportType.valueOf(type.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("❌ Type de rapport invalide : " + type);
        }

        byte[] data = rapportExportService.exportEtatStock(rapportType);

        String contentType = (rapportType == RapportType.PDF)
                ? "application/pdf"
                : "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

        String filename = "etat-stock." + (rapportType == RapportType.PDF ? "pdf" : "xlsx");



        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                .contentType(MediaType.parseMediaType(contentType))
                .body(data);
    }

}
