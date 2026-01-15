package com.lucas.fscback.adapter.inbound.controller;

import com.lucas.fscback.adapter.inbound.dto.ProductDto;
import com.lucas.fscback.adapter.inbound.mapper.ProductMapper;
import com.lucas.fscback.application.usecase.ProductUseCase;
import com.lucas.fscback.domain.model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductUseCase productUseCase;
    private final ProductMapper productMapper;

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto product) {
        Product created = productUseCase.saveProduct(productMapper.toEntity(product));
        return ResponseEntity.status(HttpStatus.CREATED).body(productMapper.toDto(created));
    }

    @GetMapping
    public Page<ProductDto> getAllProducts(Pageable pageable) {
        return productUseCase.findAllProducts(pageable)
                .map(productMapper::toDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        Product found = productUseCase.findProductById(id);
        return ResponseEntity.ok(productMapper.toDto(found));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @RequestBody ProductDto product) {
        Product modified = productUseCase.updateProduct(id, productMapper.toEntity(product));
        return ResponseEntity.ok(productMapper.toDto(modified));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productUseCase.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
