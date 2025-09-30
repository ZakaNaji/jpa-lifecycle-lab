package com.example.jpalab;

import com.example.jpalab.domain.test.Genre;
import com.example.jpalab.domain.test.TestBook;
import com.example.jpalab.domain.test.TestBookId;
import com.example.jpalab.domain.test.TestBookRepository;
import com.example.jpalab.repo.AuthorRepository;
import com.example.jpalab.repo.BookRepository;
import com.example.jpalab.service.LabService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * Optional runner for manual experiments.
 * Enable one block at a time to observe logs.
 */
@Configuration
public class LabRunnerConfig {
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final TestBookRepository testBookRepository;
    @PersistenceContext
    private EntityManager em;

    public LabRunnerConfig(AuthorRepository authorRepository, BookRepository bookRepository, TestBookRepository testBookRepository, EntityManager em) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.testBookRepository = testBookRepository;
        this.em = em;
    }

    @Bean
    CommandLineRunner demo(LabService lab) {
        return args -> {
            Long id = exercice1(lab);

            //ex2(lab, id);

            //testBook();
            // --- EX-2 ---
            // var author = lab.loadAuthorLazy(id);
            // System.out.println("Returned author: " + author);
            // // Simulate outside-tx access:
            // System.out.println("Books size (may trigger LazyInitializationException here): " + author.getBooks().size());

            // --- EX-3 ---
            // lab.renameAuthor(id, "U.K. Le Guin");

            // --- EX-5 ---
            // lab.removeOneBook(id);
        };
    }

    public Long exercice1(LabService lab) {
        // --- EX-1 ---
        System.out.println("--- EX-1 ---");
        Long id = lab.createAuthorGraph_NoEagerLoads();

        //Test deleteing the author:
        //System.out.println("DELETE TEST");
        //lab.removeLastBookFromAuthor(id);
        return id;
    }

    public void ex2(LabService labService, Long id) {
        var author = labService.loadAuthorLazy(id);
        System.out.println("Returned author: " + author);
        // Simulate outside-tx access:
        System.out.println("Books size (may trigger LazyInitializationException here): " + author.getBooks().size());
    }

    public void testBook() {
        TestBookId bookId1 = new TestBookId(1L, "123456");
        TestBookId bookId2 = new TestBookId(2L, "123456");
        TestBook book1 = new TestBook(bookId1, "A song of ice and file", "GRRM");
        TestBook book2 = new TestBook(bookId2, "TLOTR", "GRRT");
        book1.setGenre(Genre.SCIFI);
        book2.setGenre(Genre.FANTASY);
        Set<TestBook> books = new HashSet<>();
        books.add(book1);
        books.add(book2);

        testBookRepository.saveAll(books);

    }
}
