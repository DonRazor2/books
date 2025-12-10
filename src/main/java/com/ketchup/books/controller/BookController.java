package com.ketchup.books.controller;

import com.ketchup.books.entity.Book;
import com.ketchup.books.exception.BookErrorResponse;
import com.ketchup.books.exception.BookNotFoundException;
import com.ketchup.books.request.BookRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Tag(name = "Books API", description = "Book related operations")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final List<Book> books = new ArrayList<>();

    public BookController() {
        initBooks();
    }

    private void initBooks() {
        books.addAll(List.of(
                new Book(1, "Computer Science Pro", "Chad Darby", "Computer Science", 5),
                new Book(2, "Java spring master", "Eric Roby", "Computer Science", 5),
                new Book(3, "1+1", "Joe Doe", "Math", 5),
                new Book(4, "Why bear Hibernate", "Bobby Knuckles", "Science", 10),
                new Book(5, "Pirate's treasure", "Johny Jacky", "History", 4),
                new Book(6, "2+2", "Joe Doe", "Math", 1)
        ));
    }

    @Operation(summary = "Get all books", description = "Get a list of books")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Book> getBooks(@Parameter(description = "Optional query parameter") @RequestParam(required = false) final String category) {
        if (category == null) {
            return books;
        }

        return books.stream()
                .filter(book -> StringUtils.equalsIgnoreCase(category, book.getCategory()))
                .toList();
    }

    @Operation(summary = "Get book by id")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public Book getBookByID(@Parameter(description = "id of book") @PathVariable @Min(value = 1) final long id) {
        return books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElseThrow(
                        () -> new BookNotFoundException("Book not found at " + id)
                );
    }

    @Operation(summary = "Add new book")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public void createBook(@Valid @RequestBody final BookRequest bookRequest) {
        final long id = generateNumericUniqueId();

        final Book newBook = convertToBook(id, bookRequest);
        books.add(newBook);
    }

    @Operation(summary = "Update a book by id")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PutMapping("/{id}")
    public Book updateBook(@Parameter(description = "id of book") @PathVariable @Min(value = 1) final long id, @Valid @RequestBody final BookRequest bookRequest) {
        Book existingBook = books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElseThrow(() -> new BookNotFoundException("Book not found " + id));

        updateBookFromRequest(bookRequest, existingBook);

        return existingBook;
    }

    @Operation(summary = "Delete a book by id")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteBook(@Parameter(description = "id of book") @PathVariable @Min(value = 1) final long id) {
        books.stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .ifPresentOrElse(
                        books::remove,
                        () -> {
                            throw new BookNotFoundException("Book not found " + id);
                        }
                );
    }

    /**
     * Helper for unique ids
     *
     * @return random id
     */
    public static long generateNumericUniqueId() {
        long timestamp = System.currentTimeMillis();
        int random = ThreadLocalRandom.current().nextInt(1000, 9999);
        return Long.parseLong(timestamp + "" + random);
    }

    /**
     * convert bookRequest to Book
     *
     * @return new book from request
     */
    private Book convertToBook(final long id, BookRequest bookRequest) {
        return new Book(id, bookRequest.getTittle(), bookRequest.getAuthor(), bookRequest.getCategory(), bookRequest.getRating());
    }

    /**
     * Changes the book properties based of book request
     * @param bookRequest
     * @param existingBook
     */
    private static void updateBookFromRequest(BookRequest bookRequest, Book existingBook) {
        existingBook.setTittle(bookRequest.getTittle());
        existingBook.setAuthor(bookRequest.getAuthor());
        existingBook.setCategory(bookRequest.getCategory());
        existingBook.setRating(bookRequest.getRating());
    }

    /**
     * Exception handling when book not found
     * @param exception
     * @return
     */
    @ExceptionHandler
    private ResponseEntity<BookErrorResponse> handleException(BookNotFoundException exception) {
        BookErrorResponse bookErrorResponse = new BookErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                exception.getMessage(),
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(bookErrorResponse, HttpStatus.NOT_FOUND);
    }

    /**
     * General exception handling
     * @param exception
     * @return
     */
    @ExceptionHandler
    private ResponseEntity<BookErrorResponse> handleException(Exception exception) {
        BookErrorResponse bookErrorResponse = new BookErrorResponse(
                HttpStatus.BAD_REQUEST  .value(),
                "Invalid Request", // Generic because of security risks
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(bookErrorResponse, HttpStatus.NOT_FOUND);
    }
}
