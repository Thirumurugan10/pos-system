package pos_system.dto;

import java.math.BigDecimal;

public class DashboardDTO {

    private long totalProducts;
    private long totalCustomers;
    private long totalSales;
    private BigDecimal totalRevenue;

    private BigDecimal todaySales;
    private long todayOrders;

    private long lowStockProducts;

    public DashboardDTO() {
    }

    public DashboardDTO(
            long totalProducts,
            long totalCustomers,
            long totalSales,
            BigDecimal totalRevenue,
            BigDecimal todaySales,
            long todayOrders,
            long lowStockProducts) {

        this.totalProducts = totalProducts;
        this.totalCustomers = totalCustomers;
        this.totalSales = totalSales;
        this.totalRevenue = totalRevenue;
        this.todaySales = todaySales;
        this.todayOrders = todayOrders;
        this.lowStockProducts = lowStockProducts;
    }

    public long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public long getTotalCustomers() {
        return totalCustomers;
    }

    public void setTotalCustomers(long totalCustomers) {
        this.totalCustomers = totalCustomers;
    }

    public long getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(long totalSales) {
        this.totalSales = totalSales;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public BigDecimal getTodaySales() {
        return todaySales;
    }

    public void setTodaySales(BigDecimal todaySales) {
        this.todaySales = todaySales;
    }

    public long getTodayOrders() {
        return todayOrders;
    }

    public void setTodayOrders(long todayOrders) {
        this.todayOrders = todayOrders;
    }

    public long getLowStockProducts() {
        return lowStockProducts;
    }

    public void setLowStockProducts(long lowStockProducts) {
        this.lowStockProducts = lowStockProducts;
    }
}