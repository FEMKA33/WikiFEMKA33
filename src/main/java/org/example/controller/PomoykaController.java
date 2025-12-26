package org.example.controller;

import org.example.model.PomoykaPost;
import org.example.service.PomoykaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PomoykaController {

    private final PomoykaService pomoykaService;

    public PomoykaController(PomoykaService pomoykaService) {
        this.pomoykaService = pomoykaService;
    }

    @GetMapping("/page/trash")
    public String showPomoyka(Model model) {
        model.addAttribute("posts", pomoykaService.getApprovedPosts());
        return "pomoyka";
    }

    @GetMapping("/pomoyka/add")
    public String addPostForm(Model model) {
        model.addAttribute("post", new PomoykaPost());
        return "pomoyka-add";
    }

    @PostMapping("/pomoyka/add")
    public String savePost(@ModelAttribute PomoykaPost post) {
        post.setApproved(false);
        pomoykaService.save(post);
        return "redirect:/pomoyka?submitted=true";
    }

    @GetMapping("/admin/pomoyka")
    public String adminPanel(Model model) {
        model.addAttribute("pendingPosts", pomoykaService.getPendingPosts());
        model.addAttribute("approvedPosts", pomoykaService.getApprovedPosts());
        return "admin-pomoyka";
    }

    @GetMapping("/admin/pomoyka/approve/{id}")
    public String approve(@PathVariable Long id) {
        pomoykaService.approve(id);
        return "redirect:/admin/pomoyka";
    }

    @GetMapping("/admin/pomoyka/delete/{id}")
    public String delete(@PathVariable Long id) {
        pomoykaService.delete(id);
        return "redirect:/admin/pomoyka";
    }
}