package com.example.stage.service;

import com.example.stage.entities.Article;

import java.util.List;

public interface IServiceArticle {
    public Article createArticle(Article article);
    public Article findArticleById(int idA);
    public List<Article> findAllArticles();
    public Article updateArticle(Article article);
    public List<Article> searchByNom(String nomArticle);
    public List<Article> searchByReference(String reference);
    public List<Article> findArticlesEnAlerte();
    public void deleteArticle (int id);
}
