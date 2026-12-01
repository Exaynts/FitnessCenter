package main.java.scenarios;

import main.java.config.AppConfig;
import main.java.presentation.FitnessController;
import main.java.model.*;
import main.java.workout.CardioWorkout;
import main.java.workout.Workout;
import main.java.workout.difficulty.EasyDifficulty;
import main.java.exceptions.InsufficientVisitsException;

import java.time.LocalDate;
import java.util.List;

public class scenario3 {
    public static void main(String[] args) {
        System.out.println("=== Сценарий 3: Отметка посещения ===");

        // 1. Инициализация через Config
        FitnessController controller = AppConfig.createApplication();

        // 2. Подготовка данных
        Subscription sub = new Subscription(
                SubscriptionType.BASIC,
                LocalDate.now(),
                LocalDate.now().plusMonths(1)
        );

        Member member = new RegularMember(101, "Иван Петров", sub);
        controller.registerMember(member);

        Trainer trainer = new Trainer(1, "Алексей Смирнов", "Кардио");
        Workout workout = new CardioWorkout("Бег на дорожке", 45, new EasyDifficulty(), trainer);

        // --- Ветка 1 (alt): Лимит ЕСТЬ ---
        System.out.println("Администратор отмечает 1-е посещение...");
        try {
            controller.markVisit(member, workout);
            System.out.println("[Успех] Посещение успешно зафиксировано.");
        } catch (InsufficientVisitsException e) {
            System.out.println("[Ошибка] " + e.getMessage());
        }

        // Исчерпываем оставшийся лимит (еще 9 раз)
        System.out.println("\n... Оформляем еще 9 посещений, чтобы исчерпать лимит ...");
        try {
            for (int i = 0; i < 9; i++) {
                controller.markVisit(member, workout);
            }
            System.out.println("Текущий остаток посещений: " + member.getSubscription().getRemainingVisits());
        } catch (InsufficientVisitsException e) {
            System.out.println("[Ошибка] " + e.getMessage());
        }

        // --- Ветка 2 (alt): Лимит ИСЧЕРПАН ---
        System.out.println("\nАдминистратор пытается отметить 11-ое посещение...");
        try {
            controller.markVisit(member, workout);
            System.out.println("[Успех] Посещение зафиксировано (чего быть не должно!).");
        } catch (InsufficientVisitsException e) {
            System.out.println("[Исключение] InsufficientVisitsException: " + e.getMessage());
        }

        // Выводим историю посещений
        System.out.println("\n--- История посещений " + member.getFullName() + " ---");
        List<Visit> history = controller.getMemberHistory(member);
        System.out.println("Всего зафиксировано визитов: " + history.size());

        for (int i = 0; i < Math.min(3, history.size()); i++) {
            System.out.println("  • " + history.get(i));
        }
        System.out.println("  • ... (и так далее)");
    }
}