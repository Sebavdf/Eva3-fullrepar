package com.fullrepar.ms_sale.dto;

// Un Record genera automáticamente constructor, getters implícitos, equals y toString
public record SaleRequestDTO(
    Long productoId, // ID del artículo seleccionado
    Integer cantidad // Cuántas unidades quiere comprar
) {}