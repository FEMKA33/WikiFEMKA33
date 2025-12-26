package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.model.Music;
import org.example.service.MusicService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class MusicController {

    private final MusicService musicService;

    @GetMapping("/page/music")
    public String musicList(Model model) {
        model.addAttribute("musics", musicService.findAll());
        return "music";
    }

    @GetMapping("/admin/music")
    public String adminMusic(Model model) {
        model.addAttribute("musics", musicService.findAll());
        model.addAttribute("music", new Music());
        return "admin-music";
    }

    @PostMapping("/admin/music/save")
    public String saveMusic(@ModelAttribute Music music) {
        musicService.save(music);
        return "redirect:/admin/music";
    }

    @GetMapping("/admin/music/delete/{id}")
    public String deleteMusic(@PathVariable Long id) {
        musicService.deleteById(id);
        return "redirect:/admin/music";
    }

    @GetMapping("/admin/music/edit/{id}")
    public String editMusic(@PathVariable Long id, Model model) {
        model.addAttribute("music", musicService.findById(id));
        model.addAttribute("musics", musicService.findAll());
        return "admin-music";
    }
}