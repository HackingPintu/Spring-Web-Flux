package com.rakesh.reactive.services;

import com.rakesh.reactive.dto.BookDto;
import com.rakesh.reactive.entity.Book;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BookService {

    public Mono<Book> createBook(Book book);

    public Flux<Book> getAllBook();

    public Mono<Book> getBook(Long bookId);

    public Mono<Book> updateBook(Book book, Long bookId);

    public Mono<Void> deleteBook(Long bookId);

    public Flux<Book> searchBook(String query);


}
