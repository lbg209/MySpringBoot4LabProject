package com.inspirecamp7.MySpringBoot4LabProject.repository;

import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    // ID로 책과 상세 정보 함께 조회
    @Query("SELECT b FROM Book b JOIN FETCH b.bookDetail WHERE b.id = :id")
    Optional<Book> findByIdWithBookDetail(@Param("id") Long id);

    // ISBN으로 책과 상세 정보 함께 조회
    @Query("SELECT b FROM Book b JOIN FETCH b.bookDetail WHERE b.isbn = :isbn")
    Optional<Book> findByIsbnWithBookDetail(@Param("isbn") String isbn);

    Optional<Book> findByIsbn(String isbn);
    //Optional<Book> findByAuthor(String author);
    boolean existsByIsbn(String isbn);
    List<Book> findByAuthor(String author);
    List<Book> findByTitle(String title);

    List<Book> findByAuthorContainingIgnoreCase(String author);
}
