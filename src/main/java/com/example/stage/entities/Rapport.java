package com.example.stage.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter@Setter @NoArgsConstructor
@AllArgsConstructor
@Entity

public class Rapport {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private Date date;
    @Enumerated(EnumType.STRING)
    private RapportType type;

    public void setDate(Date date) {
        this.date = date;
    }

    public void setType(RapportType type) {
        this.type = type;
    }

    public RapportType getType() {
        return type;
    }
}
