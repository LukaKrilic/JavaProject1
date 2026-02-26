/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.dal.sql;

import hr.algebra.dal.Repository;
import hr.algebra.model.Article;
import hr.algebra.model.Author;
import hr.algebra.model.User;
import hr.algebra.parsers.AuthorParser;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.TreeSet;
import javax.sql.DataSource;

public class SqlRepository implements Repository {

    private static final String ID_ARTICLE = "IDArticle";
    private static final String TITLE = "Title";
    private static final String LINK = "Link";
    private static final String DESCRIPTION = "Description";
    private static final String PICTURE_PATH = "PicturePath";
    private static final String PUBLISHED_DATE = "PublishedDate";

    private static final String FIRST_NAME = "FirstName";
    private static final String LAST_NAME = "LastName";
    private static final String JMBAG = "JMBAG";

    private static final String AUTHORS = "Authors";

    private static final String CREATE_ARTICLE = "{ CALL createArticle (?,?,?,?,?,?,?) }";
    private static final String UPDATE_ARTICLE = "{ CALL updateArticle (?,?,?,?,?,?,?) }";
    private static final String DELETE_ARTICLE = "{ CALL deleteArticle (?) }";
    private static final String SELECT_ARTICLE = "{ CALL selectArticle (?) }";
    private static final String SELECT_ARTICLES = "{ CALL selectArticles }";
    private static final String DELETE_ARTICLES = "{ CALL deleteArticles }";

    private static final String CREATE_AUTHOR = "{ CALL createAuthor (?,?,?) }";
    private static final String SELECT_AUTHORS = "{ CALL selectAuthors }";
    
    private static final String USERNAME = "Username";
    private static final String PASSWORD = "Password";
    private static final String ADMIN = "Admin";
    
    private static final String CREATE_USER = "{ CALL createUser (?,?,?) }";
    private static final String SELECT_USERS = "{ CALL selectUsers }";
    

    @Override
    public int createArticle(Article article) throws Exception {

        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(CREATE_ARTICLE)) {

            stmt.setString(TITLE, article.getTitle());
            stmt.setString(LINK, article.getLink());
            stmt.setString(DESCRIPTION, article.getDescription());
            stmt.setString(PICTURE_PATH, article.getPicturePath());
            stmt.setString(PUBLISHED_DATE,
                    article.getPublishedDate()
                            .format(Article.DATE_FORMATTER)
            );

            stmt.setString(AUTHORS, article.getAuthors().toString());

            stmt.registerOutParameter(ID_ARTICLE, Types.INTEGER);

            stmt.executeUpdate();

            return stmt.getInt(ID_ARTICLE);
        }

    }

    @Override
    public void createArticles(List<Article> articles) throws Exception {
        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(CREATE_ARTICLE)) {

            for (Article article : articles) {

                stmt.setString(TITLE, article.getTitle());
                stmt.setString(LINK, article.getLink());
                stmt.setString(DESCRIPTION, article.getDescription());
                stmt.setString(PICTURE_PATH, article.getPicturePath());
                stmt.setString(PUBLISHED_DATE,
                        article.getPublishedDate()
                                .format(Article.DATE_FORMATTER)
                );

                stmt.setString(AUTHORS, article.getAuthors().toString());

                stmt.registerOutParameter(ID_ARTICLE, Types.INTEGER);

                stmt.executeUpdate();
            }
        }
    }

    @Override
    public void updateArticle(int id, Article article) throws Exception {
        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(UPDATE_ARTICLE)) {

            stmt.setString(TITLE, article.getTitle());
            stmt.setString(LINK, article.getLink());
            stmt.setString(DESCRIPTION, article.getDescription());
            stmt.setString(PICTURE_PATH, article.getPicturePath());
            stmt.setString(PUBLISHED_DATE,
                    article.getPublishedDate()
                            .format(Article.DATE_FORMATTER)
            );
            stmt.setString(AUTHORS, article.getAuthors().toString());

            stmt.setInt(ID_ARTICLE, id);

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteArticle(int id) throws Exception {
        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(DELETE_ARTICLE)) {

            stmt.setInt(ID_ARTICLE, id);

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteArticles() throws Exception {
        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(DELETE_ARTICLES)) {

            stmt.executeUpdate();
        }
    }

    @Override
    public Optional<Article> selectArticle(int id) throws Exception {
        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(SELECT_ARTICLE)) {

            stmt.setInt(ID_ARTICLE, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String authorsString = rs.getString(AUTHORS);
                    List<Author> authors = AuthorParser.parse(authorsString);
                    return Optional.of(
                            new Article(
                                    rs.getInt(ID_ARTICLE),
                                    rs.getString(TITLE),
                                    rs.getString(LINK),
                                    rs.getString(DESCRIPTION),
                                    rs.getString(PICTURE_PATH),
                                    ZonedDateTime.parse(rs.getString(PUBLISHED_DATE), Article.DATE_FORMATTER), 
                                    authors
                            )
                    );
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Article> selectArticles() throws Exception {

        List<Article> articles = new ArrayList<>();

        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(SELECT_ARTICLES)) {

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    articles.add(
                            new Article(
                                    rs.getInt(ID_ARTICLE),
                                    rs.getString(TITLE),
                                    rs.getString(LINK),
                                    rs.getString(DESCRIPTION),
                                    rs.getString(PICTURE_PATH),
                                    ZonedDateTime.parse(rs.getString(PUBLISHED_DATE), Article.DATE_FORMATTER))
                    );
                }
            }
        }

        return articles;
    }

    @Override
    public void createAuthor(Author author) throws Exception {
        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(CREATE_AUTHOR)) {

            stmt.setString(JMBAG, author.getJmbag());
            stmt.setString(FIRST_NAME, author.getFirstName());
            stmt.setString(LAST_NAME, author.getLastName());

            stmt.executeUpdate();

        }
    }

    @Override
    public TreeSet<Author> selectAuthors() throws Exception {
        TreeSet<Author> authors = new TreeSet<>();

        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(SELECT_AUTHORS)) {

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    authors.add(
                            new Author(rs.getString(JMBAG), rs.getString(FIRST_NAME), rs.getString(LAST_NAME)));
                }
            }
        }

        return authors;
    }

    @Override
    public void createUser(User user) throws Exception {
        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(CREATE_USER)) {

            stmt.setString(USERNAME, user.getUserName());
            stmt.setString(PASSWORD, user.getPassword());
            stmt.setInt(ADMIN, user.getAdmin());

            stmt.executeUpdate();

        }}

    @Override
    public List<User> selectUsers() throws Exception {
        List<User> users = new ArrayList<>();

        DataSource dataSource = DataSourceSingleton.getInstance();

        try (Connection con = dataSource.getConnection(); CallableStatement stmt = con.prepareCall(SELECT_USERS)) {

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    users.add(
                            new User(rs.getString(USERNAME), rs.getString(PASSWORD), rs.getInt(ADMIN)));
                }
            }
        }

        return users;
    }

}


    


