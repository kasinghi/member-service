package com.example.memberservice.service;

import com.example.memberservice.model.Member;
import com.example.memberservice.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MemberServiceTest {

    @Mock
    private MemberRepository repo;

    @InjectMocks
    private MemberService service;

    @Test
    void testCreateMember() {
        Member m = new Member("Alice","alice@example.com","M-001");
        when(repo.save(ArgumentMatchers.any(Member.class))).thenAnswer(inv -> {
            Member mm = inv.getArgument(0);
            mm.setId(1L);
            return mm;
        });

        Member saved = service.create(m);
        assertNotNull(saved.getId());
        assertEquals("Alice", saved.getName());
        verify(repo, times(1)).save(any(Member.class));
    }

    @Test
    void testGetAll() {
        when(repo.findAll()).thenReturn(List.of(new Member("A","a@x","M1")));
        List<Member> all = service.getAll();
        assertEquals(1, all.size());
        verify(repo, times(1)).findAll();
    }

    @Test
    void testGetByIdNotFound() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertTrue(service.getById(99L).isEmpty());
    }
}
