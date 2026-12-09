package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tm.dealer.model.Dealer;

// JpaRepository ne dă gratis save, findAll, findById, deleteById etc.
public interface DealerRepository extends JpaRepository<Dealer, Long> {
}