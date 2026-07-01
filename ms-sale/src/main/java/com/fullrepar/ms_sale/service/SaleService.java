package com.fullrepar.ms_sale.service;

import com.fullrepar.ms_sale.dto.SaleRequestDTO;
import com.fullrepar.ms_sale.dto.SaleResponseDTO;
import com.fullrepar.ms_sale.entity.SaleEntity;
import com.fullrepar.ms_sale.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service // Registra esta clase como un componente de servicio en el contenedor de Spring
public class SaleService {

    // Inyección de dependencia por constructor (Práctica recomendada en Duoc UC, sin @Autowired)
    private final SaleRepository saleRepository;

    public SaleService(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    // REQUISITO DE EVALUACIÓN: Obtener el historial filtrado por usuario logueado
    public List<SaleResponseDTO> getHistoryByUsuario(Long usuarioId) {
        // Busca las entidades en la BD, abre un flujo de procesamiento (Stream) y mapea cada una a un DTO inmutable
        return saleRepository.findByUsuarioId(usuarioId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Procesa el guardado de una nueva compra
    public SaleResponseDTO processSale(SaleRequestDTO request, Long usuarioId) {
        // Simulación: Asignamos un precio provisional base de $15.000 por artículo.
        // Nota para el examen: Aquí a futuro se llamará a ms-inventory para obtener el precio real.
        BigDecimal precioSimulado = new BigDecimal("15000.00");
        BigDecimal totalCalculado = precioSimulado.multiply(new BigDecimal(request.cantidad()));

        // Mapeamos los datos de entrada hacia una entidad física lista para ser guardada
        SaleEntity entity = new SaleEntity(
                null, // El ID va nulo porque la base de datos lo autoincrementará
                usuarioId,
                request.productoId(),
                request.cantidad(),
                totalCalculado,
                LocalDateTime.now() // Asigna la fecha y hora actual del servidor
        );

        // Guardamos físicamente en MySQL y capturamos el registro resultante (que ya viene con su ID asignado)
        SaleEntity savedEntity = saleRepository.save(entity);
        
        // Retornamos el DTO de salida formateado
        return convertToDTO(savedEntity);
    }

    // Mapeador manual: Transforma una Entity compleja a un Record DTO ligero
    private SaleResponseDTO convertToDTO(SaleEntity entity) {
        return new SaleResponseDTO(
                entity.getId(),
                entity.getUsuarioId(),
                entity.getProductoId(),
                entity.getCantidad(),
                entity.getTotal(),
                entity.getFechaVenta()
        );
    }
}