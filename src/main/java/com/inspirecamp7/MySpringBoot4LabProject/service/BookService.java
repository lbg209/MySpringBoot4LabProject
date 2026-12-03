package com.inspirecamp7.MySpringBoot4LabProject.service;

import com.inspirecamp7.MySpringBoot4LabProject.controller.dto.BookDTO;
import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import com.inspirecamp7.MySpringBoot4LabProject.exception.BusinessException;
import com.inspirecamp7.MySpringBoot4LabProject.exception.ErrorCode;
import com.inspirecamp7.MySpringBoot4LabProject.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    @Transactional
    public BookDTO.BookResponse createBook(BookDTO.BookCreateRequest request) {

        if (bookRepository.existsByIsbn(request.getIsbn())){
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
        }

        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .price(request.getPrice())
                .build();

        Book saveBook = bookRepository.save(book);

        return BookDTO.BookResponse.fromEntity(saveBook);
    }

    public List<BookDTO.BookResponse> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(bookEntity -> BookDTO.BookResponse.fromEntity(bookEntity))
                .toList();
    }

    public BookDTO.BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        return BookDTO.BookResponse.fromEntity(book);
    }

    public BookDTO.BookResponse getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "isbn", isbn));

        return BookDTO.BookResponse.fromEntity(book);
    }

    public List<BookDTO.BookResponse> getBooksByAuthor(String author) {

        return bookRepository.findByAuthor(author)
                .stream()
                .map(bookEntity -> BookDTO.BookResponse.fromEntity(bookEntity))
                .toList();
    }

    @Transactional
    public BookDTO.BookResponse updateBook(Long id, BookDTO.BookUpdateRequest request) {

        Book existBook = bookRepository.findById(id).orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        // 입력된 값이 있는 필드만 수정
        if (request.getTitle() != null) {
            existBook.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null) {
            existBook.setAuthor(request.getAuthor());
        }

        if (request.getPrice() != null) {
            existBook.setPrice(request.getPrice());
        }

        return BookDTO.BookResponse.fromEntity(existBook);
    }

    @Transactional
    public void deleteBook(Long id) {

        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        bookRepository.delete(book);
    }
}
