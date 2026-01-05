package com.example.stage.service;

import com.example.stage.entities.Article;
import com.example.stage.repository.ArticleRepository;
import com.example.stage.repository.FournisseurRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceArticle implements IServiceArticle{
    private final ArticleRepository articleRepository;
    private final NotificationService notificationService;

    @Autowired
    public ServiceArticle(ArticleRepository articleRepository,NotificationService notificationService) {
        this.articleRepository = articleRepository;
        this.notificationService=notificationService;

    }

    @Override
    public Article createArticle(Article article) {
        return articleRepository.save(article);
    }

    @Override
    public Article findArticleById(int idA) {
        return articleRepository.findById(idA).orElseThrow(() -> new RuntimeException("Article non trouvé"));
    }

    @Override
    public List<Article> findAllArticles() {
        return articleRepository.findAll();
    }

    @Override
    public Article updateArticle(Article article) {
        Article updated = articleRepository.save(article);

        // 🔔 Vérifie s'il est en alerte
        if (updated.getQuantite() <= updated.getSeuilAlerte()) {
            notificationService.envoyerAlerte("🚨 Stock critique : " + updated.getNomArticle());
        }

        return updated;
    }


    @Override
    public List<Article> searchByNom(String nomArticle) {
        return articleRepository.findByNomArticleContainingIgnoreCase(nomArticle);
    }

    @Override
    public List<Article> searchByReference(String reference) {
        return articleRepository.findByReferenceContainingIgnoreCase(reference);
    }

    @Override
    public List<Article> findArticlesEnAlerte() {
        return articleRepository.findArticlesEnAlerte();
    }

    @Override
    public void deleteArticle(int id) {
        articleRepository.deleteById(id);
    }
}
