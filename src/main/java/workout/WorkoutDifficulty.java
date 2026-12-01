package main.java.workout;

public interface WorkoutDifficulty {
    String getDisplayName();
    double getCardioMultiplier();
    double getStrengthMultiplier();
}