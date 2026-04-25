package simplon.co.library.service;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import simplon.co.library.model.Book;
import simplon.co.library.model.Genre;
import simplon.co.library.repository.GenreRepository;

import java.util.Optional;
import java.util.UUID;

@Data
@Service
public class GenreService {

    @Autowired
    private GenreRepository genreRepository;

    public Optional<Genre> getGenreById(UUID id) {
        return genreRepository.findById(id);
    }

    public Iterable<Genre> getAllGenres() {
        return genreRepository.findAll();
    }

    public Optional<Genre> getGenreByLabel(String label) {
        return genreRepository.findGenreByLabel(label);
    }

    public Genre saveGenre(Genre genre) {
        return genreRepository.save(genre);
    }

    public void deleteGenre(UUID id) {
        genreRepository.deleteById(id);
    }
}
