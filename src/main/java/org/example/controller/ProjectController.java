package org.example.controller;

import org.example.model.Project;
import org.example.service.ProjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service) {
        this.service = service;
    }

    @GetMapping("/page/projects")
    public String projects(Model model) {
        model.addAttribute("projects", service.getAll());
        return "projects";
    }

    @GetMapping("/admin/projects")
    public String adminProjects(Model model) {
        model.addAttribute("projects", service.getAll());
        return "admin-projects";
    }

    @PostMapping("/admin/projects/add")
    public String addProject(@ModelAttribute Project project) {
        service.save(project);
        return "redirect:/admin/projects";
    }

    @PostMapping("/admin/projects/delete/{id}")
    public String deleteProject(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/projects";
    }
}