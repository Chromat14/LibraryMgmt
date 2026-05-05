package com.example.library.repository;

import com.example.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByMobileNumberAndIdNot(String mobileNumber, Long id);
}
