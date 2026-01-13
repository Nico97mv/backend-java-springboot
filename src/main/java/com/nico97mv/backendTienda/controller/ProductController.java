package com.nico97mv.backendTienda.controller;

import com.nico97mv.backendTienda.dto.ProductRequest;
import com.nico97mv.backendTienda.dto.ProductResponse;
import com.nico97mv.backendTienda.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ProductResponse create(@RequestBody @Valid ProductRequest request) {
        return productService.create(request);
    }

    @GetMapping
    public List<ProductResponse> getAll() {
        return productService.findAll();
    }
}
