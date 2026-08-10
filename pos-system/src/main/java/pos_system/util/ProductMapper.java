package pos_system.util;

import pos_system.dto.ProductDTO;
import pos_system.entity.Product;

public class ProductMapper {

    public static Product toEntity(ProductDTO dto) {

        Product product = new Product();

        product.setBarcode(dto.getBarcode());
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock());

        return product;
    }

    public static ProductDTO toDTO(Product product) {

        return new ProductDTO(
                product.getBarcode(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getStock()
        );
    }
}