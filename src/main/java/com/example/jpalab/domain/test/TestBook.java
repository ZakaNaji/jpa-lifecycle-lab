package com.example.jpalab.domain.test;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class TestBook {
    @EmbeddedId
    private TestBookId testBookId;
    private String title;
    private String authorName;
    @Enumerated(value = EnumType.STRING)
    private Genre genre;

    public TestBook() {
    }

    public TestBook(TestBookId testBookId, String title, String authorName) {
        this.testBookId = testBookId;
        this.title = title;
        this.authorName = authorName;
    }

    public TestBookId getTestBookId() {
        return testBookId;
    }

    public void setTestBookId(TestBookId testBookId) {
        this.testBookId = testBookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}
