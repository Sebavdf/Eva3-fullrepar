package com.fullrepar.ms_sale.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity // Le indica a JPA que esta clase representa una tabla en la base de datos
@Table(name = "ventas") // Define el nombre exacto de la tabla en MySQL
public class SaleEntity {

    @Id // Define este atributo como la llave primaria (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura el ID como autoincrementable en MySQL
    private Long id;

    @Column(name = "usuario_id", nullable = false) // Mapea la columna; no permite valores nulos
    private Long usuarioId; // Guarda el ID del usuario que compra (lo extraeremos del token en el BFF)

    @Column(name = "producto_id", nullable = false)
    private Long productoId; // Guarda el ID del producto que se está adquiriendo

    @Column(nullable = false)
    private Integer cantidad; // Cantidad de unidades compradas

    @Column(nullable = false, precision = 10, scale = 2) // Define precisión decimal (hasta 10 dígitos, 2 decimales)
    private BigDecimal total; // Monto total de la transacción

    @Column(name = "fecha_venta", nullable = false)
    private LocalDateTime fechaVenta; // Registra el día y la hora exacta en que se procesó la venta

    // Constructor vacío obligatorio: Exigido por JPA para poder reconstruir la entidad desde la BD
    public SaleEntity() {}

    // Constructor completo: Nos permite instanciar y llenar el objeto rápidamente en la capa de negocio
    public SaleEntity(Long id, Long usuarioId, Long productoId, Integer cantidad, BigDecimal total, LocalDateTime fechaVenta) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.productoId = productoId;
        this.cantidad = cantidad;
        this.total = total;
        this.fechaVenta = fechaVenta;
    }

    // --- GETTERS Y SETTERS TRADICIONALES ---
    // Permiten a Hibernate acceder y modificar los atributos de forma segura
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }

    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public LocalDateTime getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDateTime fechaVenta) { this.fechaVenta = fechaVenta; }
}