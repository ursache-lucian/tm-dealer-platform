package ro.tm.dealer.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import ro.tm.dealer.model.PurchaseOrder;
import ro.tm.dealer.repository.PurchaseOrderRepository;

@RestController
@RequestMapping("/purchase-orders")
public class PurchaseOrderController {

    private final PurchaseOrderRepository purchaseOrderRepository;

    public PurchaseOrderController(PurchaseOrderRepository purchaseOrderRepository) {
        this.purchaseOrderRepository = purchaseOrderRepository;
    }

    // GET /purchase-orders: toate comenzile
    @GetMapping
    public List<PurchaseOrder> getAll() {
        return purchaseOrderRepository.findAll();
    }

    // GET /purchase-orders/5: o comandă după id
    @GetMapping("/{id}")
    public PurchaseOrder getById(@PathVariable Long id) {
        return purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    // POST /purchase-orders: creează o comandă
    @PostMapping
    public PurchaseOrder create(@RequestBody PurchaseOrder order) {
        return purchaseOrderRepository.save(order);
    }

    // PUT /purchase-orders/5: modifică comanda
    @PutMapping("/{id}")
    public PurchaseOrder update(@PathVariable Long id, @RequestBody PurchaseOrder order) {
        if (!purchaseOrderRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        order.setId(id);
        return purchaseOrderRepository.save(order);
    }

    // DELETE /purchase-orders/5: șterge comanda
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        purchaseOrderRepository.deleteById(id);
    }
}