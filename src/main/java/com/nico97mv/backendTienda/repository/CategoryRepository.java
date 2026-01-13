package com.nico97mv.backendTienda.repository;

import com.nico97mv.backendTienda.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
