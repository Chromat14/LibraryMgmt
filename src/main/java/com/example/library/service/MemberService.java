package com.example.library.service;

import com.example.library.entity.Member;
import com.example.library.repository.MemberRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    public Member findById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Member not found"));
    }

    public Member save(Member member) {
        Long id = member.getId() == null ? -1L : member.getId();
        if (member.getEmail() != null && !member.getEmail().isBlank() && memberRepository.existsByEmailAndIdNot(member.getEmail(), id)) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (memberRepository.existsByMobileNoAndIdNot(member.getMobileNo(), id)) {
            throw new IllegalArgumentException("Mobile number already exists");
        }
        return memberRepository.save(member);
    }

    public void delete(Long id) {
        memberRepository.deleteById(id);
    }
}