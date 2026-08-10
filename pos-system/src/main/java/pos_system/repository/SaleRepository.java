package pos_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pos_system.entity.Sale;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    List<Sale> findByCustomerId(Long customerId);

    Page<Sale> findAll(Pageable pageable);

    // Total revenue
    @Query("""
            SELECT COALESCE(SUM(s.totalAmount), 0)
            FROM Sale s
            """)
    BigDecimal getTotalRevenue();

    // Today's revenue
    @Query("""
            SELECT COALESCE(SUM(s.totalAmount), 0)
            FROM Sale s
            WHERE s.saleDate >= :start
            AND s.saleDate < :end
            """)
    BigDecimal getTodayRevenue(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    // Today's orders
    long countBySaleDateGreaterThanEqualAndSaleDateLessThan(
            LocalDateTime start,
            LocalDateTime end
    );
}