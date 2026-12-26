package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ComputerService {

    private final ComputerRepository repository;

    public ComputerService(ComputerRepository repository) {
        this.repository = repository;
    }

    public List<Computer> getAll() {
        return repository.findAll();
    }

    public Computer getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Computer not found: " + id));
    }

    public Computer create(Computer computer) {
        computer.setId(null);
        return repository.save(computer);
    }

    public Computer update(Long id, Computer updated) {
        Computer existing = getById(id);
        existing.setBrand(updated.getBrand());
        existing.setModel(updated.getModel());
        existing.setRamGb(updated.getRamGb());
        existing.setPrice(updated.getPrice());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}