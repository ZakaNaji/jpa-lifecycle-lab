package com.example.jpalab.domain.test;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TestBookRepository extends JpaRepository<TestBook, TestBookId> {
}