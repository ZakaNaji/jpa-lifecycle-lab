package com.example.jpalab.domain.altid;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class AuthorIdentity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    protected AuthorIdentity() {}
    public AuthorIdentity(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
