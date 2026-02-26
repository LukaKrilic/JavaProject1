/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.dal;

import hr.algebra.model.Article;
import hr.algebra.model.Author;
import hr.algebra.model.User;
import java.util.List;
import java.util.Optional;
import java.util.TreeSet;

/**
 *
 * @author Luka
 */
public interface Repository {
    
    int createArticle(Article article) throws Exception;
    void createArticles(List<Article> articles) throws Exception;
    void updateArticle(int id, Article article) throws Exception;
    void deleteArticle(int id) throws Exception;
    Optional <Article> selectArticle(int id) throws Exception;
    List<Article> selectArticles() throws Exception;
    void deleteArticles() throws Exception;
    
    void createAuthor (Author author) throws Exception;
    TreeSet<Author> selectAuthors() throws Exception;
    
    void createUser (User user) throws Exception;
    List<User> selectUsers() throws Exception;
}
