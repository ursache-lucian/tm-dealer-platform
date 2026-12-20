package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tm.dealer.model.TestDrive;

public interface TestDriveRepository extends JpaRepository<TestDrive, Long> {
}