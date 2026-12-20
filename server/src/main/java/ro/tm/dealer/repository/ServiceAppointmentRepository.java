package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tm.dealer.model.ServiceAppointment;

public interface ServiceAppointmentRepository extends JpaRepository<ServiceAppointment, Long> {
}