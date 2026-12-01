package main.java.service;

import main.java.model.Schedule;
import main.java.workout.Workout;
import main.java.exceptions.TrainerNotAvailableException;
import java.util.List;
import java.util.Map;

public class ScheduleService {
    private final Schedule schedule = new Schedule();

    public void scheduleWorkout(String day, Workout workout) throws TrainerNotAvailableException {
        if (!workout.getTrainer().isAvailable(day)) {
            throw new TrainerNotAvailableException(
                    "Тренер " + workout.getTrainer().getFullName() + " уже занят в " + day);
        }
        workout.getTrainer().addToSchedule(day, "занято");
        schedule.addWorkout(day, workout);
    }

    public Map<String, List<Workout>> getWeeklySchedule() {
        return schedule.getFullSchedule();
    }
}