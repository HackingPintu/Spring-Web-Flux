package com.rakesh.reactive.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table("book_details")
public class Book {

    @Id
    private Long bookId;  // No @GeneratedValue for R2DBC; use database auto-increment

    private String name;
    private String description;
    private String publisher;
    private String author;
}
