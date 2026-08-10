package pos_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pos_system.entity.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Search products by name
    List<Product> findByNameContainingIgnoreCase(String name);

    // Find products by category
    List<Product> findByCategoryIgnoreCase(String category);

    // Find products with stock less than or equal to a value
    List<Product> findByStockLessThanEqual(Integer stock);

    long countByStockLessThan(Integer stock);

    List<Product> findByStockLessThan(Integer stock);
}