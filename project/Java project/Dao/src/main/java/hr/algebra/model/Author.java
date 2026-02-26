/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.model;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;

/**
 *
 * @author Luka
 */
@XmlAccessorType(XmlAccessType.FIELD)
public class Author implements Comparable<Author> {
    @XmlAttribute
    private String jmbag;
    private String firstName;
    private String lastName;

    public Author() {
    }

    public String getJmbag() {
        return jmbag;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setJmbag(String jmbag) {
        this.jmbag = jmbag;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Author(String jmbag, String firstName, String lastName) {
        this.jmbag = jmbag;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "Author: " + "JMBAG=" + jmbag + ", Name=" + firstName + " " + lastName;
    }

    @Override
    public int compareTo(Author o) {
        return jmbag.compareTo(o.jmbag);
    }
    
    
}
