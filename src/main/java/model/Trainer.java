package main.java.model;

import java.util.*;
import main.java.exceptions.TrainerNotAvailableException;

// Класс Trainer
public class Trainer extends Person {
    private final String specialization;
    // Расписание тренера: день недели и занятое время
    private final Map<String, String> schedule = new LinkedHashMap<>();
    // Множество специализаций тренера
    private final Set<String> specializations = new HashSet<>();

    public Trainer(int id, String fullName, String specialization) {
        super(id, fullName);
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Специализация не может быть пустой");
        }
        this.specialization = specialization;
        this.specializations.add(specialization);
    }

    public String getSpecialization() { return specialization; }
    public Map<String, String> getSchedule() { return new LinkedHashMap<>(schedule); }
    public Set<String> getSpecializations() { return new HashSet<>(specializations); }
    public void addSpecialization(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("Специализация не может быть пустой");
        }
        specializations.add(s);
    }

    public boolean isAvailable(String day) { return !schedule.containsKey(day); }

    public void addToSchedule(String day, String time) throws TrainerNotAvailableException {
        if (schedule.containsKey(day)) {
            throw new TrainerNotAvailableException(
                    "Тренер " + getFullName() + " уже занят в " + day);
        }
        schedule.put(day, time);
    }

    @Override
    public String getRole() { return "Тренер"; }
}