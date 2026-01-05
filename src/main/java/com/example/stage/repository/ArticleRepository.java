package com.example.stage.repository;

import com.example.stage.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ArticleRepository extends JpaRepository<Article,Integer> {
    List<Article> findByNomArticleContainingIgnoreCase(String nomArticle);
    List<Article> findByReferenceContainingIgnoreCase(String reference);
    @Query("SELECT a FROM Article a WHERE a.quantite <= a.seuilAlerte")
    List<Article> findArticlesEnAlerte();
}
