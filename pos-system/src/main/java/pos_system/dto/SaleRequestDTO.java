package pos_system.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import pos_system.enums.PaymentMethod;

import java.util.List;

public class SaleRequestDTO {

    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Payment method is required")
    private PaymentMethod paymentMethod;

    @NotEmpty(message = "Sale must contain at least one product")
    @Valid
    private List<SaleItemRequestDTO> items;

    public SaleRequestDTO() {
    }

    public SaleRequestDTO(
            Long customerId,
            PaymentMethod paymentMethod,
            List<SaleItemRequestDTO> items) {

        this.customerId = customerId;
        this.paymentMethod = paymentMethod;
        this.items = items;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public List<SaleItemRequestDTO> getItems() {
        return items;
    }

    public void setItems(List<SaleItemRequestDTO> items) {
        this.items = items;
    }
}