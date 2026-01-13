package com.emmanuel.firstrestapi.product.support;

import com.emmanuel.firstrestapi.product.api.request.ProductRequest;
import com.emmanuel.firstrestapi.product.api.response.ProductResponse;
import com.emmanuel.firstrestapi.product.domain.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toProduct(ProductRequest request) {
        return new Product(
                request.getName(),
                request.getPrice()
        );
    }

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }
}
