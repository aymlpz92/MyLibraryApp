package simplon.co.library.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.Set;
import java.util.UUID;


@Data
@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 100, nullable = false)
    private String title;

    @Temporal(TemporalType.DATE)
    private Date published_at;

    @ManyToOne
    @JoinColumn(name = "author_id", referencedColumnName = "id")
    private Author author;

    @JsonIgnore
    @OneToMany(mappedBy = "book")
    private Set<UserBook> userBooks;

    @JsonIgnore
    @ManyToMany
    private Set<Genre> genres;
}
