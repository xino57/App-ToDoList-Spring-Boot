package fr.mns.springbootdemo.controller;

import fr.mns.springbootdemo.persistence.model.Task;
import fr.mns.springbootdemo.persistence.model.User;
import fr.mns.springbootdemo.persistence.repository.TaskRepository;
import fr.mns.springbootdemo.persistence.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskController(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @ModelAttribute("users")
    public List<User> usersModel() {
        return userRepository.findAll();
    }
    // <<<

    @GetMapping
    public String list(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "tasks";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("task", taskRepository.findById(id).orElse(null));
        return "task-detail";
    }

    @PostMapping
    public String create(@RequestParam String title,
                         @RequestParam(required = false) String description,
                         @RequestParam Long userId,
                         @RequestParam(required = false)
                         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate) {
        var user = userRepository.findById(userId).orElse(null);

        var t = new Task();
        t.setTitle(title);
        t.setDescription(description);
        t.setUser(user);
        t.setDueDate(dueDate);

        taskRepository.save(t);
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        taskRepository.deleteById(id);
        return "redirect:/tasks";
    }

    @PostMapping("/{id}/toggle")
    public String toggle(@PathVariable Long id, @RequestHeader(value = "Referer", required = false) String referer) {
        taskRepository.findById(id).ifPresent(t -> {
            t.setDone(!t.isDone());
            taskRepository.save(t);
        });

        if (referer != null && !referer.isBlank()) {
            return "redirect:" + referer;
        }
        return "redirect:/tasks";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam(required = false) String description,
                         @RequestParam Long userId,
                         @RequestParam(required = false)
                         @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate,
                         @RequestParam(required = false) Boolean done) {

        return taskRepository.findById(id)
                .map(t -> {
                    t.setTitle(title);
                    t.setDescription(description);
                    t.setDueDate(dueDate);
                    t.setDone(Boolean.TRUE.equals(done));
                    userRepository.findById(userId).ifPresent(t::setUser);
                    taskRepository.save(t);
                    return "redirect:/tasks/" + id;
                })
                .orElse("redirect:/tasks");
    }


    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var task = taskRepository.findById(id).orElse(null);
        if (task == null) return "redirect:/tasks";
        model.addAttribute("task", task);
        model.addAttribute("formTitle", "Modifier la tâche");
        model.addAttribute("formAction", "/tasks/" + id);
        return "task-form";
    }

}
