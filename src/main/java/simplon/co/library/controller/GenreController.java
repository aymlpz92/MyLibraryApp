package simplon.co.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import simplon.co.library.model.Genre;
import simplon.co.library.service.GenreService;

import java.util.Optional;

@RestController
@RequestMapping("/genre")
public class GenreController {

    @Autowired
    private GenreService genreService;

    @GetMapping
    public Iterable<Genre> getAllGenres() {
        return genreService.getAllGenres();
    }

    @GetMapping("/{label}")
    public Optional<Genre> getGenresByLabel(@PathVariable String label) {
        return genreService.getGenreByLabel(label);
    }

    @PostMapping
    public Genre createGenre(@RequestBody Genre genre) {
        return genreService.saveGenre(genre);
    }
}
