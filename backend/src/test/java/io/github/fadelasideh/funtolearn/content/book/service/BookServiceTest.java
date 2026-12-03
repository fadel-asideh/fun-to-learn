package io.github.fadelasideh.funtolearn.content.book.service;

import io.github.fadelasideh.funtolearn.content.book.domain.Book;
import io.github.fadelasideh.funtolearn.content.book.domain.exception.BookNotFoundException;
import io.github.fadelasideh.funtolearn.content.book.domain.exception.DuplicateBookTitleException;
import io.github.fadelasideh.funtolearn.content.book.dto.BookResponse;
import io.github.fadelasideh.funtolearn.content.book.dto.CreateBookRequest;
import io.github.fadelasideh.funtolearn.content.book.dto.UpdateBookRequest;
import io.github.fadelasideh.funtolearn.content.book.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookService = new BookService(bookRepository);
    }

    // ---------- create ----------

    @Test
    void create_throwsDuplicate_whenTitleAlreadyExists() {
        // Arrange
        when(bookRepository.existsByTitle("Netzwerk B1")).thenReturn(true);
        CreateBookRequest request = new CreateBookRequest("Netzwerk B1", null);

        // Act + Assert
        assertThatThrownBy(() -> bookService.create(request))
                .isInstanceOf(DuplicateBookTitleException.class);
        verify(bookRepository, never()).save(any());
    }

    @Test
    void create_savesAndReturnsBook_whenTitleIsFree() {
        // Arrange
        CreateBookRequest request = new CreateBookRequest("Netzwerk B1", "Kursbuch");
        when(bookRepository.existsByTitle("Netzwerk B1")).thenReturn(false);
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        BookResponse response = bookService.create(request);

        // Assert
        assertThat(response.title()).isEqualTo("Netzwerk B1");
        assertThat(response.description()).isEqualTo("Kursbuch");
        verify(bookRepository).save(any(Book.class));
    }

    // ---------- find ----------

    @Test
    void findById_returnsBook_whenBookExists() {
        // Arrange
        UUID id = UUID.randomUUID();
        when(bookRepository.findById(id)).thenReturn(Optional.of(new Book("Netzwerk B1", "Kursbuch")));

        // Act
        BookResponse response = bookService.findById(id);

        // Assert
        assertThat(response.title()).isEqualTo("Netzwerk B1");
        assertThat(response.description()).isEqualTo("Kursbuch");
    }

    @Test
    void findById_throwsNotFound_whenBookDoesNotExist() {
        // Arrange
        UUID id = UUID.randomUUID();
        when(bookRepository.findById(id)).thenReturn(Optional.empty());

        // Act + Assert
        assertThatThrownBy(() -> bookService.findById(id))
                .isInstanceOf(BookNotFoundException.class)
                .hasMessageContaining(id.toString());
    }

    @Test
    void findAll_mapsAllBooks() {
        // Arrange
        when(bookRepository.findAll()).thenReturn(List.of(
                new Book("Netzwerk B1", null),
                new Book("Menschen B2", null)));

        // Act
        List<BookResponse> responses = bookService.findAll();

        // Assert
        assertThat(responses)
                .extracting(BookResponse::title)
                .containsExactly("Netzwerk B1", "Menschen B2");
    }

    // ---------- update ----------

    @Test
    void update_allowsKeepingOwnTitle() {
        // Arrange: the book keeps its title, only the description changes
        UUID id = UUID.randomUUID();
        Book book = new Book("Netzwerk B1", "old");
        when(bookRepository.findById(id)).thenReturn(Optional.of(book));
        when(bookRepository.existsByTitleAndIdNot("Netzwerk B1", id)).thenReturn(false);

        // Act
        BookResponse response = bookService.update(id, new UpdateBookRequest("Netzwerk B1", "new"));

        // Assert
        assertThat(response.title()).isEqualTo("Netzwerk B1");
        assertThat(response.description()).isEqualTo("new");
        verify(bookRepository).flush();
    }

    @Test
    void update_throwsDuplicate_whenAnotherBookHasTitle() {
        // Arrange
        UUID id = UUID.randomUUID();
        Book book = new Book("Netzwerk B1", "old");
        when(bookRepository.findById(id)).thenReturn(Optional.of(book));
        when(bookRepository.existsByTitleAndIdNot("Menschen B2", id)).thenReturn(true);

        // Act + Assert
        assertThatThrownBy(() -> bookService.update(id, new UpdateBookRequest("Menschen B2", "new")))
                .isInstanceOf(DuplicateBookTitleException.class);

        // the managed entity must stay untouched, otherwise dirty checking could write it
        assertThat(book.getTitle()).isEqualTo("Netzwerk B1");
        assertThat(book.getDescription()).isEqualTo("old");
        verify(bookRepository, never()).flush();
    }

    @Test
    void update_throwsNotFound_whenBookDoesNotExist() {
        // Arrange
        UUID id = UUID.randomUUID();
        when(bookRepository.findById(id)).thenReturn(Optional.empty());

        // Act + Assert
        assertThatThrownBy(() -> bookService.update(id, new UpdateBookRequest("Netzwerk B1", null)))
                .isInstanceOf(BookNotFoundException.class);
        verify(bookRepository, never()).existsByTitleAndIdNot(any(), any());
    }

    // ---------- delete ----------

    @Test
    void delete_deletesBook_whenBookExists() {
        // Arrange
        UUID id = UUID.randomUUID();
        Book book = new Book("Netzwerk B1", null);
        when(bookRepository.findById(id)).thenReturn(Optional.of(book));

        // Act
        bookService.delete(id);

        // Assert
        verify(bookRepository).delete(book);
    }

    @Test
    void delete_throwsNotFound_whenBookDoesNotExist() {
        // Arrange
        UUID id = UUID.randomUUID();
        when(bookRepository.findById(id)).thenReturn(Optional.empty());

        // Act + Assert
        assertThatThrownBy(() -> bookService.delete(id))
                .isInstanceOf(BookNotFoundException.class);
        verify(bookRepository, never()).delete(any());
    }
}
