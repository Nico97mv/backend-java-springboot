package com.nico97mv.backendTienda.service.impl;

import com.nico97mv.backendTienda.model.Category;
import com.nico97mv.backendTienda.repository.CategoryRepository;
import com.nico97mv.backendTienda.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public Category create(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
}
