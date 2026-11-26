package config;

import presentation.FitnessController;
import repository.*;
import service.*;

// Создает экземпляры классов и связывает их в единую систему
public class AppConfig {

    public static FitnessController createApplication() {
        MemberRepository memberRepo = new InMemoryMemberRepository();
        TrainerRepository trainerRepo = new InMemoryTrainerRepository();

        MemberService memberService = new MemberService(memberRepo);
        TrainerService trainerService = new TrainerService(trainerRepo);
        ScheduleService scheduleService = new ScheduleService();
        AttendanceService attendanceService = new AttendanceService();

        return new FitnessController(
                memberService,
                trainerService,
                scheduleService,
                attendanceService
        );
    }
}