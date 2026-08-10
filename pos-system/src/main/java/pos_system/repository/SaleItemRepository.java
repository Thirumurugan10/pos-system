package pos_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pos_system.entity.SaleItem;

public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {
}