package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.tm.dealer.model.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}