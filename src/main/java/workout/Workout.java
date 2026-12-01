package main.java.workout;

import main.java.model.Trainer;

// Класс Workout
public abstract class Workout {
    private final String type;
    private final int durationMinutes;
    private final WorkoutDifficulty difficulty;
    private final Trainer trainer;

    public Workout(String type, int durationMinutes, WorkoutDifficulty difficulty, Trainer trainer) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Тип тренировки не может быть пустым");
        }
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Длительность должна быть > 0");
        }
        if (difficulty == null) throw new IllegalArgumentException("Сложность не может быть null");
        if (trainer == null) throw new IllegalArgumentException("Тренер не может быть null");
        this.type = type;
        this.durationMinutes = durationMinutes;
        this.difficulty = difficulty;
        this.trainer = trainer;
    }

    public String getType() { return type; }
    public int getDurationMinutes() { return durationMinutes; }
    public WorkoutDifficulty getDifficulty() { return difficulty; }
    public Trainer getTrainer() { return trainer; }

    public abstract double calculateCaloriesBurned();

    @Override
    public String toString() {
        return "Тренировка \"" + type + "\" (" + durationMinutes + " мин, " +
                difficulty.getDisplayName() + ", тренер: " + trainer.getFullName() + ")";
    }
}