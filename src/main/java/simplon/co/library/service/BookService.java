package simplon.co.library.service;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import simplon.co.library.model.Author;
import simplon.co.library.model.Book;
import simplon.co.library.model.Genre;
import simplon.co.library.repository.AuthorRepository;
import simplon.co.library.repository.BookRepository;
import simplon.co.library.repository.GenreRepository;
import simplon.co.library.repository.UserBookRepository;

import java.util.Optional;
import java.util.UUID;

@Data
@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private UserBookRepository userBookRepository;

    @Autowired
    private GenreRepository genreRepository;

    public Iterable<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(UUID id) {
        return bookRepository.findById(id);
    }

    public Optional<Book> getBookByTitle(String title) {
        return bookRepository.getBookByTitle(title);
    }

    public Iterable<Book> getBookByAuthorId(UUID id) {
        Author author = authorRepository.findById(id).orElseThrow(() -> new RuntimeException("Aucun auteur trouvé"));
        return author.getBooks();
    }

    public Iterable<Book> getBookByAuthorName(String name) {
        Author author = authorRepository.findByName(name).orElseThrow(() -> new RuntimeException("Aucun auteur trouvé"));
        return author.getBooks();
    }

    public Iterable<Book> getBookByGenre(String label) {
        Genre genre = genreRepository.findGenreByLabel(label).orElseThrow(() -> new RuntimeException("Genre non trouvé"));
        return genre.getBooks();
    }


    public Book saveBook(UUID id, Book book) {
        Author author = authorRepository.findById(id).orElseThrow(() -> new RuntimeException("Aucun auteur trouvé"));
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    public void deleteBook(UUID id) {
        bookRepository.deleteById(id);
    }
}
