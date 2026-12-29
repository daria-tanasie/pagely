package ro.pagely.books;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository books;
    private final AuthorRepository authors;

    public BookController(BookRepository books, AuthorRepository authors) {
        this.books = books;
        this.authors = authors;
    }

    public record BookRequest(String title, Integer pages, Integer firstPublishYear,
                              String coverUrl, List<String> authors) {}

    @GetMapping
    public List<Book> all() {
        return books.findAll();
    }

    @PostMapping
    @Transactional
    public Book create(@RequestBody BookRequest r) {
        if (r.title() == null || r.title().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "title is required");
        }
        Book book = new Book();
        book.title = r.title().trim();
        book.pages = r.pages();
        book.firstPublishYear = r.firstPublishYear();
        book.coverUrl = r.coverUrl();

        if (r.authors() != null) {
            for (String name : r.authors()) {
                if (name == null || name.isBlank()) continue;
                Author author = authors.findFirstByNameIgnoreCase(name.trim()).orElseGet(() -> {
                    Author a = new Author();
                    a.name = name.trim();
                    return authors.save(a);
                });
                book.authors.add(author);
            }
        }
        return books.save(book);
    }
}