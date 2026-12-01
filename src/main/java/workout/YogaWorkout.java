package main.java.workout;

import main.java.model.Trainer;

public class YogaWorkout extends Workout {
    public YogaWorkout(String type, int duration, WorkoutDifficulty diff, Trainer trainer) {
        super(type, duration, diff, trainer);
    }

    @Override
    public double calculateCaloriesBurned() {
        return getDurationMinutes() * 4.0; // Йога не зависит от сложности
    }
}