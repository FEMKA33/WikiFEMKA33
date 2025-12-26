package org.example.service;

import org.example.model.Project;
import org.example.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository repository;

    public ProjectService(ProjectRepository repository) {
        this.repository = repository;
    }

    public List<Project> getAll() {
        return repository.findAll();
    }

    public void save(Project project) {
        repository.save(project);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Project getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}