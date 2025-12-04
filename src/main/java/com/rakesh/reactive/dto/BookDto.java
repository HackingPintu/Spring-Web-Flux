package com.rakesh.reactive.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class BookDto {

    private String name;

    private String description;

    private String publisher;

    private String author;

}
