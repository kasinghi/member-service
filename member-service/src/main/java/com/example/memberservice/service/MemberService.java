package com.example.memberservice.service;

import com.example.memberservice.model.Member;
import com.example.memberservice.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService {

    @Autowired
    private MemberRepository repo;

    public Member create(Member m) {
        return repo.save(m);
    }

    public List<Member> getAll() {
        return repo.findAll();
    }

    public Optional<Member> getById(Long id) {
        return repo.findById(id);
    }

    public Member update(Long id, Member updated) {
        return repo.findById(id).map(m -> {
            m.setName(updated.getName());
            m.setEmail(updated.getEmail());
            m.setMembershipNumber(updated.getMembershipNumber());
            return repo.save(m);
        }).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
