package main.java.workout;

import main.java.model.Trainer;

public class StrengthWorkout extends Workout {
    public StrengthWorkout(String type, int duration, WorkoutDifficulty diff, Trainer trainer) {
        super(type, duration, diff, trainer);
    }

    @Override
    public double calculateCaloriesBurned() {
        return getDurationMinutes() * 8.0 * getDifficulty().getStrengthMultiplier();
    }
}