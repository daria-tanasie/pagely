package ro.pagely.books;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.web.bind.annotation.*;

@RestController
public class StatsController {
    // TEMPORAR: acelasi utilizator ca in ShelfController
    private static final UUID USER = UUID.fromString("00000000-0000-0000-0000-000000000001");

    private final UserBookRepository shelf;

    public StatsController(UserBookRepository shelf) {
        this.shelf = shelf;
    }

    public record Stats(Map<Status, Long> byStatus, int pagesRead, Double averageRating) {}

    @GetMapping("/api/me/stats")
    public Stats stats() {
        List<UserBook> all = shelf.findByUserId(USER);

        Map<Status, Long> byStatus = all.stream()
                .collect(Collectors.groupingBy(u -> u.status, Collectors.counting()));

        int pagesRead = all.stream()
                .filter(u -> u.status == Status.READ && u.book.pages != null)
                .mapToInt(u -> u.book.pages)
                .sum();

        OptionalDouble avg = all.stream()
                .filter(u -> u.rating != null)
                .mapToInt(u -> u.rating)
                .average();

        return new Stats(byStatus, pagesRead, avg.isPresent() ? avg.getAsDouble() : null);
    }
}