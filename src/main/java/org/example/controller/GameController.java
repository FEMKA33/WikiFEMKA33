package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.model.GameReview;
import org.example.repository.GameReviewRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class GameController {

    private final GameReviewRepository gameRepo;

    @GetMapping("/page/games")
    public String showGames(Model model) {
        model.addAttribute("games", gameRepo.findAll());
        return "games";
    }

    @GetMapping("/admin/games")
    public String adminGames(Model model) {
        model.addAttribute("games", gameRepo.findAll());
        model.addAttribute("newGame", new GameReview());
        return "admin-games";
    }

    @PostMapping("/admin/games/add")
    public String addGame(@ModelAttribute GameReview game) {
        gameRepo.save(game);
        return "redirect:/admin/games";
    }

    @PostMapping("/admin/games/delete/{id}")
    public String deleteGame(@PathVariable Long id) {
        gameRepo.deleteById(id);
        return "redirect:/admin/games";
    }

    @PostMapping("/admin/games/edit/{id}")
    public String editGame(@PathVariable Long id, @ModelAttribute GameReview updated) {
        gameRepo.findById(id).ifPresent(game -> {
            game.setTitle(updated.getTitle());
            game.setSteamUrl(updated.getSteamUrl());
            game.setImageUrl(updated.getImageUrl());
            game.setRating(updated.getRating());
            game.setDescription(updated.getDescription());
            gameRepo.save(game);
        });
        return "redirect:/admin/games";
    }
}