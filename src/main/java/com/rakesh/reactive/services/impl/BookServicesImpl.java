package com.rakesh.reactive.services.impl;

import com.rakesh.reactive.dto.BookDto;
import com.rakesh.reactive.entity.Book;
import com.rakesh.reactive.repository.BookRepository;
import com.rakesh.reactive.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BookServicesImpl implements BookService {

    private final BookRepository bookRepository;

    @Override
    public Mono<Book> createBook(Book book) {

        return bookRepository.save(book);
    }

    @Override
    public Flux<Book> getAllBook() {
        return bookRepository.findAll();
    }

    @Override
    public Mono<Book> getBook(Long bookId) {
        return bookRepository.findById(bookId);
    }

    @Override
    public Mono<Book> updateBook(Book book, Long bookId) {
        Mono<Book> oldBook = bookRepository.findById(bookId);

        return oldBook.flatMap(book1 -> {
            book1.setBookId(bookId);
            book1.setName(book.getName());
            book1.setDescription(book.getDescription());
            book1.setPublisher(book.getPublisher());
            book1.setAuthor(book.getAuthor());
            return bookRepository.save(book1);
        });
    }

    @Override
    public Mono<Void> deleteBook(Long bookId) {
        return bookRepository.deleteById(bookId);
    }

    @Override
    public Flux<Book> searchBook(String query) {
        return null;
    }
}
