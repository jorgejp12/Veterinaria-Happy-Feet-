package com.happyfeet.model.entities;

import java.time.LocalDate;

public class Inventario {
    private Integer id;
    private String nombreProducto;
    private Integer productoTipoId;
    private String descripcion;
    private String fabricante;
    private String lote;
    private Integer cantidadStock;
    private Integer stockMinimo;
    private LocalDate fechaVencimiento;
    private Double precioVenta;
    private Integer proveedorId;

    public Inventario() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    public Integer getProductoTipoId() { return productoTipoId; }
    public void setProductoTipoId(Integer productoTipoId) { this.productoTipoId = productoTipoId; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }
    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }
    public Integer getCantidadStock() { return cantidadStock; }
    public void setCantidadStock(Integer cantidadStock) { this.cantidadStock = cantidadStock; }
    public Integer getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(Integer stockMinimo) { this.stockMinimo = stockMinimo; }
    public java.time.LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(java.time.LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public Double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(Double precioVenta) { this.precioVenta = precioVenta; }
    public Integer getProveedorId() { return proveedorId; }
    public void setProveedorId(Integer proveedorId) { this.proveedorId = proveedorId; }
}
