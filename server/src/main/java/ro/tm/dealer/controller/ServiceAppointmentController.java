package ro.tm.dealer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ro.tm.dealer.model.ServiceAppointment;
import ro.tm.dealer.repository.ServiceAppointmentRepository;

@RestController
@RequestMapping("/service-appointments")
public class ServiceAppointmentController {

    private final ServiceAppointmentRepository serviceAppointmentRepository;

    public ServiceAppointmentController(ServiceAppointmentRepository serviceAppointmentRepository) {
        this.serviceAppointmentRepository = serviceAppointmentRepository;
    }

    // GET /service-appointments: toate programările la service
    @GetMapping
    public List<ServiceAppointment> getAll() {
        return serviceAppointmentRepository.findAll();
    }

    // GET /service-appointments/5: o programare după id
    @GetMapping("/{id}")
    public ServiceAppointment getById(@PathVariable Long id) {
        return serviceAppointmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // POST /service-appointments: creează o programare
    @PostMapping
    public ServiceAppointment create(@RequestBody ServiceAppointment appointment) {
        return serviceAppointmentRepository.save(appointment);
    }

    // PUT /service-appointments/5: modifică programarea
    @PutMapping("/{id}")
    public ServiceAppointment update(@PathVariable Long id, @RequestBody ServiceAppointment appointment) {
        if (!serviceAppointmentRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        appointment.setId(id);
        return serviceAppointmentRepository.save(appointment);
    }

    // DELETE /service-appointments/5: șterge programarea
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        serviceAppointmentRepository.deleteById(id);
    }
}