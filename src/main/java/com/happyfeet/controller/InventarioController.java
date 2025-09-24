package com.happyfeet.controller;

import com.happyfeet.model.entities.Inventario;
import com.happyfeet.service.InventarioService;

import java.sql.SQLException;
import java.util.List;

public class InventarioController {
    private InventarioService service = new InventarioService();

    public List<Inventario> listar() throws SQLException {
        return service.listarTodos();
    }

    public void agregar(Inventario inv) throws SQLException {
        service.agregarProducto(inv);
    }

    public void deducir(int id, int cantidad) throws SQLException {
        service.deducirStock(id, cantidad);
    }

    public List<Inventario> alertasStockMinimo() throws SQLException {
        return service.productosPorDebajoStockMinimo();
    }

    public List<Inventario> alertasVencimiento(int dias) throws SQLException {
        return service.productosPorVencerEnDias(dias);
    }
}
