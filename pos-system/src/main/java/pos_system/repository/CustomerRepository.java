package pos_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pos_system.entity.Customer;

import java.util.List;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    List<Customer> findByNameContainingIgnoreCase(String name);
}