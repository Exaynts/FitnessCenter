package main.java.presentation;

import main.java.model.Member;
import main.java.model.Trainer;
import main.java.model.Visit;
import main.java.service.*;
import main.java.workout.Workout;
import main.java.exceptions.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class FitnessController {
    private final MemberService memberService;
    private final TrainerService trainerService;
    private final ScheduleService scheduleService;
    private final AttendanceService attendanceService;

    public FitnessController(MemberService memberService, TrainerService trainerService,
                             ScheduleService scheduleService, AttendanceService attendanceService) {
        this.memberService = memberService;
        this.trainerService = trainerService;
        this.scheduleService = scheduleService;
        this.attendanceService = attendanceService;
    }

    // --- Участники ---
    public void registerMember(Member member) {
        memberService.addMember(member);
    }
    public Member getMemberInfo(int id) throws MemberNotFoundException {
        return memberService.getMember(id);
    }
    public List<Member> getAllMembers() {
        return memberService.getAllMembers();
    }

    // --- Тренеры ---
    public void hireTrainer(Trainer trainer) {
        trainerService.addTrainer(trainer);
    }
    public List<Trainer> getTrainersBySpecialization(String spec) {
        return trainerService.getTrainersBySpecialization(spec);
    }

    // --- Расписание ---
    public void createWorkout(String day, Workout workout) throws TrainerNotAvailableException {
        scheduleService.scheduleWorkout(day, workout);
    }
    public Map<String, List<Workout>> getSchedule() {
        return scheduleService.getWeeklySchedule();
    }

    // --- Посещения ---
    public void markVisit(Member member, Workout workout) throws InsufficientVisitsException {
        attendanceService.registerAttendance(member, workout);
    }
    public List<Visit> getMemberHistory(Member member) {
        return attendanceService.getMemberAttendance(member);
    }
    public Map<Member, Integer> getStatistics() {
        return attendanceService.getVisitsStatistics();
    }
    public Set<Member> getActiveMembers() {
        return attendanceService.getActiveMembers();
    }
}