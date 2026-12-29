package ro.pagely.books;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserBookRepository extends JpaRepository<UserBook, UUID> {
    List<UserBook> findByUserId(UUID userId);
    Optional<UserBook> findByUserIdAndBookId(UUID userId, UUID bookId);
}