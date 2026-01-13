package com.nico97mv.backendTienda.service;

import com.nico97mv.backendTienda.dto.ProductRequest;
import com.nico97mv.backendTienda.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse create(ProductRequest request);

    List<ProductResponse> findAll();
}
