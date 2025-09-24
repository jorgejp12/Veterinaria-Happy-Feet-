package com.happyfeet.repository;

import com.happyfeet.model.entities.Inventario;
import com.happyfeet.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventarioDAO {

    public List<Inventario> findAll() throws SQLException {
        String sql = "SELECT * FROM inventario";
        List<Inventario> list = new ArrayList<>();
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Inventario i = mapRow(rs);
                list.add(i);
            }
        }
        return list;
    }

    public Inventario findById(int id) throws SQLException {
        String sql = "SELECT * FROM inventario WHERE id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

    public void updateStock(int id, int newCantidad) throws SQLException {
        String sql = "UPDATE inventario SET cantidad_stock = ? WHERE id = ?";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newCantidad);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void save(Inventario inv) throws SQLException {
        String sql = "INSERT INTO inventario (nombre_producto, producto_tipo_id, descripcion, fabricante, lote, cantidad_stock, stock_minimo, fecha_vencimiento, precio_venta, proveedor_id) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, inv.getNombreProducto());
            if (inv.getProductoTipoId() == null) ps.setNull(2, Types.INTEGER); else ps.setInt(2, inv.getProductoTipoId());
            ps.setString(3, inv.getDescripcion());
            ps.setString(4, inv.getFabricante());
            ps.setString(5, inv.getLote());
            ps.setInt(6, inv.getCantidadStock() == null ? 0 : inv.getCantidadStock());
            ps.setInt(7, inv.getStockMinimo() == null ? 0 : inv.getStockMinimo());
            if (inv.getFechaVencimiento() == null) ps.setNull(8, Types.DATE); else ps.setDate(8, Date.valueOf(inv.getFechaVencimiento()));
            ps.setDouble(9, inv.getPrecioVenta() == null ? 0.0 : inv.getPrecioVenta());
            if (inv.getProveedorId() == null) ps.setNull(10, Types.INTEGER); else ps.setInt(10, inv.getProveedorId());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) inv.setId(keys.getInt(1));
            }
            if (inv.getCantidadStock() != null && inv.getCantidadStock() > 0) {
                registrarMovimiento(inv.getId(), "ENTRADA", inv.getCantidadStock(), "Registro inicial");
            }
        }
    }

    private void registrarMovimiento(int inventarioId, String tipo, int cantidad, String referencia) {
        String sql = "INSERT INTO movimientos_inventario (inventario_id, tipo, cantidad, referencia) VALUES (?,?,?,?)";
        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, inventarioId);
            ps.setString(2, tipo);
            ps.setInt(3, cantidad);
            ps.setString(4, referencia);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.err.println("No se pudo registrar movimiento de inventario: " + ex.getMessage());
        }
    }

    public void salidaDeInventario(int id, int cantidad, String referencia) throws SQLException {
        Inventario inv = findById(id);
        if (inv == null) throw new IllegalArgumentException("Producto no existe: " + id);
        int actual = inv.getCantidadStock();
        if (cantidad > actual) throw new IllegalStateException("Stock insuficiente");
        int nuevo = actual - cantidad;
        updateStock(id, nuevo);
        registrarMovimiento(id, "SALIDA", cantidad, referencia);
    }

    public void entradaDeInventario(int id, int cantidad, String referencia) throws SQLException {
        Inventario inv = findById(id);
        if (inv == null) throw new IllegalArgumentException("Producto no existe: " + id);
        int actual = inv.getCantidadStock();
        int nuevo = actual + cantidad;
        updateStock(id, nuevo);
        registrarMovimiento(id, "ENTRADA", cantidad, referencia);
    }

    private Inventario mapRow(ResultSet rs) throws SQLException {
        Inventario i = new Inventario();
        i.setId(rs.getInt("id"));
        i.setNombreProducto(rs.getString("nombre_producto"));
        i.setProductoTipoId((Integer)rs.getObject("producto_tipo_id"));
        i.setDescripcion(rs.getString("descripcion"));
        i.setFabricante(rs.getString("fabricante"));
        i.setLote(rs.getString("lote"));
        i.setCantidadStock(rs.getInt("cantidad_stock"));
        i.setStockMinimo(rs.getInt("stock_minimo"));
        Date d = rs.getDate("fecha_vencimiento");
        if (d != null) i.setFechaVencimiento(d.toLocalDate());
        i.setPrecioVenta(rs.getDouble("precio_venta"));
        i.setProveedorId((Integer)rs.getObject("proveedor_id"));
        return i;
    }
}
