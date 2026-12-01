package main.java.repository;

import main.java.model.Trainer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryTrainerRepository implements TrainerRepository {
    private final Map<Integer, Trainer> storage = new HashMap<>();

    @Override
    public void save(Trainer trainer) {
        if (trainer == null) throw new IllegalArgumentException("Trainer не может быть null");
        storage.put(trainer.getId(), trainer);
    }

    @Override
    public Trainer findById(int id) {
        return storage.get(id);
    }

    @Override
    public List<Trainer> findAll() {
        return new ArrayList<>(storage.values());
    }
}