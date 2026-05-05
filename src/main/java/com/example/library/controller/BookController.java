package com.example.library.controller;

import com.example.library.dto.BookForm;
import com.example.library.service.AuthorService;
import com.example.library.service.BookService;
import com.example.library.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    private final CategoryService categoryService;
    private final AuthorService authorService;

    public BookController(BookService bookService, CategoryService categoryService, AuthorService authorService) {
        this.bookService = bookService;
        this.categoryService = categoryService;
        this.authorService = authorService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("activeMenu", "books");
        return "books/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        prepareForm(model, new BookForm(), "Create Book");
        return "books/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        prepareForm(model, BookForm.fromEntity(bookService.findById(id)), "Edit Book");
        return "books/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("bookForm") BookForm bookForm,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, bookForm, bookForm.getId() == null ? "Create Book" : "Edit Book");
            return "books/form";
        }
        try {
            bookService.save(bookForm.toEntity(), bookForm.getCategoryId(), bookForm.getAuthorIds());
            redirectAttributes.addFlashAttribute("successMessage", "Book saved successfully");
            return "redirect:/books";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            prepareForm(model, bookForm, bookForm.getId() == null ? "Create Book" : "Edit Book");
            return "books/form";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        bookService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Book deleted successfully");
        return "redirect:/books";
    }

    private void prepareForm(Model model, BookForm form, String pageTitle) {
        model.addAttribute("bookForm", form);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("pageTitle", pageTitle);
        model.addAttribute("activeMenu", "books");
    }
}