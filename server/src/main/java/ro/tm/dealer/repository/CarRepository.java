package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tm.dealer.model.Car;

public interface CarRepository extends JpaRepository<Car, Long> {
}