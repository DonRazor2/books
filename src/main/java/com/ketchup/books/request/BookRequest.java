package com.ketchup.books.request;

public class BookRequest {

    private String tittle;
    private String author;
    private String category;
    private int rating;

    public BookRequest(String tittle, String author, String category, int rating) {
        this.tittle = tittle;
        this.author = author;
        this.category = category;
        this.rating = rating;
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

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}
