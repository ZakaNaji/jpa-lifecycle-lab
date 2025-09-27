package com.example.jpalab.repo;

import com.example.jpalab.domain.Author;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    // TODO[Q-1]: Implement a fetch-join query to load author + books in one roundtrip (avoid N+1)
    @Query("select a from Author a where a.id = :id")
    Optional<Author> loadAuthor(@Param("id") Long id);

    // TODO[Q-2]: Variant to load author + books + chapters in one query (hint: distinct + double fetch join)
    @Query("select a from Author a where a.id = :id")
    Optional<Author> loadAuthorDeep(@Param("id") Long id);

    @Transactional
    void removeAuthorsById(Long id);
}
