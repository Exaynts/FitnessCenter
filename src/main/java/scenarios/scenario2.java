package main.java.scenarios;

import main.java.config.AppConfig;
import main.java.presentation.FitnessController;
import main.java.model.Trainer;
import main.java.workout.CardioWorkout;
import main.java.workout.Workout;
import main.java.workout.WorkoutDifficulty;
import main.java.workout.difficulty.MediumDifficulty;
import main.java.exceptions.TrainerNotAvailableException;

import java.util.Map;
import java.util.List;

public class scenario2 {
    public static void main(String[] args) {
        System.out.println("=== Сценарий 2: Запись на тренировку ===");

        // 1. Инициализация через Config
        FitnessController controller = AppConfig.createApplication();

        // 2. Подготовка данных
        Trainer trainer = new Trainer(1, "Алексей Смирнов", "Кардио");
        controller.hireTrainer(trainer);

        WorkoutDifficulty difficulty = new MediumDifficulty();
        Workout workout = new CardioWorkout("Бег на дорожке", 45, difficulty, trainer);

        String day = "Понедельник";
        System.out.println("Администратор пытается записать тренировку \"" + workout.getType() +
                "\" на " + day + " к тренеру " + trainer.getFullName());

        // --- Ветка 1 (alt): Тренер свободен ---
        try {
            controller.createWorkout(day, workout);
            System.out.println("[Успех] Тренировка успешно добавлена в расписание.");
        } catch (TrainerNotAvailableException e) {
            System.out.println("[Ошибка] " + e.getMessage());
        }

        // Выводим расписание для проверки
        System.out.println("\nТекущее расписание:");
        Map<String, List<Workout>> schedule = controller.getSchedule();
        schedule.forEach((d, list) -> {
            System.out.println(d + ":");
            list.forEach(w -> System.out.println("  • " + w));
        });

        // --- Ветка 2 (alt): Тренер занят ---
        System.out.println("\nАдминистратор пытается записать ВТОРУЮ тренировку на " + day + " к тому же тренеру...");
        Workout workout2 = new CardioWorkout("Интервальный бег", 30, difficulty, trainer);

        try {
            controller.createWorkout(day, workout2);
            System.out.println("[Успех] Тренировка добавлена (чего быть не должно!).");
        } catch (TrainerNotAvailableException e) {
            System.out.println("[Исключение] TrainerNotAvailableException: " + e.getMessage());
        }
    }
}