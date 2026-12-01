package io.github.fadelasideh.funtolearn.content.book.repository;

import io.github.fadelasideh.funtolearn.content.book.domain.Book;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, UUID> {

    boolean existsByTitle(String title);

    boolean existsByTitleAndIdNot(String title, UUID id);
}
