package com.inspirecamp7.MySpringBoot4LabProject.controller.dto;

import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

public class BookDTO {

    // 도서 생성 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {

        @NotBlank(message = "title is required")
        @Size(min = 1, max = 100, message = "제목은 1~100자여야 합니다")
        private String title;

        @NotBlank(message = "author is required")
        @Size(min = 1, max = 50, message = "저자는 1~50자여야 합니다")
        private String author;

        @NotBlank(message = "ISBN is required")
        private String isbn;

        @Min(value = 0, message = "가격은 0원 이상이어야 합니다")
        private int price;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {

        private String title;

        private String author;

        @Min(value = 0, message = "가격은 0원 이상이어야 합니다")
        private Integer price;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookResponse {

        private Long id;
        private String title;
        private String author;
        private String isbn;
        private int price;
        private LocalDateTime createdAt;

        public static BookResponse fromEntity(Book book) {
            return BookResponse.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .createdAt(book.getCreatedAt())
                    .build();
        }
    }
}
