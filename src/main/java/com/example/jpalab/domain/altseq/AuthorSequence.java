package com.example.jpalab.domain.altseq;

import jakarta.persistence.*;

@Entity
public class AuthorSequence {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "author_seq_gen")
    @SequenceGenerator(name = "author_seq_gen", sequenceName = "author_seq", allocationSize = 50) // Exercise allocation
    private Long id;

    private String name;

    protected AuthorSequence() {}
    public AuthorSequence(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
