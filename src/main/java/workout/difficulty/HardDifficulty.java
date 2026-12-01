package main.java.workout.difficulty;

import main.java.workout.WorkoutDifficulty;

public class HardDifficulty implements WorkoutDifficulty {
    public String getDisplayName() { return "Сложный"; }
    public double getCardioMultiplier() { return 1.3; }
    public double getStrengthMultiplier() { return 1.4; }
}