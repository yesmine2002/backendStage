package com.example.stage.controller;

import com.example.stage.entities.Article;
import com.example.stage.service.IServiceArticle;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@AllArgsConstructor
public class ArticleController {
    private final IServiceArticle iServiceArticle;
    @Autowired
    public ArticleController(IServiceArticle iServiceArticle) {
        this.iServiceArticle = iServiceArticle;
    }

    @PostMapping("/add")
    public Article createArticle(@RequestBody Article article) {
        return iServiceArticle.createArticle(article);
    }

    @GetMapping("/{idA}")
    public Article findArticleById(@PathVariable int idA) {
        return iServiceArticle.findArticleById(idA);
    }

    @GetMapping("/all")
    public List<Article> findAllArticles() {
        return iServiceArticle.findAllArticles();
    }

    @PutMapping("/update/{id}")
    public Article updateArticle(@PathVariable int id, @RequestBody Article article) {
        article.setId(id);
        return iServiceArticle.updateArticle(article);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteArticle(@PathVariable int id){
        iServiceArticle.deleteArticle(id);
    }

    @GetMapping("/search/nom")
    public List<Article> searchByNom(@RequestParam String nomArticle) {
        return iServiceArticle.searchByNom(nomArticle);
    }

    @GetMapping("/search/reference")
    public List<Article> searchByReference(@RequestParam String reference) {
        return iServiceArticle.searchByReference(reference);
    }
    @GetMapping("/alertes")
    public List<Article> findArticlesEnAlerte() {
        return iServiceArticle.findArticlesEnAlerte();
    }
}