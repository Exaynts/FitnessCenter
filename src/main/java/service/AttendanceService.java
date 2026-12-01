package main.java.service;

import main.java.model.Member;
import main.java.model.Visit;
import main.java.workout.Workout;
import main.java.exceptions.InsufficientVisitsException;
import java.time.LocalDateTime;
import java.util.*;

public class AttendanceService {
    // Теперь храним объекты Visit
    private final Map<Member, List<Visit>> attendance = new HashMap<>();

    public void registerAttendance(Member member, Workout workout) throws InsufficientVisitsException {
        // Проверка лимитов и срока действия делегируется самому абонементу
        member.getSubscription().registerVisit();

        Visit visit = new Visit(member, workout, LocalDateTime.now());
        attendance.computeIfAbsent(member, ignored -> new ArrayList<>()).add(visit);
    }

    public List<Visit> getMemberAttendance(Member member) {
        return new ArrayList<>(attendance.getOrDefault(member, Collections.emptyList()));
    }

    public Map<Member, Integer> getVisitsStatistics() {
        Map<Member, Integer> stats = new LinkedHashMap<>();
        attendance.forEach((m, list) -> stats.put(m, list.size()));
        return stats;
    }

    public Set<Member> getActiveMembers() {
        Set<Member> active = new HashSet<>();
        attendance.forEach((m, list) -> { if (!list.isEmpty()) active.add(m); });
        return active;
    }
}