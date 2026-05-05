package com.example.library.controller;

import com.example.library.repository.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final AuthorRepository authorRepository;
    private final CategoryRepository categoryRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final BookTransactionRepository transactionRepository;

    public HomeController(AuthorRepository authorRepository, CategoryRepository categoryRepository, BookRepository bookRepository, MemberRepository memberRepository, BookTransactionRepository transactionRepository) {
        this.authorRepository = authorRepository;
        this.categoryRepository = categoryRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.transactionRepository = transactionRepository;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("authorCount", authorRepository.count());
        model.addAttribute("categoryCount", categoryRepository.count());
        model.addAttribute("bookCount", bookRepository.count());
        model.addAttribute("memberCount", memberRepository.count());
        model.addAttribute("activeRentCount", transactionRepository.findByActiveClosedTrueOrderByIdDesc().size());
        model.addAttribute("transactionCount", transactionRepository.count());
        model.addAttribute("activeMenu", "dashboard");
        return "index";
    }
}