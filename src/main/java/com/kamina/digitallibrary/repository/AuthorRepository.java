package com.kamina.digitallibrary.repository;

import com.kamina.digitallibrary.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Integer> {
}
