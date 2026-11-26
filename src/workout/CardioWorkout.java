package workout;

import model.Trainer;

public class CardioWorkout extends Workout {
    public CardioWorkout(String type, int duration, WorkoutDifficulty diff, model.Trainer trainer) {
        super(type, duration, diff, trainer);
    }
    @Override
    public double calculateCaloriesBurned() {
        // Полиморфный вызов! Класс не знает, какая именно это сложность, он просто просит коэффициент.
        return getDurationMinutes() * 10.0 * getDifficulty().getCardioMultiplier();
    }
}