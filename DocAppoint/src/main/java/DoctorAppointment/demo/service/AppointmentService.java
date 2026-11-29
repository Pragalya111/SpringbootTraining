package DoctorAppointment.demo.service;

import DoctorAppointment.demo.entity.Appointment;
import DoctorAppointment.demo.entity.Doctor;
import DoctorAppointment.demo.entity.Patient;
import DoctorAppointment.demo.repository.AppointmentRepository;
import DoctorAppointment.demo.repository.DoctorRepository;
import DoctorAppointment.demo.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentService {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    public AppointmentService(DoctorRepository doctorRepository,
                              PatientRepository patientRepository,
                              AppointmentRepository appointmentRepository) {
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAllByOrderByAppointmentDateAscAppointmentTimeAsc();
    }

    /** Throws IllegalArgumentException with a user-friendly message if booking is not possible. */
    public Appointment bookAppointment(String name, String email, String phone, Long doctorId,
                                       LocalDate date, LocalTime time, String reason) {

        if (isBlank(name) || isBlank(email) || isBlank(phone) || doctorId == null
                || date == null || time == null) {
            throw new IllegalArgumentException("Please fill in all required fields.");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Appointment date cannot be in the past.");
        }

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Selected doctor does not exist."));

        if (appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTime(doctorId, date, time)) {
            throw new IllegalArgumentException(
                    "Sorry, this time slot is already booked for " + doctor.getName() + ". Please choose another time.");
        }

        Patient patient = patientRepository.findFirstByEmail(email.trim())
                .orElseGet(() -> new Patient());
        patient.setName(name.trim());
        patient.setEmail(email.trim());
        patient.setPhone(phone.trim());
        patient = patientRepository.save(patient);

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(date);
        appointment.setAppointmentTime(time);
        appointment.setReason(reason == null ? "" : reason.trim());
        return appointmentRepository.save(appointment);
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
