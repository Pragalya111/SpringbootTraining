package com.example.featureflags;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class FeatureFlagController {
    private final FeatureFlagRepository repository;
    public FeatureFlagController(FeatureFlagRepository repository) { this.repository = repository; }

    @GetMapping("/")
    public String home(Model model) {
        var flags = repository.findAll();
        model.addAttribute("flags", flags);
        model.addAttribute("total", flags.size());
        model.addAttribute("enabled", flags.stream().filter(FeatureFlag::isEnabled).count());
        return "index";
    }

    @PostMapping("/add")
    public String add(@RequestParam String name, @RequestParam(defaultValue = "") String description,
                      @RequestParam(defaultValue = "false") boolean enabled) {
        if (!name.isBlank()) {
            FeatureFlag flag = new FeatureFlag();
            flag.setName(name);
            flag.setDescription(description);
            flag.setEnabled(enabled);
            repository.save(flag);
        }
        return "redirect:/";
    }

    @PostMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        repository.findById(id).ifPresent(flag -> {
            flag.setEnabled(!flag.isEnabled());
            repository.save(flag);
        });
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
