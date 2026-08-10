package pos_system.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import pos_system.dto.SaleRequestDTO;
import pos_system.dto.SaleResponseDTO;
import pos_system.service.SaleService;

import java.util.List;

@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    // =========================================================
    // CREATE SALE
    // =========================================================

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SaleResponseDTO createSale(
            @Valid @RequestBody SaleRequestDTO request) {

        return saleService.createSale(request);
    }


    // =========================================================
    // GET ALL SALES
    // =========================================================

    @GetMapping
    public List<SaleResponseDTO> getAllSales() {

        return saleService.getAllSales();
    }


    // =========================================================
    // GET SALE BY ID
    // =========================================================

    @GetMapping("/{id}")
    public SaleResponseDTO getSaleById(
            @PathVariable Long id) {

        return saleService.getSaleById(id);
    }


    // =========================================================
    // GET SALES BY CUSTOMER
    // =========================================================

    @GetMapping("/customer/{customerId}")
    public List<SaleResponseDTO> getSalesByCustomer(
            @PathVariable Long customerId) {

        return saleService.getSalesByCustomer(customerId);
    }


    // =========================================================
    // GET SALES WITH PAGINATION
    // =========================================================

    @GetMapping("/page")
    public Page<SaleResponseDTO> getSalesPage(
            Pageable pageable) {

        return saleService.getSalesPage(pageable);
    }
}