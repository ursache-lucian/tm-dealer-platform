package ro.tm.dealer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ro.tm.dealer.model.TestDrive;
import ro.tm.dealer.repository.TestDriveRepository;

@RestController
@RequestMapping("/test-drives")
public class TestDriveController {

    private final TestDriveRepository testDriveRepository;

    public TestDriveController(TestDriveRepository testDriveRepository) {
        this.testDriveRepository = testDriveRepository;
    }

    // GET /test-drives: toate programările
    @GetMapping
    public List<TestDrive> getAll() {
        return testDriveRepository.findAll();
    }

    // GET /test-drives/5: o programare după id
    @GetMapping("/{id}")
    public TestDrive getById(@PathVariable Long id) {
        return testDriveRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // POST /test-drives: creează o programare
    @PostMapping
    public TestDrive create(@RequestBody TestDrive testDrive) {
        return testDriveRepository.save(testDrive);
    }

    // PUT /test-drives/5: modifică programarea
    @PutMapping("/{id}")
    public TestDrive update(@PathVariable Long id, @RequestBody TestDrive testDrive) {
        if (!testDriveRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        testDrive.setId(id);
        return testDriveRepository.save(testDrive);
    }

    // DELETE /test-drives/5: șterge programarea
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        testDriveRepository.deleteById(id);
    }
}