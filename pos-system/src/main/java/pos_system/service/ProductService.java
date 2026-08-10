package pos_system.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import pos_system.dto.ProductDTO;
import pos_system.entity.Product;
import pos_system.exception.ProductNotFoundException;
import pos_system.repository.ProductRepository;
import pos_system.util.ProductMapper;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // =========================================================
    // GET ALL PRODUCTS
    // =========================================================

    public List<ProductDTO> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }


    // =========================================================
    // GET PRODUCT BY ID
    // =========================================================

    public ProductDTO getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id
                        )
                );

        return ProductMapper.toDTO(product);
    }


    // =========================================================
    // ADD PRODUCT
    // =========================================================

    public ProductDTO addProduct(ProductDTO productDTO) {

        Product product = ProductMapper.toEntity(productDTO);

        Product savedProduct =
                productRepository.save(product);

        return ProductMapper.toDTO(savedProduct);
    }


    // =========================================================
    // UPDATE PRODUCT
    // =========================================================

    public ProductDTO updateProduct(
            Long id,
            ProductDTO productDTO) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id
                        )
                );

        product.setBarcode(productDTO.getBarcode());
        product.setName(productDTO.getName());
        product.setCategory(productDTO.getCategory());
        product.setPrice(productDTO.getPrice());
        product.setStock(productDTO.getStock());

        Product updatedProduct =
                productRepository.save(product);

        return ProductMapper.toDTO(updatedProduct);
    }


    // =========================================================
    // DELETE PRODUCT
    // =========================================================

    public void deleteProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id: " + id
                        )
                );

        productRepository.delete(product);
    }


    // =========================================================
    // SEARCH BY NAME
    // =========================================================

    public List<ProductDTO> searchProductsByName(
            String name) {

        return productRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }


    // =========================================================
    // SEARCH BY CATEGORY
    // =========================================================

    public List<ProductDTO> getProductsByCategory(
            String category) {

        return productRepository
                .findByCategoryIgnoreCase(category)
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }


    // =========================================================
    // LOW STOCK WITH CUSTOM LIMIT
    // =========================================================

    public List<ProductDTO> getLowStockProducts(
            Integer limit) {

        return productRepository
                .findByStockLessThanEqual(limit)
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }


    // =========================================================
    // PAGINATION + SORTING
    // =========================================================

    public Page<ProductDTO> getProducts(
            Pageable pageable) {

        return productRepository
                .findAll(pageable)
                .map(ProductMapper::toDTO);
    }


    // =========================================================
    // LOW STOCK DEFAULT LIMIT = 10
    // =========================================================

    public List<ProductDTO> getLowStockProducts() {

        return productRepository
                .findByStockLessThan(10)
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }
}