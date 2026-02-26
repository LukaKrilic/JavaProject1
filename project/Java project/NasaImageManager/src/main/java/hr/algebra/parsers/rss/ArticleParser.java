/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.parsers.rss;

import hr.algebra.factory.ParserFactory;
import hr.algebra.factory.UrlConnectionFactory;
import hr.algebra.model.Article;
import hr.algebra.utilities.FileUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.XMLEvent;

/**
 *
 * @author Luka
 */
public class ArticleParser {

    private static void uploadPicture(Article article, String src) {

        try {
            String ext = src.substring(src.lastIndexOf("."));
            if (ext.length() > 5) {
                ext = EXT;
            }

            String name = UUID.randomUUID() + ext;
            String dst = DIR + File.separator + name;

            FileUtils.copyFromUrl(src, dst);

            article.setPicturePath(dst);
            
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private enum TagType {
        ITEM("item"),
        TITLE("title"),
        LINK("link"),
        DESCRIPTION("description"),
        ENCLOSURE("enclosure"),
        PUB_DATE("pubDate");

        private final String name;

        private TagType(String name) {
            this.name = name;
        }

        private static Optional<TagType> from(String name) {

            for (TagType value : values()) {
                if (value.name.equals(name)) {
                    return Optional.of(value);
                }
            }

            return Optional.empty();
        }
    }

    private static final String RSS_URL = "https://www.nasa.gov/feeds/iotd-feed/";
    private static final String ATTRIBUTE_URL = "url";
    private static final String EXT = ".jpg";
    private static final String DIR = "assets";

    public static List<Article> parse() throws IOException, XMLStreamException {
        List<Article> articles = new ArrayList<>();

        HttpURLConnection con = UrlConnectionFactory.getHttpUrlConnection(RSS_URL);

        try (InputStream is = con.getInputStream()) {
            XMLEventReader reader = ParserFactory.createStaxParser(is);

            Optional<TagType> tagType = Optional.empty();
            StartElement startElement = null;
            Article article = null;

            while (reader.hasNext()) {
                XMLEvent event = reader.nextEvent();

                switch (event.getEventType()) {
                    case XMLStreamConstants.START_ELEMENT:

                        startElement = event.asStartElement();

                        String qName = startElement.getName().getLocalPart();

                        tagType = TagType.from(qName);

                        if (tagType.isPresent() && tagType.get().equals(TagType.ITEM)) {
                            article = new Article();
                            articles.add(article);
                        }

                        break;

                    case XMLStreamConstants.CHARACTERS:

                        String data = event.asCharacters().getData();

                        if (tagType.isPresent() && article != null) {
                            switch (tagType.get()) {
                                case TITLE:
                                    if (!data.isBlank()) {
                                        article.setTitle(data);
                                    }
                                    break;
                                case LINK:
                                    if (!data.isBlank()) {
                                        article.setLink(data);
                                    }
                                    break;
                                case DESCRIPTION:
                                    if (!data.isBlank()) {
                                        article.setDescription(data);
                                    }
                                    break;
                                case ENCLOSURE:

                                    if (startElement != null) {
                                        Attribute attribute = startElement.getAttributeByName(new QName(ATTRIBUTE_URL));
                                        if (attribute != null) {
                                            uploadPicture(article, attribute.getValue());
                                        }
                                    }

                                    break;
                                case PUB_DATE:
                                    if (!data.isBlank()) {
                                        article.setPublishedDate(
                                                ZonedDateTime.parse(data, DateTimeFormatter.RFC_1123_DATE_TIME)
                                        );
                                    }
                                    break;
                            }
                        }

                        break;
                }
            }

        }

        return articles;
    }

    private ArticleParser() {
    }

}
