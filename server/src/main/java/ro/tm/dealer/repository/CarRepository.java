package ro.tm.dealer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ro.tm.dealer.model.Car;

public interface CarRepository extends JpaRepository<Car, Long> {

    // query propriu: doar mașinile disponibile; un filtru lăsat gol (null) se ignoră
    @Query("SELECT c FROM Car c WHERE c.status = 'AVAILABLE' "
            + "AND (:dealerId IS NULL OR c.dealer.id = :dealerId) "
            + "AND (:modelId IS NULL OR c.carModel.id = :modelId) "
            + "AND (:maxPrice IS NULL OR c.price <= :maxPrice)")
    List<Car> search(@Param("dealerId") Long dealerId,
                     @Param("modelId") Long modelId,
                     @Param("maxPrice") Double maxPrice);
    // numără mașinile unui dealer după status (Spring generează query-ul din nume)
    long countByDealerIdAndStatus(Long dealerId, String status);
}