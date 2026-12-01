package main.java.repository;

import main.java.model.Member;
import java.util.List;

// Интерфейс для хранения участников
public interface MemberRepository {
    void save(Member member);
    Member findById(int id);
    List<Member> findAll();
}