package com.example.jpalab.domain;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) // Let Hibernate pick based on dialect
    private Long id;

    private String name;

    // TODO[REL-1]: Decide cascade/orphanRemoval strategy you want to exercise
    @OneToMany(mappedBy = "author",
            fetch = FetchType.LAZY,
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE},
            orphanRemoval = true)
    @OrderColumn(name = "books_order")
    private List<Book> books = new ArrayList<>();

    protected Author() {}
    public Author(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Book> getBooks() { return books; }

    // Utility methods
    public void addBook(Book b) {
        books.add(b);
        b.setAuthor(this);
    }
    public void removeBook(Book b) {
        books.remove(b);
        b.setAuthor(null);
    }

    @Override public String toString() {
        return "Author{id=" + id + ", name='" + name + "'}";
    }
}
