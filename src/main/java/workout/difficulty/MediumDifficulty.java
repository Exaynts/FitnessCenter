package main.java.workout.difficulty;

import main.java.workout.WorkoutDifficulty;

public class MediumDifficulty implements WorkoutDifficulty {
    public String getDisplayName() { return "Средний"; }
    public double getCardioMultiplier() { return 1.0; }
    public double getStrengthMultiplier() { return 1.0; }
}