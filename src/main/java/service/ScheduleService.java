package service;

import exceptions.TrainerNotAvailableException;
import model.Schedule;
import workout.Workout;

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