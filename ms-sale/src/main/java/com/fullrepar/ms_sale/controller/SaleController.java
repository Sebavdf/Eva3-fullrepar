package com.fullrepar.ms_sale.controller;

import com.fullrepar.ms_sale.dto.SaleRequestDTO;
import com.fullrepar.ms_sale.dto.SaleResponseDTO;
import com.fullrepar.ms_sale.service.SaleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Define que esta clase expondrá servicios REST en formato JSON
@RequestMapping("/api/v1/ventas") // Ruta base unificada para todos los endpoints de este controlador
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    // ENDPOINT 1: Ver historial propio (Acceso Privado)
    @GetMapping("/historial")
    public ResponseEntity<List<SaleResponseDTO>> getMyHistory(
            // El BFF validará el token JWT y nos inyectará el ID del usuario desencriptado en esta cabecera HTTP
            @RequestHeader(value = "X-User-Id", defaultValue = "1") Long usuarioId) {
        
        List<SaleResponseDTO> history = saleService.getHistoryByUsuario(usuarioId);
        return ResponseEntity.ok(history); // Retorna HTTP 200 con la lista de compras
    }

    // ENDPOINT 2: Ejecutar una orden de compra (Acceso Privado)
    @PostMapping("/comprar")
    public ResponseEntity<SaleResponseDTO> checkout(
            @RequestBody SaleRequestDTO request, // Captura el JSON que viene del cliente en el cuerpo de la petición
            @RequestHeader(value = "X-User-Id", defaultValue = "1") Long usuarioId) {
        
        SaleResponseDTO response = saleService.processSale(request, usuarioId);
        return new ResponseEntity<>(response, HttpStatus.CREATED); // Retorna HTTP 201 indicando creación exitosa
    }
}