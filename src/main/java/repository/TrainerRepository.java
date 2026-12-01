package main.java.repository;

import main.java.model.Trainer;
import java.util.List;

public interface TrainerRepository {
    void save(Trainer trainer);
    Trainer findById(int id);
    List<Trainer> findAll();
}