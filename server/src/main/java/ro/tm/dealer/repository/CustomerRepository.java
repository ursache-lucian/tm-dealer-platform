package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tm.dealer.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}