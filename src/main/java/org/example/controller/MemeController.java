package org.example.controller;

import org.example.model.Meme;
import org.example.service.MemeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MemeController {
    private final MemeService memeService;

    public MemeController(MemeService memeService) {
        this.memeService = memeService;
    }

    @GetMapping("/page/memes")
    public String showMemes(Model model) {
        model.addAttribute("memes", memeService.getAll());
        return "memes";
    }

    @GetMapping("/admin/memes")
    public String adminMemes(Model model) {
        model.addAttribute("memes", memeService.getAll());
        return "admin-memes";
    }

    @GetMapping("/admin/meme")
    public String addMemeForm(Model model) {
        model.addAttribute("meme", new Meme());
        return "admin-meme";
    }

    @PostMapping("/admin/meme")
    public String saveMeme(@ModelAttribute Meme meme) {
        memeService.save(meme);
        return "redirect:/admin/memes";
    }

    @GetMapping("/admin/meme/edit/{id}")
    public String editMeme(@PathVariable Long id, Model model) {
        model.addAttribute("meme", memeService.getById(id));
        return "admin-meme";
    }

    @GetMapping("/admin/meme/delete/{id}")
    public String deleteMeme(@PathVariable Long id) {
        memeService.delete(id);
        return "redirect:/admin/memes";
    }
}