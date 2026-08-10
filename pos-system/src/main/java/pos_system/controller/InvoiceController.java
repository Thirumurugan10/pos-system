package pos_system.controller;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import pos_system.dto.InvoiceDTO;
import pos_system.service.InvoicePdfService;
import pos_system.service.InvoiceService;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;
    private final InvoicePdfService invoicePdfService;

    public InvoiceController(
            InvoiceService invoiceService,
            InvoicePdfService invoicePdfService) {

        this.invoiceService = invoiceService;
        this.invoicePdfService = invoicePdfService;
    }

    // GET INVOICE DETAILS
    @GetMapping("/{saleId}")
    public InvoiceDTO getInvoice(
            @PathVariable Long saleId) {

        return invoiceService.getInvoice(saleId);
    }

    // GENERATE PDF INVOICE
    @GetMapping("/{saleId}/pdf")
    public ResponseEntity<byte[]> generateInvoicePdf(
            @PathVariable Long saleId) {

        byte[] pdf =
                invoicePdfService.generateInvoicePdf(saleId);

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_PDF
        );

        headers.setContentDisposition(
                ContentDisposition
                        .attachment()
                        .filename("invoice-" + saleId + ".pdf")
                        .build()
        );

        return ResponseEntity
                .ok()
                .headers(headers)
                .body(pdf);
    }
}