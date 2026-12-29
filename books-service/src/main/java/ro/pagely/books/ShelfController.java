package ro.pagely.books;

import java.time.Instant;
import java.util.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/me/books")
public class ShelfController {
    // TEMPORAR: se inlocuieste cu utilizatorul autentificat
    private static final UUID USER = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final UserBookRepository shelf;
    private final BookRepository books;

    public ShelfController(UserBookRepository shelf, BookRepository books) {
        this.shelf = shelf;
        this.books = books;
    }

    public record ShelfRequest(Status status, Integer rating, String review) {}

    @GetMapping
    public List<UserBook> list() {
        return shelf.findByUserId(USER);
    }

    @PutMapping("/{bookId}")
    public UserBook save(@PathVariable UUID bookId, @RequestBody ShelfRequest r) {
        if (r.status() == null || (r.rating() != null && (r.rating() < 1 || r.rating() > 5))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        Book book = books.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        UserBook u = shelf.findByUserIdAndBookId(USER, bookId).orElseGet(UserBook::new);
        u.userId = USER;
        u.book = book;
        u.status = r.status();
        u.rating = r.rating();
        u.review = r.review();
        u.updatedAt = Instant.now();
        return shelf.save(u);
    }

    @DeleteMapping("/{bookId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable UUID bookId) {
        shelf.findByUserIdAndBookId(USER, bookId).ifPresent(shelf::delete);
    }
}