/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.parsers;

import hr.algebra.model.Author;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Luka
 */
public class AuthorParser {

    public static List<Author> parse(String authorsString) {
        List<Author> authors = new ArrayList<>();

        if (authorsString != null && !authorsString.isEmpty()) {
            if (authorsString.startsWith("[") && authorsString.endsWith("]")) {
                authorsString = authorsString.substring(1, authorsString.length() - 1);
            } else {
                authorsString = authorsString.trim();
            }
            String[] authorEntries = authorsString.split("Author: ");

            for (String entry : authorEntries) {
                entry = entry.trim();

                if (!entry.isEmpty()) {
                    String[] fields = entry.split(",");
                    String jmbag = null;
                    String fullName = null;

                    for (String field : fields) {
                        field = field.trim();
                        if (field.startsWith("JMBAG=")) {
                            jmbag = field.split("=")[1].trim();
                        } else if (field.startsWith("Name=")) {
                            fullName = field.split("=")[1].trim();
                        }
                    }

                    if (jmbag != null && fullName != null) {
                        String[] nameParts = fullName.split(" ", 2); 
                        String name = nameParts[0];
                        String surname = nameParts.length > 1 ? nameParts[1] : "";
                        authors.add(new Author(jmbag, name, surname));
                    }
                }
            }
        }

        return authors;
    }
    
    private AuthorParser() {
    }
    
}
