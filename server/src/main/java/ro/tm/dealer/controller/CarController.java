package ro.tm.dealer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ro.tm.dealer.model.Car;
import ro.tm.dealer.repository.CarRepository;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final CarRepository carRepository;

    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    // GET /cars: toate mașinile din stoc
    @GetMapping
    public List<Car> getAll() {
        return carRepository.findAll();
    }

    // GET /cars/5: o mașină după id
    @GetMapping("/{id}")
    public Car getById(@PathVariable Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // POST /cars: adaugă o mașină în stoc
    @PostMapping
    public Car create(@RequestBody Car car) {
        return carRepository.save(car);
    }

    // PUT /cars/5: modifică mașina
    @PutMapping("/{id}")
    public Car update(@PathVariable Long id, @RequestBody Car car) {
        if (!carRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        car.setId(id);
        return carRepository.save(car);
    }

    // DELETE /cars/5: șterge mașina
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        carRepository.deleteById(id);
    }
    // GET /cars/search?dealerId=1&modelId=2&maxPrice=30000: toate filtrele sunt opționale
    @GetMapping("/search")
    public List<Car> search(@RequestParam(required = false) Long dealerId,
                            @RequestParam(required = false) Long modelId,
                            @RequestParam(required = false) Double maxPrice) {
        return carRepository.search(dealerId, modelId, maxPrice);
    }
}