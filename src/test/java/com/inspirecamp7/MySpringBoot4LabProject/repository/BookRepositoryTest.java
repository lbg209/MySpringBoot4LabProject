package com.inspirecamp7.MySpringBoot4LabProject.repository;

import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


@SpringBootTest
@Transactional
class BookRepositoryTest {

    @Autowired
    BookRepository bookRepository;

    @Test
    void testCreateBook() {
        Book book1 = new Book("스프링 부트 입문", "홍길동", "9788956746425", 30000, LocalDateTime.of(2025, 5, 7, 0, 0));
        Book book2 = new Book("JPA 프로그래밍", "박둘리", "9788956746432", 35000, LocalDateTime.of(2025, 4, 30, 0, 0));

        Book saveBook1 = bookRepository.save(book1);
        Book saveBook2 = bookRepository.save(book2);

        assertThat(saveBook1).isNotNull();
        assertThat(saveBook1.getAuthor()).isEqualTo("홍길동");
        assertThat(saveBook1.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(saveBook2).isNotNull();
        assertThat(saveBook2.getAuthor()).isEqualTo("박둘리");
        assertThat(saveBook2.getTitle()).isEqualTo("JPA 프로그래밍");
    }
    @Test
    void testFindByIsbn() {
        Book book = new Book("스프링 부트 입문", "홍길동", "9788956746425", 30000,LocalDateTime.of(2025, 5, 7, 0, 0));

        bookRepository.save(book);

        Optional<Book> saveBook1 = bookRepository.findByIsbn("9788956746425");

        assertThat(saveBook1).isPresent();
        assertThat(saveBook1.get().getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(saveBook1.get().getAuthor()).isEqualTo("홍길동");
    }
/*    @Test
    void testFindByAuthor() {

        Book book = new Book("JPA 프로그래밍", "박둘리", "9788956746432", 35000, LocalDateTime.of(2025, 4, 30, 0, 0));

        bookRepository.save(book);

        Optional<Book> findBook = bookRepository.findByAuthor("박둘리");

        if (findBook.isPresent()) {
            assertThat(findBook.get().getTitle()).isEqualTo("JPA 프로그래밍");
            assertThat(findBook.get().getIsbn()).isEqualTo("9788956746432");
        }
    }*/
    @Test
    void testUpdateBook() {
        Book book = new Book("스프링 부트 입문", "홍길동", "9788956746425", 30000, LocalDateTime.of(2025, 5, 7, 0, 0));

        Book savedBook = bookRepository.save(book);

        savedBook.setTitle("스프링 부트 완벽 가이드");
        savedBook.setPrice(40000);

        Book updatedBook = bookRepository.save(savedBook);

        assertThat(updatedBook.getTitle()).isEqualTo("스프링 부트 완벽 가이드");
        assertThat(updatedBook.getPrice()).isEqualTo(40000);
    }
    @Test
    void testDeleteBook() {
        Book book = new Book("JPA 프로그래밍", "박둘리", "9788956746432", 35000, LocalDateTime.of(2025, 4, 30, 0, 0));

        Book savedBook = bookRepository.save(book);
        Long bookId = savedBook.getId();

        bookRepository.deleteById(bookId);

        Optional<Book> findBook = bookRepository.findById(bookId);

        assertThat(findBook).isEmpty();
    }
}