package com.example.library.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "tbl_book_transaction")
public class BookTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "from_date")
    private LocalDate fromDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "to_date")
    private LocalDate toDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "rent_status", nullable = false, length = 20)
    private RentType rentStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(name = "active_closed")
    private Boolean activeClosed = true;

    @NotBlank(message = "Status is required")
    @Column(nullable = false, length = 30)
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public LocalDate getFromDate() { return fromDate; }
    public void setFromDate(LocalDate fromDate) { this.fromDate = fromDate; }
    public LocalDate getToDate() { return toDate; }
    public void setToDate(LocalDate toDate) { this.toDate = toDate; }
    public RentType getRentStatus() { return rentStatus; }
    public void setRentStatus(RentType rentStatus) { this.rentStatus = rentStatus; }
    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }
    public Boolean getActiveClosed() { return activeClosed; }
    public void setActiveClosed(Boolean activeClosed) { this.activeClosed = activeClosed; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
