package simplon.co.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import simplon.co.library.model.Book;
import simplon.co.library.service.BookService;
import simplon.co.library.service.GenreService;
import simplon.co.library.service.UserBookService;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private GenreService genreService;

    @Autowired
    private UserBookService userBookService;

    @GetMapping
    public Iterable<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Optional<Book> getBookById(@PathVariable UUID id) {
        return bookService.getBookById(id);
    }

    @GetMapping("/author/{id}")
    public Iterable<Book> getBookByAuthorId(@PathVariable UUID id) {
        return bookService.getBookByAuthorId(id);
    }

    @GetMapping("/author/{name}")
    public Iterable<Book> getBookByAuthorName(@PathVariable String name) {
        return bookService.getBookByAuthorName(name);
    }

    @GetMapping("/genre/{label}")
    public Iterable<Book> getBookByLabel(@PathVariable String label) {
        return bookService.getBookByGenre(label);
    }

    @PostMapping("/{id}")
    public Book createBook(@PathVariable UUID id, @RequestBody Book book) {
        return bookService.saveBook(id, book);
    }

    @DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable UUID id) {
        bookService.deleteBook(id);
    }
}
