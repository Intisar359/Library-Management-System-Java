package Classes;

import java.io.Serializable;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import static javax.swing.JOptionPane.showMessageDialog;


public class Book {
    private String title;
    private String ISBN;
    private String authorName;
    private double unitPrice;
    private int quantity;
    private String category; 

    public Book(String title, String ISBN, String authorName, double unitPrice, int quantity, String category) {
        this.title = title;
        this.ISBN = ISBN;
        this.authorName = authorName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.category = category; 
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getCategory() {
        return category;
    }

    public void setCategory(String authorName) {
        this.category = category;
    }


    @Override
    public String toString() {
        return "Title: " + title +
                "\nISBN: " + ISBN +
                "\nAuthor: " + authorName +
                "\nUnit Price: " + unitPrice +
                "\nQuantity: " + quantity+
                "\nCategory: " + category;
    }
}
