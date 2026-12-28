package ro.tm.dealer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ro.tm.dealer.model.PurchaseOrder;

public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {

    // query propriu: câte comenzi au fost făcute pentru mașinile unui dealer
    @Query("SELECT COUNT(o) FROM PurchaseOrder o WHERE o.car.dealer.id = :dealerId")
    long countByDealer(@Param("dealerId") Long dealerId);

    // query propriu: suma comenzilor unui dealer, fără cele anulate (0.0 dacă nu există)
    @Query("SELECT COALESCE(SUM(o.totalPrice), 0.0) FROM PurchaseOrder o "
            + "WHERE o.car.dealer.id = :dealerId AND o.status <> 'CANCELLED'")
    double revenueByDealer(@Param("dealerId") Long dealerId);
}