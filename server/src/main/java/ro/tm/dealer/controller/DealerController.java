package ro.tm.dealer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ro.tm.dealer.model.Dealer;
import ro.tm.dealer.repository.DealerRepository;

// @RestController: metodele returnează JSON; /dealers e adresa de bază
@RestController
@RequestMapping("/dealers")
public class DealerController {

    private final DealerRepository dealerRepository;

    // Spring îți dă repository-ul singur (dependency injection)
    public DealerController(DealerRepository dealerRepository) {
        this.dealerRepository = dealerRepository;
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