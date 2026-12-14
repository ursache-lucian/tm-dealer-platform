package ro.tm.dealer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

// tabelul "car": o mașină fizică din stoc, cu serie (VIN), la un anumit dealer
@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vin;
    private String color;
    private int productionYear;
    private double price;

    // AVAILABLE, RESERVED sau SOLD; o mașină nouă e disponibilă implicit
    private String status = "AVAILABLE";

    // relație: multe mașini au același model; în tabel apare coloana car_model_id (cheie străină)
    @ManyToOne
    private CarModel carModel;

    // relație: multe mașini sunt la același dealer; coloana dealer_id
    @ManyToOne
    private Dealer dealer;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVin() { return vin; }
    public void setVin(String vin) { this.vin = vin; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getProductionYear() { return productionYear; }
    public void setProductionYear(int productionYear) { this.productionYear = productionYear; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public CarModel getCarModel() { return carModel; }
    public void setCarModel(CarModel carModel) { this.carModel = carModel; }

    public Dealer getDealer() { return dealer; }
    public void setDealer(Dealer dealer) { this.dealer = dealer; }
}