package ro.tm.dealer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// @Entity: clasa devine tabelul "dealer" în MySQL
@Entity
public class Dealer {

    // cheia primară, generată automat de MySQL (1, 2, 3...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // fiecare câmp devine o coloană
    private String name;
    private String city;
    private String address;
    private String phone;

    // getters și setters: Spring îi folosește ca să citească și să scrie câmpurile
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}