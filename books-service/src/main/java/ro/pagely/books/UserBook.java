package ro.pagely.books;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "book_id"}))
public class UserBook {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    public UUID userId;

    @ManyToOne(optional = false)
    public Book book;

    @Enumerated(EnumType.STRING)
    public Status status;

    public Integer rating;

    @Column(columnDefinition = "text")
    public String review;

    public Instant updatedAt;
}