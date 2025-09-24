package com.happyfeet.controller;

import com.happyfeet.model.entities.Factura;
import com.happyfeet.service.FacturaService;

import java.sql.SQLException;

public class FacturaController {
    private FacturaService service = new FacturaService();

    public int crearFactura(Factura factura) throws SQLException {
        return service.crearFactura(factura);
    }
}
