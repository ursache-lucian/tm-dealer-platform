package ro.tm.dealer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ro.tm.dealer.model.CarModel;
import ro.tm.dealer.repository.CarModelRepository;

@RestController
@RequestMapping("/car-models")
public class CarModelController {

    private final CarModelRepository carModelRepository;

    public CarModelController(CarModelRepository carModelRepository) {
        this.carModelRepository = carModelRepository;
    }

    // GET /car-models: toate modelele
    @GetMapping
    public List<CarModel> getAll() {
        return carModelRepository.findAll();
    }

    // GET /car-models/5: un model după id
    @GetMapping("/{id}")
    public CarModel getById(@PathVariable Long id) {
        return carModelRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // POST /car-models: adaugă un model
    @PostMapping
    public CarModel create(@RequestBody CarModel carModel) {
        return carModelRepository.save(carModel);
    }

    // PUT /car-models/5: modifică modelul
    @PutMapping("/{id}")
    public CarModel update(@PathVariable Long id, @RequestBody CarModel carModel) {
        if (!carModelRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        carModel.setId(id);
        return carModelRepository.save(carModel);
    }

    // DELETE /car-models/5: șterge modelul
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        carModelRepository.deleteById(id);
    }
}