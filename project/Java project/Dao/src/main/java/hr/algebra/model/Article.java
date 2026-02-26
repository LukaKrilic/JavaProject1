/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.model;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Luka
 */
public class Article {

    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.RFC_1123_DATE_TIME;

    private int id;
    private String title;
    private String link;
    private String description;
    private String picturePath;
    private ZonedDateTime publishedDate;
    
    private List<Author> authors = new ArrayList<>();

    public Article() {
    }

    public Article(int id, String title, String link, String description, String picturePath, ZonedDateTime publishedDate, List<Author> authors) {
        this(title, link, description, picturePath, publishedDate, authors);
        setId(id);
    }

    public Article(String title, String link, String description, String picturePath, ZonedDateTime publishedDate, List<Author> authors) {
        setTitle(title);
        setLink(link);
        setDescription(description);
        setPicturePath(picturePath);
        setPublishedDate(publishedDate);
        setAuthors(authors);
    }

    public Article(int id, String title, String link, String description, String picturePath, ZonedDateTime publishedDate) {
        setId(id);
        setTitle(title);
        setLink(link);
        setDescription(description);
        setPicturePath(picturePath);
        setPublishedDate(publishedDate);
    }
    
    

    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPicturePath() {
        return picturePath;
    }

    public void setPicturePath(String picturePath) {
        this.picturePath = picturePath;
    }

    public ZonedDateTime getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(ZonedDateTime publishedDate) {
        this.publishedDate = publishedDate;
    }

    @Override
    public String toString() {
        return id + " - " + title;
    }

}
