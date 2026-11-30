package TaskManagement.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        model.addAttribute("task", new Task());
        return "index";
    }

    @PostMapping("/tasks")
    public String addTask(@ModelAttribute Task task, RedirectAttributes redirectAttributes) {
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Task title is required.");
            return "redirect:/";
        }

        task.setTitle(task.getTitle().trim());
        if (task.getPriority() == null || task.getPriority().isBlank()) {
            task.setPriority("Medium");
        }
        task.setStatus("Pending");
        taskRepository.save(task);

        redirectAttributes.addFlashAttribute("message", "Task added successfully.");
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/complete")
    public String completeTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        taskRepository.findById(id).ifPresent(task -> {
            task.setStatus("Completed");
            taskRepository.save(task);
        });
        redirectAttributes.addFlashAttribute("message", "Task status updated.");
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        taskRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Task deleted.");
        return "redirect:/";
    }
}
