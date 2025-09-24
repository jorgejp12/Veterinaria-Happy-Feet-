package com.happyfeet.service;

import com.happyfeet.model.entities.Inventario;
import com.happyfeet.repository.InventarioDAO;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class InventarioService {
    private InventarioDAO dao = new InventarioDAO();

    public List<Inventario> listarTodos() throws SQLException {
        return dao.findAll();
    }

    public Inventario obtenerPorId(int id) throws SQLException {
        return dao.findById(id);
    }

    public void agregarProducto(Inventario inv) throws SQLException {
        dao.save(inv);
    }

    public void deducirStock(int productoId, int cantidad) throws SQLException {
        Inventario inv = dao.findById(productoId);
        if (inv == null) throw new IllegalArgumentException("Producto no existe: " + productoId);
        if (inv.getFechaVencimiento() != null && inv.getFechaVencimiento().isBefore(LocalDate.now())) {
            throw new IllegalStateException("No se puede utilizar producto vencido: " + inv.getNombreProducto());
        }
        dao.salidaDeInventario(productoId, cantidad, "Consumo por servicio");
    }

    public List<Inventario> productosPorDebajoStockMinimo() throws SQLException {
        List<Inventario> todos = dao.findAll();
        return todos.stream().filter(i -> i.getCantidadStock() < i.getStockMinimo()).collect(Collectors.toList());
    }

    public List<Inventario> productosPorVencerEnDias(int dias) throws SQLException {
        List<Inventario> todos = dao.findAll();
        LocalDate limite = LocalDate.now().plusDays(dias);
        return todos.stream().filter(i -> i.getFechaVencimiento() != null && !i.getFechaVencimiento().isAfter(limite)).collect(Collectors.toList());
    }
}
