package com.kamina.digitallibrary.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.kamina.digitallibrary.dto.AuthorRequest;
import com.kamina.digitallibrary.entity.Author;
import com.kamina.digitallibrary.exception.NotFoundException;
import com.kamina.digitallibrary.repository.AuthorRepository;
import java.time.LocalDate;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @Test
    void createSavesAuthor() {
        when(authorRepository.save(any(Author.class))).thenAnswer(invocation -> {
            Author author = invocation.getArgument(0);
            author.setId(1);
            return author;
        });

        var response = authorService.create(new AuthorRequest("Author", LocalDate.of(1980, 1, 1)));

        assertThat(response.id()).isEqualTo(1);
        assertThat(response.nombre()).isEqualTo("Author");
        assertThat(response.fechaNacimiento()).isEqualTo(LocalDate.of(1980, 1, 1));
    }

    @Test
    void updateChangesAuthor() {
        Author author = author(1);
        when(authorRepository.findById(1)).thenReturn(Optional.of(author));

        var response = authorService.update(1, new AuthorRequest("Updated", LocalDate.of(1990, 2, 2)));

        assertThat(response.nombre()).isEqualTo("Updated");
        assertThat(response.fechaNacimiento()).isEqualTo(LocalDate.of(1990, 2, 2));
    }

    @Test
    void findEntityThrowsNotFoundWhenMissing() {
        when(authorRepository.findById(99)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> authorService.findEntity(99))
                .isInstanceOf(NotFoundException.class)
                .hasMessage("Author not found with id 99");
    }

    @Test
    void deleteRemovesExistingAuthor() {
        Author author = author(1);
        when(authorRepository.findById(1)).thenReturn(Optional.of(author));

        authorService.delete(1);

        verify(authorRepository).delete(author);
    }

    private Author author(Integer id) {
        Author author = new Author();
        author.setId(id);
        author.setNombre("Author");
        return author;
    }
}
