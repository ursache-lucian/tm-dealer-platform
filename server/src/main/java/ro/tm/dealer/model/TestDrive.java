package ro.tm.dealer.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

// tabelul "test_drive": programarea unui client la un test drive
@Entity
public class TestDrive {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // data și ora programării, în formatul 2026-12-20T10:00:00
    private LocalDateTime scheduledAt;

    // SCHEDULED, COMPLETED sau CANCELLED
    private String status = "SCHEDULED";

    // relații: cine, ce mașină și cu ce vânzător
    @ManyToOne
    private Customer customer;

    @ManyToOne
    private Car car;

    @ManyToOne
    private Salesperson salesperson;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Car getCar() { return car; }
    public void setCar(Car car) { this.car = car; }

    public Salesperson getSalesperson() { return salesperson; }
    public void setSalesperson(Salesperson salesperson) { this.salesperson = salesperson; }
}