package pos_system.service;

import org.springframework.stereotype.Service;

import pos_system.dto.DashboardDTO;
import pos_system.repository.CustomerRepository;
import pos_system.repository.ProductRepository;
import pos_system.repository.SaleRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class DashboardService {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;
    private final SaleRepository saleRepository;

    public DashboardService(
            ProductRepository productRepository,
            CustomerRepository customerRepository,
            SaleRepository saleRepository) {

        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
        this.saleRepository = saleRepository;
    }

    public DashboardDTO getDashboardSummary() {

        // Total products
        long totalProducts =
                productRepository.count();

        // Total customers
        long totalCustomers =
                customerRepository.count();

        // Total sales/orders
        long totalSales =
                saleRepository.count();

        // Total revenue
        BigDecimal totalRevenue =
                saleRepository.getTotalRevenue();

        // Today's date range
        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay =
                today.atStartOfDay();

        LocalDateTime startOfTomorrow =
                today.plusDays(1).atStartOfDay();

        // Today's revenue
        BigDecimal todaySales =
                saleRepository.getTodayRevenue(
                        startOfDay,
                        startOfTomorrow
                );

        // Today's orders
        long todayOrders =
                saleRepository
                        .countBySaleDateGreaterThanEqualAndSaleDateLessThan(
                                startOfDay,
                                startOfTomorrow
                        );

        // Low stock products
        long lowStockProducts =
                productRepository.countByStockLessThan(10);

        return new DashboardDTO(
                totalProducts,
                totalCustomers,
                totalSales,
                totalRevenue,
                todaySales,
                todayOrders,
                lowStockProducts
        );
    }
}