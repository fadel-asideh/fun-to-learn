package io.github.fadelasideh.funtolearn.content.book.service;

import io.github.fadelasideh.funtolearn.content.book.domain.Book;
import io.github.fadelasideh.funtolearn.content.book.domain.exception.BookNotFoundException;
import io.github.fadelasideh.funtolearn.content.book.domain.exception.DuplicateBookTitleException;
import io.github.fadelasideh.funtolearn.content.book.dto.BookResponse;
import io.github.fadelasideh.funtolearn.content.book.dto.CreateBookRequest;
import io.github.fadelasideh.funtolearn.content.book.dto.UpdateBookRequest;
import io.github.fadelasideh.funtolearn.content.book.repository.BookRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    public BookResponse create(CreateBookRequest request) {
        if (bookRepository.existsByTitle(request.title())) {
            throw new DuplicateBookTitleException(request.title());
        }
        Book book = new Book(request.title(), request.description());
        return BookResponse.from(bookRepository.save(book));
    }

    @Transactional(readOnly = true)
    public BookResponse findById(UUID id) {
        return BookResponse.from(getBook(id));
    }

    @Transactional(readOnly = true)
    public List<BookResponse> findAll() {
        return bookRepository.findAll().stream()
                .map(BookResponse::from)
                .toList();
    }

    @Transactional
    public BookResponse update(UUID id, UpdateBookRequest request) {
        Book book = getBook(id);
        if (bookRepository.existsByTitleAndIdNot(request.title(), id)) {
            throw new DuplicateBookTitleException(request.title());
        }
        book.setTitle(request.title());
        book.setDescription(request.description());
        // No save() needed: the entity is managed, Hibernate writes the UPDATE at commit.
        // flush() makes @UpdateTimestamp run now, so the response has the new updatedAt.
        bookRepository.flush();
        return BookResponse.from(book);
    }

    @Transactional
    public void delete(UUID id) {
        bookRepository.delete(getBook(id));
    }

    private Book getBook(UUID id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }
}
