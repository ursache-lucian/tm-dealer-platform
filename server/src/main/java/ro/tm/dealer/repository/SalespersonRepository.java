package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tm.dealer.model.Salesperson;

public interface SalespersonRepository extends JpaRepository<Salesperson, Long> {
}