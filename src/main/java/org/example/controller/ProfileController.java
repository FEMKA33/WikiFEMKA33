package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.model.UserEntity;
import org.example.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.time.LocalDateTime;
import java.util.Optional;

@Controller
public class ProfileController {

    private final UserRepository userRepository;

    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/avatars/";

    public ProfileController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/profile")
    public String viewProfile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        if (userDetails == null) {
            return "redirect:/login";
        }

        UserEntity user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@AuthenticationPrincipal UserDetails userDetails,
                                @RequestParam String nickname,
                                @RequestParam String country,
                                @RequestParam String description,
                                @RequestParam(value = "avatarFile", required = false) MultipartFile avatarFile) {

        if (userDetails == null) return "redirect:/login";

        UserEntity user = userRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setNickname(nickname);
        user.setCountry(country);
        user.setDescription(description);

        if (avatarFile != null && !avatarFile.isEmpty()) {
            try {
                String uploadDir = "src/main/resources/static/uploads/avatars/";
                Files.createDirectories(Paths.get(uploadDir));

                // 🧹 Удаление старой аватарки (если была)
                if (user.getAvatarUrl() != null && user.getAvatarUrl().startsWith("/uploads/avatars/")) {
                    Path oldFilePath = Paths.get(uploadDir + user.getAvatarUrl().substring("/uploads/avatars/".length()));
                    Files.deleteIfExists(oldFilePath);
                }

                // 💾 Сохранение новой
                String filename = user.getUsername() + "_" + System.currentTimeMillis() + "_" + avatarFile.getOriginalFilename();
                Path filePath = Paths.get(uploadDir + filename);
                Files.write(filePath, avatarFile.getBytes());

                user.setAvatarUrl("/uploads/avatars/" + filename);

            } catch (IOException e) {
                throw new RuntimeException("Ошибка при загрузке файла", e);
            }
        }

        if (user.getRegistrationDate() == null)
            user.setRegistrationDate(LocalDateTime.now());

        if ("ADMIN".equalsIgnoreCase(user.getRole())) {
            user.setLevel(999);
        } else if (user.getLevel() == 0) {
            user.setLevel(1);
        }

        userRepository.save(user);
        return "redirect:/profile";
    }

    /*@GetMapping("/profile/profile")
    public String getProfile(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            String username = authentication.getName();
            Optional<UserEntity> optionalUser = userRepository.findByUsername(username);
            optionalUser.ifPresent(user -> model.addAttribute("user", user));
        }
        return "profile";
    }*/
}