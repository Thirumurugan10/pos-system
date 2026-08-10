package pos_system.util;

import pos_system.dto.CustomerDTO;
import pos_system.entity.Customer;

public class CustomerMapper {

    public static Customer toEntity(CustomerDTO dto) {

        Customer customer = new Customer();

        customer.setName(dto.getName());
        customer.setPhone(dto.getPhone());
        customer.setEmail(dto.getEmail());

        return customer;
    }

    public static CustomerDTO toDTO(Customer customer) {

        return new CustomerDTO(
                customer.getName(),
                customer.getPhone(),
                customer.getEmail()
        );
    }
}