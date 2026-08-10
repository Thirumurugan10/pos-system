package pos_system.controller;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import pos_system.dto.CustomerDTO;
import pos_system.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // GET ALL CUSTOMERS
    @GetMapping
    public List<CustomerDTO> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // GET CUSTOMER BY ID
    @GetMapping("/{id}")
    public CustomerDTO getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    // ADD CUSTOMER
    @PostMapping
    public CustomerDTO addCustomer(
            @Valid @RequestBody CustomerDTO customerDTO) {

        return customerService.addCustomer(customerDTO);
    }

    // UPDATE CUSTOMER
    @PutMapping("/{id}")
    public CustomerDTO updateCustomer(
            @PathVariable Long id,
            @Valid @RequestBody CustomerDTO customerDTO) {

        return customerService.updateCustomer(id, customerDTO);
    }

    // DELETE CUSTOMER
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {

        customerService.deleteCustomer(id);

        return "Customer deleted successfully";
    }

    // SEARCH CUSTOMERS BY NAME
    @GetMapping("/search")
    public List<CustomerDTO> searchCustomers(
            @RequestParam String name) {

        return customerService.searchCustomers(name);
    }
}