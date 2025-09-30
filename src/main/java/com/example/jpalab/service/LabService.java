package com.example.jpalab.service;

import com.example.jpalab.domain.*;
import com.example.jpalab.repo.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LabService {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final ChapterRepository chapterRepository;

    @PersistenceContext
    private EntityManager em;

    public LabService(AuthorRepository authorRepository, BookRepository bookRepository, ChapterRepository chapterRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.chapterRepository = chapterRepository;
    }

    /**
     * EX-1: Persist graph with different cascade strategies
     * - Create an Author with 2 Books; each Book with 2 Chapters.
     * - TODO[CASCADE-1]: Decide where to call save/persist so that only one save is necessary.
     * - Observe SQL and explain why.
     */
    @Transactional
    public Long createAuthorGraph_NoEagerLoads() {
        Author a = new Author("Le Guin");
        Book b1 = new Book("A Wizard of Earthsea");
        Book b2 = new Book("The Tombs of Atuan");
        Chapter c11 = new Chapter("Ch1");
        Chapter c12 = new Chapter("Ch2");
        Chapter c21 = new Chapter("Ch1");
        Chapter c22 = new Chapter("Ch2");

        // build the associations
        a.addBook(b1);
        a.addBook(b2);
        b1.addChapter(c11);
        b1.addChapter(c12);
        b2.addChapter(c21);
        b2.addChapter(c22);

        // TODO[CASCADE-1]: Replace with minimal set of repository calls you think is correct
        authorRepository.save(a);

        // Force flush to see SQL now
        em.flush();

        return a.getId();
    }

    @Transactional
    public void removeLastBookFromAuthor(Long authorId) {
        Optional<Author> optionalAuthor = authorRepository.findById(authorId);
        if (optionalAuthor.isPresent()) {
            Author author = optionalAuthor.get();
            List<Book> books = author.getBooks();
            var lastBook = books.get(books.size()-1);
            author.removeBook(lastBook);
            authorRepository.save(author);
        }
    }

    /**
     * EX-2: LazyInitializationException scenario
     * - Fetch an Author by id using authorRepository.findById(id).
     * - Return it WITHOUT touching books.
     * - Access books.size() outside of @Transactional and demonstrate the exception.
     * - Then: fix it using fetch-join (Q-1) or DTO projection.
     */
    @Transactional(readOnly = true)
    public Author loadAuthorLazy(Long id) {
        // TODO[LAZY-1]: Use repository method that triggers lazy later
        return authorRepository.loadAuthorDeep(id).orElseThrow();
    }

    /**
     * EX-3: Dirty checking & flush boundaries
     * - Load an Author (managed), change its name.
     * - TODO[FLUSH-1]: Show when UPDATE is issued (before commit? before a following query? only on commit?).
     *   Use em.flush(), or issue a count query to trigger flush with FlushMode.AUTO.
     */
    @Transactional
    public void renameAuthor(Long id, String newName) {
        Author a = authorRepository.findById(id).orElseThrow();
        a.setName(newName);
        // TODO[FLUSH-1]: Uncomment one of the following and observe SQL
        em.flush();
        System.out.println("accessing the count will forcea flush, in order to get new updated data ");
        long n = authorRepository.count(); // triggers flush in AUTO
    }

    /**
     * EX-4: Merge vs Persist with detached entity
     * - Load an Author in one transaction, return it (detached).
     * - In another transaction, modify fields and try persist() vs merge().
     * - TODO[MERGE-1]: Implement the merge flow correctly.
     */
    @Transactional
    public Author getDetachedAuthor(Long id) {
        return authorRepository.findById(id).orElseThrow();
    }

    @Transactional
    public Author reattachWithMerge(Author detached, String newName) {
        // TODO[MERGE-1]: Use em.merge(detached) correctly; set newName on the MANAGED instance.
        //em.persist(detached); => causes an error
        Author managed = em.merge(detached);
        managed.setName(newName);
        return managed;
    }

    /**
     * EX-5: Orphan removal vs FK nulling
     * - Configure orphanRemoval and cascade on Author->Book and Book->Chapter (exercise in entities).
     * - Remove a book from author, flush, and observe: DELETE vs foreign key nulling.
     */
    @Transactional
    public void removeOneBook(Long authorId) {
        Author a = authorRepository.findById(authorId).orElseThrow();
        List<Book> bs = a.getBooks();
        if (!bs.isEmpty()) {
            Book victim = bs.get(0);
            a.removeBook(victim);
            // TODO[ORPHAN-1]: After configuring orphanRemoval, observe DELETE statements on Book/Chapter
            // em.flush();
        }
    }
}
