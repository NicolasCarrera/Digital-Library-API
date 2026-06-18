package com.kamina.digitallibrary.repository;

import com.kamina.digitallibrary.entity.Book;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {

    @Override
    @EntityGraph(attributePaths = {"autor", "usuarioPrestado"})
    List<Book> findAll();

    @Override
    @EntityGraph(attributePaths = {"autor", "usuarioPrestado"})
    Optional<Book> findById(Integer id);
}
