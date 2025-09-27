package com.example.jpalab.domain;

import jakarta.persistence.*;

@Entity
public class Chapter {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    private Book book;

    protected Chapter() {}
    public Chapter(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }

    @Override public String toString() {
        return "Chapter{id=" + id + ", name='" + name + "'}";
    }
}
