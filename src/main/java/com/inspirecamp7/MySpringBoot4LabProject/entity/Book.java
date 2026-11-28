package com.inspirecamp7.MySpringBoot4LabProject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private int price;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false, updatable = false)
    @CreationTimestamp
    LocalDateTime createdAt = LocalDateTime.now();

    public Book(String title, String author, String isbn, int price,  LocalDateTime createdAt) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.createdAt = createdAt;
    }
}
