package com.inspirecamp7.MySpringBoot4LabProject.service;

import com.inspirecamp7.MySpringBoot4LabProject.controller.dto.BookDTO;
import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import com.inspirecamp7.MySpringBoot4LabProject.entity.BookDetail;
import com.inspirecamp7.MySpringBoot4LabProject.exception.BusinessException;
import com.inspirecamp7.MySpringBoot4LabProject.exception.ErrorCode;
import com.inspirecamp7.MySpringBoot4LabProject.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // 책 생성
    @Transactional
    public BookDTO.Response createBook(BookDTO.Request request) {

        if (bookRepository.existsByIsbn(request.getIsbn())){
            throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
        }

        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .price(request.getPrice())
                .build();

        BookDetail bookDetail = BookDetail.builder()
                .description(request.getDetailRequest().getDescription())
                .language(request.getDetailRequest().getLanguage())
                .pageCount(request.getDetailRequest().getPageCount())
                .publisher(request.getDetailRequest().getPublisher())
                .coverImageUrl(request.getDetailRequest().getCoverImageUrl())
                .edition(request.getDetailRequest().getEdition())
                .book(book)
                .build();

        book.setBookDetail(bookDetail);

        Book saveBook = bookRepository.save(book);

        return BookDTO.Response.fromEntity(saveBook);
    }

    // 모든 책 조회
    public List<BookDTO.Response> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(bookEntity -> BookDTO.Response.fromEntity(bookEntity))
                .toList();
    }

    // ID 또는 ISBN으로 특정 책 조회
    public BookDTO.Response getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        return BookDTO.Response.fromEntity(book);
    }

    //ID 또는 ISBN으로 특정 책 조회
    public BookDTO.Response getBookByIsbn(String isbn) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "isbn", isbn));

        return BookDTO.Response.fromEntity(book);
    }

    //저자로 책 검색
    public List<BookDTO.Response> getBooksByAuthor(String author) {

        return bookRepository.findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(bookEntity -> BookDTO.Response.fromEntity(bookEntity))
                .toList();
    }

    public List<BookDTO.Response> getBooksByTitle(String title) {

        return bookRepository.findByTitle(title)
                .stream()
                .map(bookEntity -> BookDTO.Response.fromEntity(bookEntity))
                .toList();
    }

    // 책 수정
    @Transactional
    public BookDTO.Response updateBook(Long id, BookDTO.BookUpdateRequest request) {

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

        return BookDTO.Response.fromEntity(existBook);
    }

    // 책 삭제
    @Transactional
    public void deleteBook(Long id) {

        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        bookRepository.delete(book);
    }

    // Book의 일부 필드만 수정

    @Transactional
    public BookDTO.Response updateBookPatch(Long id, BookDTO.BookPatchRequest request) {

        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        if (request.getTitle() != null) {
            book.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null) {
            book.setAuthor(request.getAuthor());
        }

        if (request.getPrice() != null) {
            book.setPrice(request.getPrice());
        }

        if (request.getIsbn() != null) {

            if (!book.getIsbn().equals(request.getIsbn()) && bookRepository.existsByIsbn(request.getIsbn())) {

                throw new BusinessException(ErrorCode.ISBN_DUPLICATE, request.getIsbn());
            }

            book.setIsbn(request.getIsbn());
        }

        if (request.getDetailRequest() != null) {

            BookDetail detail = book.getBookDetail();

            if (detail != null) {

                if (request.getDetailRequest().getDescription() != null) {
                    detail.setDescription(
                            request.getDetailRequest().getDescription());
                }

                if (request.getDetailRequest().getLanguage() != null) {
                    detail.setLanguage(
                            request.getDetailRequest().getLanguage());
                }

                if (request.getDetailRequest().getPageCount() != null) {
                    detail.setPageCount(
                            request.getDetailRequest().getPageCount());
                }

                if (request.getDetailRequest().getPublisher() != null) {
                    detail.setPublisher(
                            request.getDetailRequest().getPublisher());
                }

                if (request.getDetailRequest().getCoverImageUrl() != null) {
                    detail.setCoverImageUrl(
                            request.getDetailRequest().getCoverImageUrl());
                }

                if (request.getDetailRequest().getEdition() != null) {
                    detail.setEdition(
                            request.getDetailRequest().getEdition());
                }
            }
        }

        return BookDTO.Response.fromEntity(book);
    }

    // BookDetail의 일부 필드만 수정
    @Transactional
    public BookDTO.Response updateBookDetailPatch(Long id, BookDTO.BookDetailPatchRequest request) {

        Book book = bookRepository.findById(id).orElseThrow(() -> new BusinessException(
                        ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        BookDetail detail = book.getBookDetail();

        if (detail == null) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND, "BookDetail", "bookId", id);
        }

        if (request.getDescription() != null) {
            detail.setDescription(request.getDescription());
        }

        if (request.getLanguage() != null) {
            detail.setLanguage(request.getLanguage());
        }

        if (request.getPageCount() != null) {
            detail.setPageCount(request.getPageCount());
        }

        if (request.getPublisher() != null) {
            detail.setPublisher(request.getPublisher());
        }

        if (request.getCoverImageUrl() != null) {
            detail.setCoverImageUrl(request.getCoverImageUrl());
        }

        if (request.getEdition() != null) {
            detail.setEdition(request.getEdition());
        }

        return BookDTO.Response.fromEntity(book);
    }
}
