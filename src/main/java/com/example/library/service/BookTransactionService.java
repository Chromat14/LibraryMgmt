package com.example.library.service;

import com.example.library.dto.RentBookForm;
import com.example.library.dto.ReturnBookForm;
import com.example.library.entity.Book;
import com.example.library.entity.BookTransaction;
import com.example.library.entity.Member;
import com.example.library.entity.RentType;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BookTransactionRepository;
import com.example.library.repository.MemberRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookTransactionService {
    private final BookTransactionRepository transactionRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    public BookTransactionService(BookTransactionRepository transactionRepository, BookRepository bookRepository, MemberRepository memberRepository) {
        this.transactionRepository = transactionRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
    }

    public List<BookTransaction> findAll() {
        return transactionRepository.findAllByOrderByIdDesc();
    }

    public List<BookTransaction> findActiveRents() {
        return transactionRepository.findByActiveClosedTrueOrderByIdDesc();
    }

    public BookTransaction findById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transaction not found"));
    }

    @Transactional
    public void rentBook(RentBookForm form) {
        if (transactionRepository.existsByCode(form.getCode())) {
            throw new IllegalArgumentException("Transaction code already exists");
        }

        Book book = bookRepository.findById(form.getBookId())
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
        Member member = memberRepository.findById(form.getMemberId())
                .orElseThrow(() -> new EntityNotFoundException("Member not found"));

        if (book.getStockCount() <= 0) {
            throw new IllegalArgumentException("Selected book is out of stock");
        }

        BookTransaction transaction = new BookTransaction();
        transaction.setBook(book);
        transaction.setMember(member);
        transaction.setCode(form.getCode());
        transaction.setFromDate(LocalDate.now());
        transaction.setToDate(LocalDate.now().plusDays(form.getNoOfDays()));
        transaction.setRentStatus(RentType.RENT);
        transaction.setStatus("RENTED");
        transaction.setActiveClosed(true);

        book.setStockCount(book.getStockCount() - 1);
        bookRepository.save(book);
        transactionRepository.save(transaction);
    }

    @Transactional
    public void returnBook(ReturnBookForm form) {
        BookTransaction transaction = transactionRepository.findByCode(form.getCode())
                .orElseThrow(() -> new EntityNotFoundException("Transaction code not found"));

        if (!Boolean.TRUE.equals(transaction.getActiveClosed())) {
            throw new IllegalArgumentException("This transaction is already closed");
        }

        transaction.setToDate(form.getDateOfReturn());
        transaction.setStatus(form.getStatus());
        transaction.setRentStatus(RentType.RETURN);
        transaction.setActiveClosed(false);

        Book book = transaction.getBook();
        book.setStockCount(book.getStockCount() + 1);
        bookRepository.save(book);
        transactionRepository.save(transaction);
    }
}