package main.java.repository;

import main.java.model.Member;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Реализация хранения в оперативной памяти
public class InMemoryMemberRepository implements MemberRepository {
    private final Map<Integer, Member> storage = new HashMap<>();

    @Override
    public void save(Member member) {
        if (member == null) throw new IllegalArgumentException("Member не может быть null");
        storage.put(member.getId(), member);
    }

    @Override
    public Member findById(int id) {
        return storage.get(id);
    }

    @Override
    public List<Member> findAll() {
        return new ArrayList<>(storage.values());
    }
}