package com.fullrepar.ms_sale.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SaleResponseDTO(
    Long id,
    Long usuarioId,
    Long productoId,
    Integer cantidad,
    BigDecimal total,
    LocalDateTime fechaVenta
) {}