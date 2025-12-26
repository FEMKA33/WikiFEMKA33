package org.example.controller;

import org.example.model.Film;
import org.example.service.FilmService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FilmController {

    private final FilmService service;

    public FilmController(FilmService service) {
        this.service = service;
    }

    @GetMapping("/page/films")
    public String films(Model model) {
        model.addAttribute("films", service.getAll());
        return "films";
    }

    @GetMapping("/admin/films")
    public String adminFilms(Model model) {
        model.addAttribute("films", service.getAll());
        return "admin-films";
    }

    @PostMapping("/admin/films/add")
    public String addFilm(@ModelAttribute Film film) {
        service.save(film);
        return "redirect:/admin/films";
    }

    @PostMapping("/admin/films/delete/{id}")
    public String deleteFilm(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/films";
    }
}