package com.happyfeet.repository;

import com.happyfeet.model.entities.Factura;
import com.happyfeet.model.entities.ItemFactura;
import com.happyfeet.util.DBConnection;

import java.sql.*;

public class FacturaDAO {

    public int save(Factura factura) throws SQLException {
        String sql = "INSERT INTO facturas (dueno_id, fecha_emision, subtotal, impuestos, total) VALUES (?,?,?,?,?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, factura.getDuenoId());
            ps.setTimestamp(2, Timestamp.valueOf(factura.getFechaEmision()));
            ps.setDouble(3, factura.getSubtotal());
            ps.setDouble(4, factura.getImpuestos());
            ps.setDouble(5, factura.getTotal());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int id = keys.getInt(1);
                    factura.setId(id);
                    saveItems(factura);
                    return id;
                }
            }
        }
        return -1;
    }

    private void saveItems(Factura factura) throws SQLException {
        String sql = "INSERT INTO items_factura (factura_id, producto_id, servicio_descripcion, cantidad, precio_unitario, subtotal) VALUES (?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (ItemFactura it : factura.getItems()) {
                ps.setInt(1, factura.getId());
                if (it.getProductoId() == null) ps.setNull(2, Types.INTEGER); else ps.setInt(2, it.getProductoId());
                ps.setString(3, it.getServicioDescripcion());
                ps.setInt(4, it.getCantidad());
                ps.setDouble(5, it.getPrecioUnitario());
                ps.setDouble(6, it.getSubtotal());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
}
