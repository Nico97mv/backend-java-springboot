package com.nico97mv.backendTienda.service;

import com.nico97mv.backendTienda.model.Category;

import java.util.List;

public interface CategoryService {

    Category create(Category category);

    List<Category> findAll();
}

