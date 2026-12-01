package main.java.service;

import main.java.model.Member;
import main.java.repository.MemberRepository;
import main.java.exceptions.MemberNotFoundException;
import java.util.List;

public class MemberService {
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public void addMember(Member member) {
        memberRepository.save(member);
    }

    public Member getMember(int id) throws MemberNotFoundException {
        Member member = memberRepository.findById(id);
        if (member == null) {
            throw new MemberNotFoundException("Член клуба с ID " + id + " не найден");
        }
        return member;
    }

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
}