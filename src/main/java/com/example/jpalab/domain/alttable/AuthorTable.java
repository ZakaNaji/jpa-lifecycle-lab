package com.example.jpalab.domain.alttable;

import jakarta.persistence.*;

@Entity
public class AuthorTable {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "author_tbl_gen")
    @TableGenerator(
        name = "author_tbl_gen",
        table = "hibernate_sequences",
        pkColumnName = "sequence_name",
        valueColumnName = "next_val",
        pkColumnValue = "author_table",
        allocationSize = 20 // Exercise table allocation
    )
    private Long id;

    private String name;

    protected AuthorTable() {}
    public AuthorTable(String name) { this.name = name; }

    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
