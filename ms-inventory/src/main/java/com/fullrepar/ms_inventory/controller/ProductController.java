package com.fullrepar.ms_inventory.controller;

import com.fullrepar.ms_inventory.dto.ProductDTO;
import com.fullrepar.ms_inventory.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductDTO>> getCatalog() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping("/inventario/agregar")
    public ResponseEntity<ProductDTO> addProduct(@RequestBody ProductDTO productDTO) {
        ProductDTO savedProduct = productService.createProduct(productDTO);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }
}