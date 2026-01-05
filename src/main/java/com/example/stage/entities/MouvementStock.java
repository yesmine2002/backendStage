package com.example.stage.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class MouvementStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idM;
    @JsonProperty("quantitéM")
    private int quantitéM;


    @JsonProperty("quantiteM")
    private int quantiteM;
    private Date date;
    @Enumerated(EnumType.STRING)
    private Type type;

    @ManyToOne()
    @JoinColumn(name="article_id")
    private Article article;




    public Article getArticle() {
        return article;
    }

    public Type getType() {
        return type;
    }

    public int getQuantitéM() {
        return quantiteM;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    public Date getDate() {
        return date;
    }

    public int getIdM() {
        return idM;
    }



    public void setType(Type type) {
        this.type = type;
    }

    public void setIdM(int idM) {
        this.idM = idM;
    }

    public void setQuantiteM(int quantiteM) {
        this.quantiteM = quantiteM;
    }
}
