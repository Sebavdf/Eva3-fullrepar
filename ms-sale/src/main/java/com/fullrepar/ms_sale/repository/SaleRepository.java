package com.fullrepar.ms_sale.repository;

import com.fullrepar.ms_sale.entity.SaleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository // Le dice a Spring que gestione este componente como acceso a datos
public interface SaleRepository extends JpaRepository<SaleEntity, Long> {
    
    // Query Method automático: Spring infiere el "SELECT * FROM ventas WHERE usuario_id = ?" 
    // basándose exclusivamente en el nombre del método en camello (CamelCase).
    List<SaleEntity> findByUsuarioId(Long usuarioId);
}