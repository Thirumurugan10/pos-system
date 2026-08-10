package pos_system.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pos_system.dto.SaleItemRequestDTO;
import pos_system.dto.SaleItemResponseDTO;
import pos_system.dto.SaleRequestDTO;
import pos_system.dto.SaleResponseDTO;

import pos_system.entity.Customer;
import pos_system.entity.Product;
import pos_system.entity.Sale;
import pos_system.entity.SaleItem;

import pos_system.exception.CustomerNotFoundException;
import pos_system.exception.ProductNotFoundException;
import pos_system.exception.InsufficientStockException;
import pos_system.exception.SaleNotFoundException;

import pos_system.repository.CustomerRepository;
import pos_system.repository.ProductRepository;
import pos_system.repository.SaleRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public SaleService(
            SaleRepository saleRepository,
            CustomerRepository customerRepository,
            ProductRepository productRepository) {

        this.saleRepository = saleRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    // =========================================================
    // CREATE SALE
    // =========================================================

    @Transactional
    public SaleResponseDTO createSale(SaleRequestDTO request) {

        // 1. Find customer
        Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: "
                                        + request.getCustomerId()
                        )
                );

        // 2. Create Sale
        Sale sale = new Sale();

        sale.setCustomer(customer);
        sale.setPaymentMethod(request.getPaymentMethod());
        sale.setSaleDate(LocalDateTime.now());

        BigDecimal totalAmount = BigDecimal.ZERO;

        List<SaleItem> saleItems = new ArrayList<>();

        // 3. Process each product
        for (SaleItemRequestDTO itemRequest : request.getItems()) {

            // Find product
            Product product = productRepository
                    .findById(itemRequest.getProductId())
                    .orElseThrow(() ->
                            new ProductNotFoundException(
                                    "Product not found with id: "
                                            + itemRequest.getProductId()
                            )
                    );

            // 4. Check stock
            if (product.getStock() < itemRequest.getQuantity()) {

                throw new InsufficientStockException(
                        "Insufficient stock for product: "
                                + product.getName()
                                + ". Available stock: "
                                + product.getStock()
                );
            }

            // 5. Get price from database
            BigDecimal price = product.getPrice();

            // 6. Calculate subtotal
            BigDecimal subtotal = price.multiply(
                    BigDecimal.valueOf(
                            itemRequest.getQuantity()
                    )
            );

            // 7. Create SaleItem
            SaleItem saleItem = new SaleItem();

            saleItem.setSale(sale);
            saleItem.setProduct(product);
            saleItem.setQuantity(itemRequest.getQuantity());
            saleItem.setPrice(price);
            saleItem.setSubtotal(subtotal);

            saleItems.add(saleItem);

            // 8. Add subtotal to total
            totalAmount = totalAmount.add(subtotal);

            // 9. Reduce product stock
            product.setStock(
                    product.getStock()
                            - itemRequest.getQuantity()
            );

            productRepository.save(product);
        }

        // 10. Set total amount
        sale.setTotalAmount(totalAmount);

        // 11. Attach sale items
        sale.setItems(saleItems);

        // 12. Save sale
        Sale savedSale = saleRepository.save(sale);

        // 13. Convert to response
        return convertToResponse(savedSale);
    }


    // =========================================================
    // GET ALL SALES
    // =========================================================

    public List<SaleResponseDTO> getAllSales() {

        return saleRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =========================================================
    // GET SALE BY ID
    // =========================================================

    public SaleResponseDTO getSaleById(Long id) {

        Sale sale = saleRepository.findById(id)
                .orElseThrow(() ->
                        new SaleNotFoundException(
                                "Sale not found with id: " + id
                        )
                );

        return convertToResponse(sale);
    }


    // =========================================================
    // GET SALES BY CUSTOMER
    // =========================================================

    public List<SaleResponseDTO> getSalesByCustomer(
            Long customerId) {

        // Check customer exists
        customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with id: "
                                        + customerId
                        )
                );

        return saleRepository
                .findByCustomerId(customerId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }


    // =========================================================
    // GET SALES WITH PAGINATION
    // =========================================================

    public Page<SaleResponseDTO> getSalesPage(
            Pageable pageable) {

        return saleRepository
                .findAll(pageable)
                .map(this::convertToResponse);
    }


    // =========================================================
    // CONVERT SALE ENTITY TO RESPONSE DTO
    // =========================================================

    private SaleResponseDTO convertToResponse(Sale sale) {

        List<SaleItemResponseDTO> itemResponses =
                sale.getItems()
                        .stream()
                        .map(item ->
                                new SaleItemResponseDTO(
                                        item.getProduct().getId(),
                                        item.getProduct().getName(),
                                        item.getQuantity(),
                                        item.getPrice(),
                                        item.getSubtotal()
                                )
                        )
                        .toList();

        return new SaleResponseDTO(
                sale.getId(),
                sale.getCustomer().getId(),
                sale.getCustomer().getName(),
                sale.getPaymentMethod(),
                sale.getSaleDate(),
                sale.getTotalAmount(),
                itemResponses
        );
    }
}