package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.repository.AuthorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<Author> findAll() {
        return authorRepository.findAll();
    }

    public Author findById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author not found"));
    }

    public Author save(Author author) {
        Long id = author.getId() == null ? -1L : author.getId();
        if (authorRepository.existsByEmailAndIdNot(author.getEmail(), id)) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (authorRepository.existsByMobileNumberAndIdNot(author.getMobileNumber(), id)) {
            throw new IllegalArgumentException("Mobile number already exists");
        }
        return authorRepository.save(author);
    }

    public void delete(Long id) {
        authorRepository.deleteById(id);
    }
}