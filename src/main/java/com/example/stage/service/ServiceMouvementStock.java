package com.example.stage.service;

import com.example.stage.entities.Article;
import com.example.stage.entities.MouvementStock;
import com.example.stage.entities.Type;
import com.example.stage.repository.ArticleRepository;
import com.example.stage.repository.MouvementStockRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service

public class ServiceMouvementStock implements IServiceMouvementStock{
    @Autowired
    MouvementStockRepository mouvementStockRepository;
    @Autowired
    ArticleRepository articleRepository;

    @Override
    public MouvementStock enregistrerMouvement(MouvementStock mouvementStock) {
        Article article=articleRepository.findById(mouvementStock.getArticle().getId()).
                orElseThrow(()->new RuntimeException("Article introuvable"));

        if (mouvementStock.getType()== Type.entre){
            article.setQuantite(article.getQuantite()+mouvementStock.getQuantitéM());
        } else if (mouvementStock.getType()==Type.sortie) {
            if(article.getQuantite()<mouvementStock.getQuantitéM()){
                throw new RuntimeException("Stock insuffisant pour une sortie !");
            }
            article.setQuantite(article.getQuantite()-mouvementStock.getQuantitéM());
        }
        mouvementStock.setDate(new Date());
        mouvementStock.setArticle(article);

        articleRepository.save(article);
        return mouvementStockRepository.save(mouvementStock);
    }

    @Override
    public List<MouvementStock> getHistoriqueMouvements() {
        return mouvementStockRepository.findAll();
    }

    @Override
    public Page<MouvementStock> getHistoriqueMouvementsPaginated(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("date").descending());
        return mouvementStockRepository.findAll(pageRequest);
    }
    @Override
    public List<MouvementStock> getDerniersMouvements() {
        return mouvementStockRepository.findTop5ByOrderByDateDesc();
    }

    @Override
    public List<MouvementStock> findByDateBetweenOrderByDateAsc() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_WEEK, cal.getFirstDayOfWeek()); // Lundi
        Date debutSemaine = cal.getTime();

        cal.add(Calendar.DAY_OF_WEEK, 6); // Dimanche
        Date finSemaine = cal.getTime();

        return mouvementStockRepository.findByDateBetweenOrderByDateAsc(debutSemaine, finSemaine);
    }


}
