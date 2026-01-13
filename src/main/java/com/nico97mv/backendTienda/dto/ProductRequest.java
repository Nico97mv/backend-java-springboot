package com.nico97mv.backendTienda.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(
        @NotNull String name,
        @NotNull @Positive BigDecimal price,
        @NotNull @Positive Integer stock,
        @NotNull Long categoryId
) {}
