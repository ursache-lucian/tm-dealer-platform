package ro.tm.dealer.controller;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ro.tm.dealer.model.Dealer;
import ro.tm.dealer.repository.CarRepository;
import ro.tm.dealer.repository.DealerRepository;
import ro.tm.dealer.repository.PurchaseOrderRepository;

// @RestController: metodele returnează JSON; /dealers e adresa de bază
@RestController
@RequestMapping("/dealers")
public class DealerController {

    private final DealerRepository dealerRepository;
    private final CarRepository carRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;

    // Spring îți dă repository-urile singur (dependency injection)
    public DealerController(DealerRepository dealerRepository,
                            CarRepository carRepository,
                            PurchaseOrderRepository purchaseOrderRepository) {
        this.dealerRepository = dealerRepository;
        this.carRepository = carRepository;
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    // GET /dealers: toți dealerii
    @GetMapping
    public List<Dealer> getAll() {
        return dealerRepository.findAll();
    }

    // GET /dealers/5: un dealer după id, sau eroarea 404 dacă nu există
    @GetMapping("/{id}")
    public Dealer getById(@PathVariable Long id) {
        return dealerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // GET /dealers/5/stats: statistici pentru un dealer
    @GetMapping("/{id}/stats")
    public Map<String, Object> getStats(@PathVariable Long id) {
        if (!dealerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        // LinkedHashMap păstrează ordinea în care adăugăm cheile
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("availableCars", carRepository.countByDealerIdAndStatus(id, "AVAILABLE"));
        stats.put("soldCars", carRepository.countByDealerIdAndStatus(id, "SOLD"));
        stats.put("orders", purchaseOrderRepository.countByDealer(id));
        stats.put("revenue", purchaseOrderRepository.revenueByDealer(id));
        return stats;
    }

    // POST /dealers: creează un dealer din JSON-ul trimis
    @PostMapping
    public Dealer create(@RequestBody Dealer dealer) {
        return dealerRepository.save(dealer);
    }

    // PUT /dealers/5: modifică dealerul cu acel id
    @PutMapping("/{id}")
    public Dealer update(@PathVariable Long id, @RequestBody Dealer dealer) {
        if (!dealerRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        dealer.setId(id);
        return dealerRepository.save(dealer);
    }

    // DELETE /dealers/5: șterge dealerul
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        dealerRepository.deleteById(id);
    }
}