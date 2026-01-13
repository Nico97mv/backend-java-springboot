package com.nico97mv.backendTienda.repository;

import com.nico97mv.backendTienda.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
