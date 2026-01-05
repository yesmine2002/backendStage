package com.example.stage.service;

import com.example.stage.entities.Rapport;
import com.example.stage.entities.RapportType;

import java.util.List;

public interface IServiceRapport {
    public Rapport createRapport(RapportType rapportType);
    public List<Rapport> getAllRapports();
    public Rapport getRapportById(int id);
}
