package ro.pagely.books;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.*;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    public UUID id;

    @Column(unique = true)
    public String openLibraryId;

    @Column(nullable = false)
    public String title;

    public Integer pages;
    public Integer firstPublishYear;
    public String coverUrl;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    public Instant createdAt = Instant.now();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "book_author",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id"))
    public Set<Author> authors = new HashSet<>();
}