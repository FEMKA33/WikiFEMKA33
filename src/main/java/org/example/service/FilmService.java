package org.example.service;

import org.example.model.Film;
import org.example.repository.FilmRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {
    private final FilmRepository repo;

    public FilmService(FilmRepository repo) {
        this.repo = repo;
    }

    public List<Film> getAll() {
        return repo.findAll();
    }

    public void save(Film film) {
        repo.save(film);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Film findById(Long id) {
        return repo.findById(id).orElse(null);
    }
}