package com.portfolio.etl.model;

import jakarta.persistence.*;
import lombok.Data; // Lombok genera getters, setters, toString automáticamente
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "facturas") // Nombre de la tabla en MySQL
@Data
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_cliente")
    private String cliente;

    @Column(name = "numero_factura", unique = true) // No permitir facturas duplicadas
    private String numeroFactura;

    private BigDecimal total;

    private LocalDate fechaEmision;

    // Auditoría: Para saber de qué archivo vino este dato (útil si hay errores)
    private String nombreArchivoOrigen;
}