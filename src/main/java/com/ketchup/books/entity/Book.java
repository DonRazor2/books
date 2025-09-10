package com.ketchup.books.entity;

public class Book {

    public Book(String tittle, String author, String category) {
        this.tittle = tittle;
        this.author = author;
        this.category = category;
    }

    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    private String tittle;
    private String author;
    private String category;
}
