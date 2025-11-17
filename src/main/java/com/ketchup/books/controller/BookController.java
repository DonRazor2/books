package com.ketchup.books.controller;

import com.ketchup.books.entity.Book;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/books")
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

    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) final String category) {
        if (category == null) {
            return books;
        }

        return books.stream()
                .filter(book -> StringUtils.equalsIgnoreCase(category, book.getCategory()))
                .toList();
    }

    @GetMapping("/{tittle}")
    public Book getBookByTittle(@PathVariable final String tittle) {
        return books.stream()
                .filter(book -> StringUtils.containsAnyIgnoreCase(book.getTittle(), tittle))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public void createBook(@RequestBody final Book newBook) {
        boolean isNewBook = books.stream()
                .noneMatch(book -> StringUtils.equalsIgnoreCase(book.getTittle(), newBook.getTittle()));

        if (isNewBook) {
            books.add(newBook);
        }
    }

    @PutMapping("/{tittle}")
    public void updateBook(@PathVariable final String tittle, @RequestBody final Book updatedBook) {
        books.stream()
                .filter(book -> StringUtils.equalsIgnoreCase(book.getTittle(), tittle))
                .findFirst()
                .ifPresent(existingBook -> {
                    existingBook.setTittle(updatedBook.getTittle());
                    existingBook.setAuthor(updatedBook.getAuthor());
                    existingBook.setCategory(updatedBook.getCategory());
                });
        // there's a more performant version but I like this
    }

    @DeleteMapping("/{tittle}")
    public void deleteBook(@PathVariable final String tittle) {
        books.stream()
                .filter(book -> StringUtils.equalsIgnoreCase(book.getTittle(), tittle))
                .findFirst()
                .ifPresent(books::remove);

//        books.removeIf(book -> StringUtils.equalsIgnoreCase(book.getTittle(), tittle));
    }
}
