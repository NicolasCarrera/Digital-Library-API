package com.kamina.digitallibrary.repository;

import com.kamina.digitallibrary.entity.Book;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookRepository extends JpaRepository<Book, Integer> {

    @Override
    @EntityGraph(attributePaths = {"autor", "usuarioPrestado"})
    List<Book> findAll();

    @Override
    @EntityGraph(attributePaths = {"autor", "usuarioPrestado"})
    Optional<Book> findById(Integer id);

    @EntityGraph(attributePaths = {"autor", "usuarioPrestado"})
    @Query("""
            select book from Book book
            join book.autor author
            where (:title is null or lower(book.titulo) like lower(concat('%', :title, '%')))
              and (:author is null or lower(author.nombre) like lower(concat('%', :author, '%')))
              and (:year is null or book.anioPublicacion = :year)
            """)
    List<Book> search(@Param("title") String title, @Param("author") String author, @Param("year") Integer year);
}
