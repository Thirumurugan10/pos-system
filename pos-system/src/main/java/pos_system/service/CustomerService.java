package pos_system.service;

import org.springframework.stereotype.Service;
import pos_system.dto.CustomerDTO;
import pos_system.entity.Customer;
import pos_system.exception.CustomerNotFoundException;
import pos_system.repository.CustomerRepository;
import pos_system.util.CustomerMapper;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // GET ALL CUSTOMERS
    public List<CustomerDTO> getAllCustomers() {

        return customerRepository.findAll()
                .stream()
                .map(CustomerMapper::toDTO)
                .toList();
    }

    // GET CUSTOMER BY ID
    public CustomerDTO getCustomerById(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: " + id
                        ));

        return CustomerMapper.toDTO(customer);
    }

    // ADD CUSTOMER
    public CustomerDTO addCustomer(CustomerDTO customerDTO) {

        Customer customer = CustomerMapper.toEntity(customerDTO);

        Customer savedCustomer = customerRepository.save(customer);

        return CustomerMapper.toDTO(savedCustomer);
    }

    // UPDATE CUSTOMER
    public CustomerDTO updateCustomer(
            Long id,
            CustomerDTO customerDTO) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: " + id
                        ));

        customer.setName(customerDTO.getName());
        customer.setPhone(customerDTO.getPhone());
        customer.setEmail(customerDTO.getEmail());

        Customer updatedCustomer =
                customerRepository.save(customer);

        return CustomerMapper.toDTO(updatedCustomer);
    }

    // DELETE CUSTOMER
    public void deleteCustomer(Long id) {

        Customer customer = customerRepository.findById(id)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: " + id
                        ));

        customerRepository.delete(customer);
    }

    // SEARCH CUSTOMERS BY NAME
    public List<CustomerDTO> searchCustomers(String name) {

        return customerRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(CustomerMapper::toDTO)
                .toList();
    }
}