package com.example.library.controller;

import com.example.library.entity.Member;
import com.example.library.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("members", memberService.findAll());
        model.addAttribute("activeMenu", "members");
        return "members/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("member", new Member());
        model.addAttribute("pageTitle", "Create Member");
        model.addAttribute("activeMenu", "members");
        return "members/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("member", memberService.findById(id));
        model.addAttribute("pageTitle", "Edit Member");
        model.addAttribute("activeMenu", "members");
        return "members/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("member") Member member,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", member.getId() == null ? "Create Member" : "Edit Member");
            model.addAttribute("activeMenu", "members");
            return "members/form";
        }
        try {
            memberService.save(member);
            redirectAttributes.addFlashAttribute("successMessage", "Member saved successfully");
            return "redirect:/members";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            model.addAttribute("pageTitle", member.getId() == null ? "Create Member" : "Edit Member");
            model.addAttribute("activeMenu", "members");
            return "members/form";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        memberService.delete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Member deleted successfully");
        return "redirect:/members";
    }
}