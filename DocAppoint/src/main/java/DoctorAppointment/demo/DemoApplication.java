package DoctorAppointment.demo;

import DoctorAppointment.demo.entity.Doctor;
import DoctorAppointment.demo.repository.DoctorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner loadDoctors(DoctorRepository doctorRepository) {
        return args -> {
            if (doctorRepository.count() == 0) {
                doctorRepository.save(new Doctor("Dr. Arun", "Cardiologist", "10:00 AM - 1:00 PM"));
                doctorRepository.save(new Doctor("Dr. Priya", "Dermatologist", "2:00 PM - 5:00 PM"));
                doctorRepository.save(new Doctor("Dr. Karthik", "General Physician", "9:00 AM - 5:00 PM"));
            }
        };
    }
}
