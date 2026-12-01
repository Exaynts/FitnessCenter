package service;

import exceptions.MemberNotFoundException;
import model.Member;
import repository.MemberRepository;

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