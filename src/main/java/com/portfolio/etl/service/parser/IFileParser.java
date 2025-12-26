package com.portfolio.etl.service.parser;

import com.portfolio.etl.model.Factura;
import java.io.File;
import java.util.List;

public interface IFileParser {
    /**
     * Recibe un archivo y extrae las facturas.
     * @param file El archivo PDF o Excel.
     * @return Lista de facturas encontradas.
     */
    List<Factura> parse(File file);
}