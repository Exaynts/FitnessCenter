package main.java.model;

import main.java.workout.Workout;
import java.time.LocalDateTime;

public class Visit {
    private final Member member;
    private final Workout workout;
    private final LocalDateTime visitTime;

    public Visit(Member member, Workout workout, LocalDateTime visitTime) {
        if (member == null || workout == null || visitTime == null) {
            throw new IllegalArgumentException("Параметры посещения не могут быть null");
        }
        this.member = member;
        this.workout = workout;
        this.visitTime = visitTime;
    }

    public Member getMember() { return member; }
    public Workout getWorkout() { return workout; }
    public LocalDateTime getVisitTime() { return visitTime; }

    @Override
    public String toString() {
        return member.getFullName() + " посетил \"" + workout.getType() + "\" (" + visitTime + ")";
    }
}