package simplon.co.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import simplon.co.library.model.UserBook;
import simplon.co.library.service.UserBookService;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/userbook")
public class UserBookController {

    @Autowired
    private UserBookService userBookService;

    @GetMapping("/{id}")
    public Iterable<UserBook> getAllBooks(@PathVariable UUID id) {
        return userBookService.getAllBooks(id);
    }

    @GetMapping("/book/{id}")
    public Optional<UserBook> getBookById(@PathVariable UUID id) {
        return userBookService.findBookById(id);
    }

    @PostMapping("/{userId}/{bookId}")
    public UserBook createUserBook(@PathVariable UUID userId, @PathVariable UUID bookId,@RequestBody UserBook userbook) {
        return userBookService.saveUserBook(userId, bookId,  userbook);
    }


}
