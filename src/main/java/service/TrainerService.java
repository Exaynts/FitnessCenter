package main.java.service;

import main.java.model.Trainer;
import main.java.repository.TrainerRepository;
import main.java.exceptions.FitnessClubException;
import java.util.ArrayList;
import java.util.List;

public class TrainerService {
    private final TrainerRepository trainerRepository;

    public TrainerService(TrainerRepository trainerRepository) {
        this.trainerRepository = trainerRepository;
    }

    public void addTrainer(Trainer trainer) {
        trainerRepository.save(trainer);
    }

    public Trainer getTrainer(int id) throws FitnessClubException {
        Trainer trainer = trainerRepository.findById(id);
        if (trainer == null) {
            throw new FitnessClubException("Тренер с ID " + id + " не найден");
        }
        return trainer;
    }

    public List<Trainer> getTrainersBySpecialization(String spec) {
        List<Trainer> result = new ArrayList<>();
        for (Trainer t : trainerRepository.findAll()) {
            if (t.getSpecializations().contains(spec)) {
                result.add(t);
            }
        }
        return result;
    }
}