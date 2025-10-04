package fr.mns.springbootdemo.controller;

import fr.mns.springbootdemo.persistence.model.User;
import fr.mns.springbootdemo.persistence.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        var user = userRepository.findById(id).orElse(null);
        model.addAttribute("user", user);
        return "user-detail";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("formTitle", "Créer un utilisateur");
        model.addAttribute("formAction", "/users");
        return "user-form";
    }

    @PostMapping
    public String create(@ModelAttribute User user) {
        userRepository.save(user);
        return "redirect:/users";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var user = userRepository.findById(id).orElse(null);
        if (user == null) return "redirect:/users";
        model.addAttribute("user", user);
        model.addAttribute("formTitle", "Modifier l'utilisateur");
        model.addAttribute("formAction", "/users/" + id);
        return "user-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute User form) {
        return userRepository.findById(id)
                .map(u -> {
                    u.setUsername(form.getUsername());
                    u.setFullName(form.getFullName());
                    userRepository.save(u);
                    return "redirect:/users/" + id;
                })
                .orElse("redirect:/users");
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/users";
    }
}
