package com.rakesh.reactive.controller;


import com.rakesh.reactive.entity.Book;
import com.rakesh.reactive.services.BookService;
import com.rakesh.reactive.services.impl.BookServicesImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    @Autowired
    private  BookServicesImpl bookServices;

    @PostMapping
    public Mono<ResponseEntity<Book>> createBook(@RequestBody Book book) {
        return bookServices.createBook(book)
                .map(ResponseEntity::ok);
    }

    @GetMapping
    public Flux<Book> findAllBooks() {
        return bookServices.getAllBook();
    }

    @GetMapping("/{bookId}")
    public Mono<Book> findBookById(@PathVariable("bookId") Long bookId){
        return bookServices.getBook(bookId);
    }

}
