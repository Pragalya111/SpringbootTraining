package DoctorAppointment.demo.controller;

import DoctorAppointment.demo.entity.Appointment;
import DoctorAppointment.demo.service.AppointmentService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/doctors")
    public String doctors(Model model) {
        model.addAttribute("doctors", service.getAllDoctors());
        return "doctors";
    }

    @GetMapping("/book")
    public String bookForm(@RequestParam(required = false) Long doctorId, Model model) {
        model.addAttribute("doctors", service.getAllDoctors());
        model.addAttribute("selectedDoctorId", doctorId);
        model.addAttribute("today", LocalDate.now());
        return "book-appointment";
    }

    @PostMapping("/book")
    public String book(@RequestParam String name,
                       @RequestParam String email,
                       @RequestParam String phone,
                       @RequestParam(required = false) Long doctorId,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
                       @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime time,
                       @RequestParam(required = false) String reason,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        try {
            Appointment appointment = service.bookAppointment(name, email, phone, doctorId, date, time, reason);
            redirectAttributes.addFlashAttribute("appointment", appointment);
            return "redirect:/success";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("doctors", service.getAllDoctors());
            model.addAttribute("selectedDoctorId", doctorId);
            model.addAttribute("today", LocalDate.now());
            model.addAttribute("name", name);
            model.addAttribute("email", email);
            model.addAttribute("phone", phone);
            model.addAttribute("date", date);
            model.addAttribute("time", time);
            model.addAttribute("reason", reason);
            return "book-appointment";
        }
    }

    @GetMapping("/success")
    public String success(Model model) {
        if (!model.containsAttribute("appointment")) {
            return "redirect:/";
        }
        return "success";
    }

    @GetMapping("/appointments")
    public String appointments(Model model) {
        model.addAttribute("appointments", service.getAllAppointments());
        return "appointments";
    }
}
