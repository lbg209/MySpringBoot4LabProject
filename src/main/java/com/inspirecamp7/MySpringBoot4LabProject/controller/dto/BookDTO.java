package com.inspirecamp7.MySpringBoot4LabProject.controller.dto;

import com.inspirecamp7.MySpringBoot4LabProject.entity.Book;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookDTO {

    // 도서 생성 DTO
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Request {

        @NotBlank(message = "title is required")
        @Size(min = 1, max = 100, message = "제목은 1~100자여야 합니다")
        private String title;

        @NotBlank(message = "author is required")
        @Size(min = 1, max = 50, message = "저자는 1~50자여야 합니다")
        private String author;

        @NotBlank(message = "ISBN is required")
        @Pattern(regexp = "^(?=(?:\\D*\\d){10}(?:(?:\\D*\\d){3})?$)[\\d-]+$",
                message = "ISBN must be valid (10 or 13 digits, with or without hyphens)")
        private String isbn;

        @Min(value = 0, message = "가격은 0원 이상이어야 합니다")
        private int price;

        private LocalDate publishDate;

        @Valid
        @NotNull(message = "도서 상세 정보는 필수입니다")
        private BookDetailDTO detailRequest;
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

        @NotBlank(message = "ISBN is required")
        @Pattern(regexp = "^(?=(?:\\D*\\d){10}(?:(?:\\D*\\d){3})?$)[\\d-]+$",
                message = "ISBN must be valid (10 or 13 digits, with or without hyphens)")
        private String isbn;

        @Past(message = "Publish date must be in the past")
        private LocalDate publishDate;

        @Valid
        private BookDetailDTO detailRequest;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookDetailDTO {
        private String description;
        private String language;
        private Integer pageCount;
        private String publisher;
        private String coverImageUrl;
        private String edition;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookPatchRequest {

        private String title;

        private String author;

        private Integer price;

        private String isbn;

        @Valid
        private BookDetailPatchRequest detailRequest;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookDetailPatchRequest {

        private String description;

        private String language;

        private Integer pageCount;

        private String publisher;

        private String coverImageUrl;

        private String edition;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {

        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate createdAt;
        private BookDetailResponse detail;

        public static Response fromEntity(Book book) {
            BookDetailResponse detailResponse = book.getBookDetail() != null
                    ? BookDetailResponse.builder()
                    .id(book.getBookDetail().getId())
                    .description(book.getBookDetail().getDescription())
                    .language(book.getBookDetail().getLanguage())
                    .pageCount(book.getBookDetail().getPageCount())
                    .publisher(book.getBookDetail().getPublisher())
                    .coverImageUrl(book.getBookDetail().getCoverImageUrl())
                    .edition(book.getBookDetail().getEdition())
                    .build()
                    : null;

            return Response.builder()
                    .id(book.getId())
                    .title(book.getTitle())
                    .author(book.getAuthor())
                    .isbn(book.getIsbn())
                    .price(book.getPrice())
                    .createdAt(LocalDate.from(book.getCreatedAt()))
                    .detail(detailResponse)
                    .build();
        }

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        @Builder
        public static class BookDetailResponse {
            private Long id;
            private String description;
            private String language;
            private Integer pageCount;
            private String publisher;
            private String coverImageUrl;
            private String edition;
        }
    }
}
