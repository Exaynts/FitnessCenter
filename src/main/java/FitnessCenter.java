import java.time.LocalDate;
import java.util.List;

import main.java.config.AppConfig;
import main.java.presentation.FitnessController;
import main.java.model.*;
import main.java.workout.*;
import main.java.workout.difficulty.*;
import main.java.exceptions.*;

// Точка входа программы
public class FitnessCenter {
    public static void main(String[] args) {
        System.out.println("Клуб: СпортЛайф");

        // 1. Инициализация приложения через слой Config (Сборка зависимостей)
        FitnessController controller = AppConfig.createApplication();

        // 2. Создание тренеров
        Trainer t1 = new Trainer(1, "Алексей Смирнов", "Кардио");
        t1.addSpecialization("Функциональный тренинг");
        Trainer t2 = new Trainer(2, "Ольга Кузнецова", "Йога");
        Trainer t3 = new Trainer(3, "Дмитрий Волков", "Силовая");

        controller.hireTrainer(t1);
        controller.hireTrainer(t2);
        controller.hireTrainer(t3);

        // 3. Создание абонементов и участников
        Subscription subBasic = new Subscription(SubscriptionType.BASIC, LocalDate.now(), LocalDate.now().plusMonths(1));
        Subscription subVip = new Subscription(SubscriptionType.VIP, LocalDate.now(), LocalDate.now().plusYears(1));

        Member m1 = new RegularMember(101, "Иван Петров", subBasic);
        Member m2 = new RegularMember(102, "Мария Иванова", subBasic);
        Member m3 = new VipMember(103, "Сергей Соколов", subVip, "Анна");

        controller.registerMember(m1);
        controller.registerMember(m2);
        controller.registerMember(m3);

        // 4. Создание тренировок (с использованием полиморфных сложностей)
        WorkoutDifficulty medium = new MediumDifficulty();
        WorkoutDifficulty easy = new EasyDifficulty();
        WorkoutDifficulty hard = new HardDifficulty();

        Workout w1 = new CardioWorkout("Бег на дорожке", 45, medium, t1);
        Workout w2 = new YogaWorkout("Хатха-йога", 60, easy, t2);
        Workout w3 = new StrengthWorkout("Силовой тренинг", 50, hard, t3);

        // 5. Назначение тренировок в расписание
        try {
            controller.createWorkout("Понедельник", w1);
            controller.createWorkout("Вторник", w2);
            controller.createWorkout("Среда", w3);
        } catch (TrainerNotAvailableException e) {
            System.out.println("Ошибка расписания: " + e.getMessage());
        }

        // 6. Регистрация посещений
        try {
            controller.markVisit(m1, w1);
            controller.markVisit(m1, w2);
            controller.markVisit(m2, w2);
            controller.markVisit(m3, w3);
            controller.markVisit(m3, w1);
            controller.markVisit(m3, w2);
        } catch (FitnessClubException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // 7. Вывод информации о членах клуба
        System.out.println("\n--- Члены клуба и абонементы ---");
        for (Member m : controller.getAllMembers()) {
            Subscription s = m.getSubscription();
            System.out.printf("%s | Абонемент: %s | Посещений: %d | Осталось: %s | Действует до: %s%n",
                    m,
                    s.getType().getDisplayName(),
                    s.getVisitsUsed(),
                    s.getType() == SubscriptionType.VIP ? "∞" : s.getRemainingVisits(),
                    s.getEndDate());
        }

        // 8. Вывод персональных менеджеров VIP
        System.out.println("\n--- Персональные менеджеры VIP-клиентов ---");
        for (Member m : controller.getAllMembers()) {
            if (m instanceof VipMember vip) {
                System.out.println("  • " + vip.getFullName() + " → " + vip.getPersonalManager());
            }
        }

        // 9. Вывод сожженных калорий (Полиморфизм)
        System.out.println("\n--- Тренировки (расчёт калорий) ---");
        for (Workout w : List.of(w1, w2, w3)) {
            System.out.printf("%s → сожжено ≈ %.1f ккал%n", w, w.calculateCaloriesBurned());
        }

        // 10. Вывод расписания
        System.out.println("\n--- Расписание занятий ---");
        controller.getSchedule().forEach((day, list) -> {
            System.out.println(day + ":");
            list.forEach(w -> System.out.println("   • " + w));
        });

        // 11. Вывод статистики посещений
        System.out.println("\n--- Статистика посещений (Map) ---");
        controller.getStatistics().forEach((m, count) ->
                System.out.println("  " + m.getFullName() + ": " + count + " посещений"));

        // 12. История посещений конкретного члена
        System.out.println("\n--- История посещений " + m3.getFullName() + " ---");
        List<Visit> history = controller.getMemberHistory(m3);
        for (Visit v : history) {
            System.out.println("  • " + v);
        }

        // 13. Активные члены (Set)
        System.out.println("\n--- Активные члены (Set) ---");
        controller.getActiveMembers().forEach(m -> System.out.println("  • " + m.getFullName()));

        // 14. Поиск тренеров по специализации
        System.out.println("\n--- Тренеры со специализацией 'Кардио' ---");
        controller.getTrainersBySpecialization("Кардио")
                .forEach(t -> System.out.println("  • " + t.getFullName()));

        // 15. Демонстрация исключений
        System.out.println("\n--- Демонстрация исключений ---");

        // Член клуба не найден
        try {
            Member notFound = controller.getMemberInfo(999);
            System.out.println("Неожиданно найден: " + notFound);
        } catch (MemberNotFoundException e) {
            System.out.println("MemberNotFoundException: " + e.getMessage());
        }

        // Исчерпан лимит абонемента
        try {
            Subscription shortSub = new Subscription(SubscriptionType.BASIC, LocalDate.now(), LocalDate.now().plusDays(5));
            Member testMember = new RegularMember(200, "Тестовый Лимит", shortSub);
            controller.registerMember(testMember);

            for (int i = 0; i < 12; i++) {
                controller.markVisit(testMember, w1);
            }
        } catch (FitnessClubException e) {
            System.out.println("InsufficientVisitsException: " + e.getMessage());
        }

        // Просроченный абонемент
        try {
            Subscription expiredSub = new Subscription(SubscriptionType.VIP, LocalDate.now().minusMonths(2), LocalDate.now().minusMonths(1));
            Member expiredMember = new RegularMember(201, "Просроченный", expiredSub);
            controller.registerMember(expiredMember);
            controller.markVisit(expiredMember, w2);
        } catch (FitnessClubException e) {
            System.out.println("InsufficientVisitsException (срок действия): " + e.getMessage());
        }

        // Тренер оказался занят
        try {
            controller.createWorkout("Понедельник", new CardioWorkout("Доп. бег", 30, easy, t1));
        } catch (TrainerNotAvailableException e) {
            System.out.println("TrainerNotAvailableException: " + e.getMessage());
        }

        System.out.println("\nПриходите ещё!");
    }
}