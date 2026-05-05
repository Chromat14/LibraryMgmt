package com.example.library.repository;

import com.example.library.entity.BookTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookTransactionRepository extends JpaRepository<BookTransaction, Long> {
    boolean existsByCode(String code);
    Optional<BookTransaction> findByCode(String code);
    List<BookTransaction> findByActiveClosedTrueOrderByIdDesc();
    List<BookTransaction> findAllByOrderByIdDesc();
}
