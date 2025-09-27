package com.example.jpalab.domain;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    private Author author;

    @OneToMany(mappedBy = "book", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    @OrderColumn(name = "chapters_order")
    private List<Chapter> chapters = new ArrayList<>();

    protected Book() {}
    public Book(String title) { this.title = title; }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
    public List<Chapter> getChapters() { return chapters; }

    public void addChapter(Chapter c) {
        chapters.add(c);
        c.setBook(this);
    }
    public void removeChapter(Chapter c) {
        chapters.remove(c);
        c.setBook(null);
    }

    @Override public String toString() {
        return "Book{id=" + id + ", title='" + title + "'}";
    }
}
