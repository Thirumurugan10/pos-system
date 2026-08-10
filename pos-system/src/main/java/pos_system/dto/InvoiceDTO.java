package pos_system.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import pos_system.enums.PaymentMethod;

public class InvoiceDTO {

    private String invoiceNumber;
    private Long saleId;
    private Long customerId;
    private String customerName;
    private PaymentMethod paymentMethod;
    private LocalDateTime saleDate;
    private BigDecimal totalAmount;
    private List<SaleItemResponseDTO> items;

    // Default constructor
    public InvoiceDTO() {
    }

    // Parameterized constructor
    public InvoiceDTO(
            String invoiceNumber,
            Long saleId,
            Long customerId,
            String customerName,
            PaymentMethod paymentMethod,
            LocalDateTime saleDate,
            BigDecimal totalAmount,
            List<SaleItemResponseDTO> items) {

        this.invoiceNumber = invoiceNumber;
        this.saleId = saleId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.paymentMethod = paymentMethod;
        this.saleDate = saleDate;
        this.totalAmount = totalAmount;
        this.items = items;
    }

    // Invoice Number
    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    // Sale ID
    public Long getSaleId() {
        return saleId;
    }

    public void setSaleId(Long saleId) {
        this.saleId = saleId;
    }

    // Customer ID
    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    // Customer Name
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    // Payment Method
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    // Sale Date
    public LocalDateTime getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDateTime saleDate) {
        this.saleDate = saleDate;
    }

    // Total Amount
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    // Items
    public List<SaleItemResponseDTO> getItems() {
        return items;
    }

    public void setItems(List<SaleItemResponseDTO> items) {
        this.items = items;
    }
}