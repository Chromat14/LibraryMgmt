package com.example.library.controller;

import com.example.library.dto.RentBookForm;
import com.example.library.service.BookService;
import com.example.library.service.BookTransactionService;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/rent")
public class RentController {
    private final BookTransactionService transactionService;
    private final BookService bookService;
    private final MemberService memberService;

    public RentController(BookTransactionService transactionService, BookService bookService, MemberService memberService) {
        this.transactionService = transactionService;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("transactions", transactionService.findActiveRents());
        model.addAttribute("activeMenu", "rent");
        return "rent/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        prepareForm(model, new RentBookForm());
        return "rent/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("rentBookForm") RentBookForm form,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            prepareForm(model, form);
            return "rent/form";
        }
        try {
            transactionService.rentBook(form);
            redirectAttributes.addFlashAttribute("successMessage", "Book rented successfully");
            return "redirect:/rent";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            prepareForm(model, form);
            return "rent/form";
        }
    }

    private void prepareForm(Model model, RentBookForm form) {
        model.addAttribute("rentBookForm", form);
        model.addAttribute("books", bookService.findAll().stream().filter(book -> book.getStockCount() > 0).toList());
        model.addAttribute("members", memberService.findAll());
        model.addAttribute("pageTitle", "Rent A Book");
        model.addAttribute("activeMenu", "rent");
    }
}