package com.inspirecamp7.MySpringBoot4LabProject.controller;

import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import com.inspirecamp7.MySpringBoot4LabProject.exception.BusinessException;
import com.inspirecamp7.MySpringBoot4LabProject.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/books")
public class BookRestController {

    private final BookRepository bookRepository;

    @PostMapping()
    public Book create(@RequestBody Book book) {

        return bookRepository.save(book);
    }

    @GetMapping()
    public List<Book> getBooks() {

        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {

        Optional<Book> findBook = bookRepository.findById(id);

        return findBook
                .map(book -> ResponseEntity.ok(book))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/isbn/{isbn}")
    public Book getBookByIsbn(@PathVariable String isbn) {
        Optional<Book> OptionalBook = bookRepository.findByIsbn(isbn);

        Book book = OptionalBook.orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        return book;
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book newBook) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        book.setTitle(newBook.getTitle());
        book.setIsbn(newBook.getIsbn());

        return bookRepository.save(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException("Book Not Found", HttpStatus.NOT_FOUND));

        bookRepository.delete(book);

        return ResponseEntity.ok().build();
    }
}
