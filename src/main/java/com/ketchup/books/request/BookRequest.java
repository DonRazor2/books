package com.ketchup.books.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class BookRequest {

    @Size(min = 1, max = 30)
    private String tittle;

    @Size(min = 1, max = 45)
    private String author;

    @Size(min = 1, max = 30)
    private String category;

    @Min(value = 1)
    @Max(value = 10)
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
