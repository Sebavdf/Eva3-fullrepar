package com.fullrepar.ms_inventory.service;

import com.fullrepar.ms_inventory.dto.ProductDTO;
import com.fullrepar.ms_inventory.entity.ProductEntity;
import com.fullrepar.ms_inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO createProduct(ProductDTO dto) {
        ProductEntity entity = new ProductEntity(
                null,
                dto.nombre(),
                dto.descripcion(),
                dto.precio(),
                dto.stock()
        );
        ProductEntity savedEntity = productRepository.save(entity);
        return convertToDTO(savedEntity);
    }

    private ProductDTO convertToDTO(ProductEntity entity) {
        return new ProductDTO(
                entity.getId(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getPrecio(),
                entity.getStock()
        );
    }
}