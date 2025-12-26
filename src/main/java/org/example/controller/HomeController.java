    package org.example.controller;

    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;

    @Controller
    public class HomeController {

        @GetMapping("/home")
        public String home(Model model) {
            model.addAttribute("topics", new String[]{
                    "history", "people", "projects", "gallery", "artifacts"
            });
            return "home";
        }

        @GetMapping("/page/{topic}")
        public String showTopic(@PathVariable String topic, Model model) {
            switch (topic) {
                case "history" -> model.addAttribute("title", "История FEMKA33");
                case "people" -> model.addAttribute("title", "Люди FEMKA33");
                case "projects" -> model.addAttribute("title", "Проекты");
                case "gallery" -> model.addAttribute("title", "Фотоархив");
                case "artifacts" -> model.addAttribute("title", "Артефакты FEMKA33");
                default -> model.addAttribute("title", "WikiFEMKA33");
            }
            model.addAttribute("topic", topic);
            return "topic";
        }

        @GetMapping("/page/links")
        public String links() {
            return "links";
        }

        @GetMapping("/page/about")
        public String about() {
            return "about";
        }
    }