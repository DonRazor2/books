package com.ketchup.books.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class BookExceptionHandler {

    /**
     * Exception handling when book not found
     * @param exception
     * @return
     */
    @ExceptionHandler
    private ResponseEntity<BookErrorResponse> handleException(final  BookNotFoundException exception) {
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
    private ResponseEntity<BookErrorResponse> handleException(final Exception exception) {
        BookErrorResponse bookErrorResponse = new BookErrorResponse(
                HttpStatus.BAD_REQUEST  .value(),
                "Invalid Request", // Generic because of security risks
                System.currentTimeMillis()
        );

        return new ResponseEntity<>(bookErrorResponse, HttpStatus.NOT_FOUND);
    }
}
