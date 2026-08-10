package pos_system.service;

import org.springframework.stereotype.Service;

import pos_system.dto.InvoiceDTO;
import pos_system.dto.SaleItemResponseDTO;
import pos_system.dto.SaleResponseDTO;
import pos_system.exception.SaleNotFoundException;
import pos_system.entity.Sale;
import pos_system.repository.SaleRepository;

import java.util.List;

@Service
public class InvoiceService {

    private final SaleRepository saleRepository;

    public InvoiceService(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    public InvoiceDTO getInvoice(Long saleId) {

        // Find sale
        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() ->
                        new SaleNotFoundException(
                                "Sale not found with id: " + saleId
                        )
                );

        // Convert sale items
        List<SaleItemResponseDTO> items =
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

        // Create Invoice DTO
        InvoiceDTO invoice = new InvoiceDTO();

        invoice.setInvoiceNumber(
                "INV-" + sale.getId()
        );

        invoice.setSaleId(
                sale.getId()
        );

        invoice.setCustomerId(
                sale.getCustomer().getId()
        );

        invoice.setCustomerName(
                sale.getCustomer().getName()
        );

        invoice.setPaymentMethod(
                sale.getPaymentMethod()
        );

        invoice.setSaleDate(
                sale.getSaleDate()
        );

        invoice.setTotalAmount(
                sale.getTotalAmount()
        );

        invoice.setItems(items);

        return invoice;
    }
}