package com.nico97mv.backendTienda.service.impl;

import com.nico97mv.backendTienda.dto.ProductRequest;
import com.nico97mv.backendTienda.dto.ProductResponse;
import com.nico97mv.backendTienda.model.Category;
import com.nico97mv.backendTienda.model.Product;
import com.nico97mv.backendTienda.repository.CategoryRepository;
import com.nico97mv.backendTienda.repository.ProductRepository;
import com.nico97mv.backendTienda.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public ProductResponse create(ProductRequest request) {

        Category category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        product.setStock(request.stock());
        product.setCategory(category);

        Product saved = productRepository.save(product);

        return new ProductResponse(
                saved.getId(),
                saved.getName(),
                saved.getPrice(),
                saved.getStock(),
                saved.getCategory().getName()
        );
    }

    @Override
    public List<ProductResponse> findAll() {
        return productRepository.findAll().stream()
                .map(p -> new ProductResponse(
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getStock(),
                        p.getCategory().getName()
                ))
                .toList();
    }
}
