package com.example.library.controller;

import com.example.library.dto.ReturnBookForm;
import com.example.library.entity.BookTransaction;
import com.example.library.service.BookTransactionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/return")
public class ReturnController {
    private final BookTransactionService transactionService;

    public ReturnController(BookTransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("transactions", transactionService.findActiveRents());
        model.addAttribute("activeMenu", "return");
        return "return/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("codes", transactionService.findActiveRents());
        model.addAttribute("returnBookForm", new ReturnBookForm());
        model.addAttribute("pageTitle", "Return A Book");
        model.addAttribute("activeMenu", "return");
        return "return/form";
    }

    @GetMapping("/create/{id}")
    public String createFormByTransaction(@PathVariable Long id, Model model) {
        BookTransaction tx = transactionService.findById(id);
        ReturnBookForm form = new ReturnBookForm();
        form.setCode(tx.getCode());
        form.setDateOfRequest(tx.getFromDate());
        form.setDateOfReturn(LocalDate.now());
        form.setMemberName(tx.getMember().getName());
        form.setRentStatus(tx.getRentStatus().name());
        form.setStatus("RETURNED");

        model.addAttribute("codes", transactionService.findActiveRents());
        model.addAttribute("returnBookForm", form);
        model.addAttribute("pageTitle", "Return A Book");
        model.addAttribute("activeMenu", "return");
        return "return/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("returnBookForm") ReturnBookForm form,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("codes", transactionService.findActiveRents());
            model.addAttribute("pageTitle", "Return A Book");
            model.addAttribute("activeMenu", "return");
            return "return/form";
        }
        try {
            transactionService.returnBook(form);
            redirectAttributes.addFlashAttribute("successMessage", "Book returned successfully");
            return "redirect:/return";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("codes", transactionService.findActiveRents());
            model.addAttribute("pageTitle", "Return A Book");
            model.addAttribute("activeMenu", "return");
            return "return/form";
        }
    }
}