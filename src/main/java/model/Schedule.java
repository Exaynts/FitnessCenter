package main.java.model;

import main.java.workout.Workout;
import java.util.*;

public class Schedule {
    // День недели -> список тренировок
    private final Map<String, List<Workout>> weeklySchedule = new LinkedHashMap<>();

    public void addWorkout(String day, Workout workout) {
        weeklySchedule.computeIfAbsent(day, ignored -> new ArrayList<>()).add(workout);
    }

    public List<Workout> getWorkoutsForDay(String day) {
        return weeklySchedule.getOrDefault(day, Collections.emptyList());
    }

    public Map<String, List<Workout>> getFullSchedule() {
        Map<String, List<Workout>> copy = new LinkedHashMap<>();
        weeklySchedule.forEach((k, v) -> copy.put(k, new ArrayList<>(v)));
        return copy;
    }
}