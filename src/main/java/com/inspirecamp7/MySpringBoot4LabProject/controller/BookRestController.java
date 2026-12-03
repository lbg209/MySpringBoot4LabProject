package com.inspirecamp7.MySpringBoot4LabProject.controller;

import com.inspirecamp7.MySpringBoot4LabProject.controller.dto.BookDTO;
import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import com.inspirecamp7.MySpringBoot4LabProject.exception.BusinessException;
import com.inspirecamp7.MySpringBoot4LabProject.repository.BookRepository;
import com.inspirecamp7.MySpringBoot4LabProject.service.BookService;
import jakarta.validation.Valid;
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

    private final BookService bookService;

    @PostMapping()
    public ResponseEntity<BookDTO.BookResponse> createBook(@Valid @RequestBody BookDTO.BookCreateRequest request) {

        BookDTO.BookResponse createBook = bookService.createBook(request);

        return new ResponseEntity<>(createBook, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<BookDTO.BookResponse>> getBooks() {
        List<BookDTO.BookResponse> allBooks = bookService.getAllBooks();

        return ResponseEntity.ok(allBooks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDTO.BookResponse> getBookById(@PathVariable Long id) {

        BookDTO.BookResponse findBook = bookService.getBookById(id);

        return ResponseEntity.ok(findBook);
    }

    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookDTO.BookResponse> getBookByIsbn(@PathVariable String isbn) {
        BookDTO.BookResponse findBook = bookService.getBookByIsbn(isbn);

        return ResponseEntity.ok(findBook);
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<List<BookDTO.BookResponse>> getBooksByAuthor(@PathVariable String author) {

        List<BookDTO.BookResponse> books = bookService.getBooksByAuthor(author);

        return ResponseEntity.ok(books);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO.BookResponse> updateBook(@PathVariable Long id, @Valid @RequestBody BookDTO.BookUpdateRequest request) {

        BookDTO.BookResponse updatedBook = bookService.updateBook(id, request);

        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }
}
