package pos_system.service;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;

import org.springframework.stereotype.Service;

import pos_system.dto.InvoiceDTO;
import pos_system.dto.SaleItemResponseDTO;

import java.io.ByteArrayOutputStream;

@Service
public class InvoicePdfService {

    private final InvoiceService invoiceService;

    public InvoicePdfService(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    public byte[] generateInvoicePdf(Long saleId) {

        InvoiceDTO invoice = invoiceService.getInvoice(saleId);

        ByteArrayOutputStream outputStream =
                new ByteArrayOutputStream();

        PdfWriter writer =
                new PdfWriter(outputStream);

        PdfDocument pdf =
                new PdfDocument(writer);

        Document document =
                new Document(pdf);

        // Store name
        Paragraph title =
                new Paragraph("POS SYSTEM")
                        .setBold()
                        .setFontSize(20)
                        .setTextAlignment(TextAlignment.CENTER);

        document.add(title);

        document.add(
                new Paragraph("================================")
        );

        // Invoice details
        document.add(
                new Paragraph(
                        "Invoice Number: "
                                + invoice.getInvoiceNumber()
                )
        );

        document.add(
                new Paragraph(
                        "Customer: "
                                + invoice.getCustomerName()
                )
        );

        document.add(
                new Paragraph(
                        "Payment: "
                                + invoice.getPaymentMethod()
                )
        );

        document.add(
                new Paragraph(
                        "Date: "
                                + invoice.getSaleDate()
                )
        );

        document.add(
                new Paragraph(" ")
        );

        // Table
        Table table = new Table(5);

        table.addHeaderCell("Product");
        table.addHeaderCell("Qty");
        table.addHeaderCell("Price");
        table.addHeaderCell("Subtotal");
        table.addHeaderCell("Total");

        for (SaleItemResponseDTO item :
                invoice.getItems()) {

            table.addCell(
                    item.getProductName()
            );

            table.addCell(
                    String.valueOf(
                            item.getQuantity()
                    )
            );

            table.addCell(
                    "Rs. "
                            + item.getPrice()
            );

            table.addCell(
                    "Rs. "
                            + item.getSubtotal()
            );

            table.addCell(
                    "Rs. "
                            + item.getSubtotal()
            );
        }

        document.add(table);

        document.add(
                new Paragraph(" ")
        );

        // Total
        Paragraph total =
                new Paragraph(
                        "TOTAL: Rs. "
                                + invoice.getTotalAmount()
                )
                        .setBold()
                        .setFontSize(16)
                        .setTextAlignment(
                                TextAlignment.RIGHT
                        );

        document.add(total);

        document.add(
                new Paragraph(" ")
        );

        Paragraph thankYou =
                new Paragraph("Thank You!")
                        .setBold()
                        .setTextAlignment(
                                TextAlignment.CENTER
                        );

        document.add(thankYou);

        document.close();

        return outputStream.toByteArray();
    }
}