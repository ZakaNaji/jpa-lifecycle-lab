package com.example.jpalab.repo.alt;

import com.example.jpalab.domain.altid.AuthorIdentity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorIdentityRepository extends JpaRepository<AuthorIdentity, Long> {}
