package ro.tm.dealer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ro.tm.dealer.model.Salesperson;
import ro.tm.dealer.repository.SalespersonRepository;

@RestController
@RequestMapping("/salespersons")
public class SalespersonController {

    private final SalespersonRepository salespersonRepository;

    public SalespersonController(SalespersonRepository salespersonRepository) {
        this.salespersonRepository = salespersonRepository;
    }

    // GET /salespersons: toți vânzătorii
    @GetMapping
    public List<Salesperson> getAll() {
        return salespersonRepository.findAll();
    }

    // GET /salespersons/5: un vânzător după id
    @GetMapping("/{id}")
    public Salesperson getById(@PathVariable Long id) {
        return salespersonRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // POST /salespersons: adaugă un vânzător
    @PostMapping
    public Salesperson create(@RequestBody Salesperson salesperson) {
        return salespersonRepository.save(salesperson);
    }

    // PUT /salespersons/5: modifică vânzătorul
    @PutMapping("/{id}")
    public Salesperson update(@PathVariable Long id, @RequestBody Salesperson salesperson) {
        if (!salespersonRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        salesperson.setId(id);
        return salespersonRepository.save(salesperson);
    }

    // DELETE /salespersons/5: șterge vânzătorul
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        salespersonRepository.deleteById(id);
    }
}