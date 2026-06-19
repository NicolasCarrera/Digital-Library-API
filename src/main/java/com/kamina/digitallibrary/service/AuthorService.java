package com.kamina.digitallibrary.service;

import com.kamina.digitallibrary.dto.AuthorRequest;
import com.kamina.digitallibrary.dto.AuthorResponse;
import com.kamina.digitallibrary.entity.Author;
import com.kamina.digitallibrary.exception.NotFoundException;
import com.kamina.digitallibrary.repository.AuthorRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Transactional(readOnly = true)
    public List<AuthorResponse> findAll() {
        return authorRepository.findAll().stream().map(AuthorResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public AuthorResponse findById(Integer id) {
        return AuthorResponse.from(findEntity(id));
    }

    @Transactional
    public AuthorResponse create(AuthorRequest request) {
        Author author = new Author();
        author.setNombre(request.nombre());
        author.setFechaNacimiento(request.fechaNacimiento());
        return AuthorResponse.from(authorRepository.save(author));
    }

    @Transactional
    public AuthorResponse update(Integer id, AuthorRequest request) {
        Author author = findEntity(id);
        author.setNombre(request.nombre());
        author.setFechaNacimiento(request.fechaNacimiento());
        return AuthorResponse.from(author);
    }

    @Transactional
    public void delete(Integer id) {
        authorRepository.delete(findEntity(id));
    }

    @Transactional(readOnly = true)
    public Author findEntity(Integer id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author not found with id " + id));
    }
}
