package main.java.workout.difficulty;

import main.java.workout.WorkoutDifficulty;

public class EasyDifficulty implements WorkoutDifficulty {
    public String getDisplayName() { return "Лёгкий"; }
    public double getCardioMultiplier() { return 0.8; }
    public double getStrengthMultiplier() { return 0.7; }
}