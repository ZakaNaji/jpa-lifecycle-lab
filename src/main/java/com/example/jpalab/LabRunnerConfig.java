package com.example.jpalab;

import com.example.jpalab.repo.AuthorRepository;
import com.example.jpalab.repo.BookRepository;
import com.example.jpalab.service.LabService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Optional runner for manual experiments.
 * Enable one block at a time to observe logs.
 */
@Configuration
public class LabRunnerConfig {
    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public LabRunnerConfig(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Bean
    CommandLineRunner demo(LabService lab) {
        return args -> {
            Long id = exercice1(lab);

            ex2(lab, id);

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
}
