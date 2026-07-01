package com.fullrepar.ms_inventory.dto;

import java.math.BigDecimal;

public record ProductDTO(
    Long id,
    String nombre,
    String descripcion,
    BigDecimal precio,
    Integer stock
) {}