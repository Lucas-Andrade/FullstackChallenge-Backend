package com.lucas.fscback.application.usecase;

import com.lucas.fscback.domain.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductUseCase {
    Product saveProduct(Product product);

    Page<Product> findAllProducts(Pageable pageable);

    Product findProductById(Long id);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);
}
