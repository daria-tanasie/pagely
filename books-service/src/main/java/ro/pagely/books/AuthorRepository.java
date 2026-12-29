package ro.pagely.books;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, UUID> {
    Optional<Author> findFirstByNameIgnoreCase(String name);
}