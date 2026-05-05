package com.example.library.dto;

import com.example.library.entity.Book;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookForm {
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Pages are required")
    @Min(1)
    private Integer noOfPages;

    @NotBlank(message = "ISBN is required")
    private String isbn;

    @DecimalMin("0.0")
    @DecimalMax("5.0")
    private Double rating;

    @NotNull(message = "Stock is required")
    @Min(0)
    private Integer stockCount;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishedDate;

    private String photo;

    @NotNull(message = "Category is required")
    private Long categoryId;

    @NotEmpty(message = "Please select at least one author")
    private List<Long> authorIds = new ArrayList<>();

    public static BookForm fromEntity(Book book) {
        BookForm form = new BookForm();
        form.setId(book.getId());
        form.setName(book.getName());
        form.setNoOfPages(book.getNoOfPages());
        form.setIsbn(book.getIsbn());
        form.setRating(book.getRating());
        form.setStockCount(book.getStockCount());
        form.setPublishedDate(book.getPublishedDate());
        form.setPhoto(book.getPhoto());
        form.setCategoryId(book.getCategory().getId());
        form.setAuthorIds(book.getAuthors().stream().map(a -> a.getId()).toList());
        return form;
    }

    public Book toEntity() {
        Book book = new Book();
        book.setId(this.id);
        book.setName(this.name);
        book.setNoOfPages(this.noOfPages);
        book.setIsbn(this.isbn);
        book.setRating(this.rating);
        book.setStockCount(this.stockCount);
        book.setPublishedDate(this.publishedDate);
        book.setPhoto(this.photo);
        return book;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getNoOfPages() { return noOfPages; }
    public void setNoOfPages(Integer noOfPages) { this.noOfPages = noOfPages; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public Integer getStockCount() { return stockCount; }
    public void setStockCount(Integer stockCount) { this.stockCount = stockCount; }
    public LocalDate getPublishedDate() { return publishedDate; }
    public void setPublishedDate(LocalDate publishedDate) { this.publishedDate = publishedDate; }
    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public List<Long> getAuthorIds() { return authorIds; }
    public void setAuthorIds(List<Long> authorIds) { this.authorIds = authorIds; }
}
