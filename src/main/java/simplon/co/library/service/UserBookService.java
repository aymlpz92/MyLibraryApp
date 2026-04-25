package simplon.co.library.service;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import simplon.co.library.model.Book;
import simplon.co.library.model.UserBook;
import simplon.co.library.model.User;
import simplon.co.library.repository.BookRepository;
import simplon.co.library.repository.UserBookRepository;
import simplon.co.library.repository.UserRepository;

import java.util.Optional;
import java.util.UUID;

@Data
@Service
public class UserBookService {

    @Autowired
    private UserBookRepository userBookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    public Iterable<UserBook> getAllBooks(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("Aucun utilisateur trouvé"));
        return userBookRepository.findAll();
    }

    public Optional<UserBook> findBookById(UUID id) {
        return userBookRepository.findById(id);
    }

    public UserBook saveUserBook(UUID userId,UUID bookId, UserBook userbook) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("Aucun utilisateur trouvé"));
        userbook.setUser(user);
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Aucun livre trouvé"));
        userbook.setBook(book);
        return userBookRepository.save(userbook);
    }

    public void deleteLibrary(UUID id) {
        userBookRepository.deleteById(id);
    }


}
