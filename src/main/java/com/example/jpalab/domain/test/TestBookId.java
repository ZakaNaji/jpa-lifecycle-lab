package com.example.jpalab.domain.test;

import jakarta.persistence.Embeddable;

@Embeddable
public class TestBookId {

    private Long id;
    private String isbn;

    public TestBookId() {
    }

    public TestBookId(Long id, String isbn) {
        this.id = id;
        this.isbn = isbn;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
