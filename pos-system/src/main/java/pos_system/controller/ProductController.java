package pos_system.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import pos_system.dto.ProductDTO;
import pos_system.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET ALL PRODUCTS
    @GetMapping
    public List<ProductDTO> getAllProducts() {

        return productService.getAllProducts();
    }

    // PAGINATION + SORTING
    @GetMapping("/page")
    public Page<ProductDTO> getProducts(
            @PageableDefault(size = 5) Pageable pageable) {

        return productService.getProducts(pageable);
    }

    // SEARCH BY NAME
    @GetMapping("/search")
    public List<ProductDTO> searchProducts(
            @RequestParam String name) {

        return productService.searchProductsByName(name);
    }

    // SEARCH BY CATEGORY
    @GetMapping("/category/{category}")
    public List<ProductDTO> getProductsByCategory(
            @PathVariable String category) {

        return productService.getProductsByCategory(category);
    }

    // LOW STOCK
    @GetMapping("/low-stock")
    public List<ProductDTO> getLowStockProducts(
            @RequestParam(defaultValue = "10") Integer limit) {

        return productService.getLowStockProducts(limit);
    }

    // GET PRODUCT BY ID
    @GetMapping("/{id}")
    public ProductDTO getProductById(
            @PathVariable Long id) {

        return productService.getProductById(id);
    }

    // ADD PRODUCT
    @PostMapping
    public ProductDTO addProduct(
            @Valid @RequestBody ProductDTO productDTO) {

        return productService.addProduct(productDTO);
    }

    // UPDATE PRODUCT
    @PutMapping("/{id}")
    public ProductDTO updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductDTO productDTO) {

        return productService.updateProduct(
                id,
                productDTO
        );
    }

    // DELETE PRODUCT
    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id) {

        productService.deleteProduct(id);

        return "Product deleted successfully";
    }
}