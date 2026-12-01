package main.java.config;

import main.java.presentation.FitnessController;
import main.java.repository.*;
import main.java.service.*;

// Сборщик приложения. Читает внешний профиль конфигурации перед созданием графа зависимостей.
public class AppConfig {

    // Точка входа по умолчанию — production-профиль
    public static FitnessController createApplication() {
        return createApplication("application.properties");
    }

    // Явная загрузка профиля (dev / test / production)
    public static FitnessController createApplication(String profile) {
        ConfigLoader config = new ConfigLoader(profile);

        String appName = config.getProperty("app.name", "FitnessCenter");
        String env = config.getProperty("app.environment", "dev");
        String dbUrl = config.getProperty("db.url", "jdbc:h2:mem:test");
        int maxConn = config.getIntProperty("db.maxConnections", 5);

        System.out.println("=== " + appName + " [" + env + "] ===");
        System.out.println("DB: " + dbUrl + " (max connections: " + maxConn + ")");

        // В будущем здесь будет ветвление по db.url:
        // if (dbUrl.startsWith("jdbc:postgresql")) → JdbcMemberRepository
        MemberRepository memberRepo = new InMemoryMemberRepository();
        TrainerRepository trainerRepo = new InMemoryTrainerRepository();

        MemberService memberService = new MemberService(memberRepo);
        TrainerService trainerService = new TrainerService(trainerRepo);
        ScheduleService scheduleService = new ScheduleService();
        AttendanceService attendanceService = new AttendanceService();

        return new FitnessController(
                memberService, trainerService, scheduleService, attendanceService
        );
    }
}