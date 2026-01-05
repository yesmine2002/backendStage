package com.example.stage.service;

import com.example.stage.entities.Rapport;
import com.example.stage.entities.RapportType;
import com.example.stage.repository.RapportRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@AllArgsConstructor
public class ServiceRapport implements IServiceRapport{
    private final RapportRepository rapportRepository;
    @Autowired
    public ServiceRapport(RapportRepository rapportRepository){
        this.rapportRepository=rapportRepository;
    }
    @Override
    public Rapport createRapport(RapportType rapportType) {
        Rapport rapport=new Rapport();
        rapport.setDate(new Date());
        rapport.setType(rapportType);
        return rapportRepository.save(rapport);
    }

    @Override
    public List<Rapport> getAllRapports() {
        return rapportRepository.findAll();
    }

    @Override
    public Rapport getRapportById(int id) {
        return rapportRepository.findById(id).get();
    }
}
