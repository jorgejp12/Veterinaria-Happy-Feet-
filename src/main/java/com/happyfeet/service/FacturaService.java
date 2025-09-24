package com.happyfeet.service;

import com.happyfeet.model.entities.Factura;
import com.happyfeet.model.entities.ItemFactura;
import com.happyfeet.repository.FacturaDAO;

import java.sql.SQLException;
import java.time.LocalDateTime;

public class FacturaService {
    private FacturaDAO facturaDAO = new FacturaDAO();
    private InventarioService inventarioService = new InventarioService();
    private static final double IVA = 0.19;

    public int crearFactura(Factura factura) throws SQLException {
        double subtotal = factura.getItems().stream().mapToDouble(ItemFactura::getSubtotal).sum();
        double impuestos = Math.round(subtotal * IVA * 100.0) / 100.0;
        double total = Math.round((subtotal + impuestos) * 100.0) / 100.0;
        factura.setSubtotal(subtotal);
        factura.setImpuestos(impuestos);
        factura.setTotal(total);
        factura.setFechaEmision(LocalDateTime.now());

        for (ItemFactura it : factura.getItems()) {
            if (it.getProductoId() != null) {
                inventarioService.deducirStock(it.getProductoId(), it.getCantidad());
            }
        }

        return facturaDAO.save(factura);
    }
}
