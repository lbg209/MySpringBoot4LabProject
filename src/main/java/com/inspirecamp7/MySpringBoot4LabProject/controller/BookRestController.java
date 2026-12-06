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

    // POST /api/books - 책 생성
    @PostMapping()
    public ResponseEntity<BookDTO.Response> createBook(@Valid @RequestBody BookDTO.Request request) {

        BookDTO.Response createBook = bookService.createBook(request);

        return new ResponseEntity<>(createBook, HttpStatus.CREATED);
    }

    // GET /api/books - 모든 책 조회
    @GetMapping()
    public ResponseEntity<List<BookDTO.Response>> getBooks() {
        List<BookDTO.Response> allBooks = bookService.getAllBooks();

        return ResponseEntity.ok(allBooks);
    }

    // GET /api/books/{id} - ID로 책 조회
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO.Response> getBookById(@PathVariable Long id) {

        BookDTO.Response findBook = bookService.getBookById(id);

        return ResponseEntity.ok(findBook);
    }

    // GET /api/books/isbn/{isbn} - ISBN으로 책 조회
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookDTO.Response> getBookByIsbn(@PathVariable String isbn) {
        BookDTO.Response findBook = bookService.getBookByIsbn(isbn);

        return ResponseEntity.ok(findBook);
    }

    //GET /api/books/search/author?author={author} - 저자로 책 검색
    @GetMapping("/search/author")
    public ResponseEntity<List<BookDTO.Response>> getBooksByAuthor(@RequestParam String author) {

        List<BookDTO.Response> books = bookService.getBooksByAuthor(author);

        return ResponseEntity.ok(books);
    }

    //GET /api/books/search/title?title={title} - 제목으로 책 검색
    @GetMapping("/search/title")
    public ResponseEntity<List<BookDTO.Response>> getBooksByTitle(@RequestParam String title) {

        List<BookDTO.Response> books = bookService.getBooksByTitle(title);

        return ResponseEntity.ok(books);
    }

    // PUT /api/books/{id} - 책 수정
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO.Response> updateBook(@PathVariable Long id, @Valid @RequestBody BookDTO.BookUpdateRequest request) {

        BookDTO.Response updatedBook = bookService.updateBook(id, request);

        return ResponseEntity.ok(updatedBook);
    }

    // DELETE /api/books/{id} - 책 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }

    // PATCH /api/books/{id} - 책 기본 정보 부분 수정
    @PatchMapping("/{id}")
    public ResponseEntity<BookDTO.Response> updateBookPatch(@PathVariable Long id, @RequestBody BookDTO.BookPatchRequest request) {

        BookDTO.Response updatedBook = bookService.updateBookPatch(id, request);

        return ResponseEntity.ok(updatedBook);
    }


    // PATCH /api/books/{id}/detail - 책 상세 정보 부분 수정
    @PatchMapping("/{id}/detail")
    public ResponseEntity<BookDTO.Response> updateBookDetailPatch(@PathVariable Long id, @RequestBody BookDTO.BookDetailPatchRequest request) {

        BookDTO.Response updatedBook = bookService.updateBookDetailPatch(id, request);

        return ResponseEntity.ok(updatedBook);
    }

}
