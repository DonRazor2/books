package com.ketchup.books.controller;

import ch.qos.logback.core.util.StringUtil;
import com.ketchup.books.entity.Book;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    private final List<Book> books = new ArrayList<>();

    public BookController() {
        initBooks();
    }

    private void initBooks() {
        books.addAll(List.of(
                new Book("tittle one", "author one", "science"),
                new Book("tittle two", "author two", "history"),
                new Book("tittle three", "author three", "math"),
                new Book("tittle four", "author four", "fantasy"),
                new Book("tittle five", "author five", "science"),
                new Book("tittle six", "author six", "science")
        ));
    }

    @GetMapping("/api/books")
    public List<Book> getBooks(@RequestParam(required = false) final String category) {
        if (category == null) {
            return books;
        }

        return books.stream()
                .filter(book -> StringUtils.equalsIgnoreCase(category, book.getCategory()))
                .toList();
    }

    @GetMapping("/api/books/{tittle}")
    public Book getBookByTittle(@PathVariable final String tittle) {
        return books.stream()
                .filter(book -> StringUtils.containsAnyIgnoreCase(book.getTittle() ,tittle))
                .findFirst()
                .orElse(null);
    }
}
