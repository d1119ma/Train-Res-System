package com.mycompany.engg;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SystemController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String name,
            Model model) {

        // قيم افتراضية عشان ما يصير Error
        if (role == null) {
            role = "passenger";
        }

        if (name == null) {
            name = "Guest";
        }

        model.addAttribute("role", role);
        model.addAttribute("name", name);

        return "dashboard";
    }

    @GetMapping("/scheduling")
    public String scheduling() {
        return "scheduling";
    }

    @GetMapping("/analytics")
    public String analytics() {
        return "analytics";
    }
}