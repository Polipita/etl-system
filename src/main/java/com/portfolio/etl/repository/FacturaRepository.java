package com.portfolio.etl.repository;

import com.portfolio.etl.model.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Long> {
    // Aquí puedes agregar métodos personalizados después, como:
    // boolean existsByNumeroFactura(String numeroFactura);
}