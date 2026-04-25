package simplon.co.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import simplon.co.library.model.Book;
import simplon.co.library.model.Genre;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID> {

    public Optional<Book> getBookByTitle(String title);

}
