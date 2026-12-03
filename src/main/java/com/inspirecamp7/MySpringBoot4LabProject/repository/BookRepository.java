package com.inspirecamp7.MySpringBoot4LabProject.repository;

import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);
    //Optional<Book> findByAuthor(String author);
    boolean existsByIsbn(String isbn);
    List<Book> findByAuthor(String author);

}
