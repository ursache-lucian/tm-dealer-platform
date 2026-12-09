package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tm.dealer.model.CarModel;

public interface CarModelRepository extends JpaRepository<CarModel, Long> {
}