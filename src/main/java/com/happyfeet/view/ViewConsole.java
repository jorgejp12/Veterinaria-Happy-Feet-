package com.happyfeet.view;

import com.happyfeet.controller.InventarioController;
import com.happyfeet.controller.FacturaController;
import com.happyfeet.model.entities.Factura;
import com.happyfeet.model.entities.ItemFactura;
import com.happyfeet.model.entities.Inventario;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class ViewConsole {
    private InventarioController inventarioController = new InventarioController();
    private FacturaController facturaController = new FacturaController();
    private Scanner sc = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\\n--- HappyFeet - Consola ---");
            System.out.println("1. Listar inventario");
            System.out.println("2. Alertas stock mínimo");
            System.out.println("3. Alertas por vencimiento (7 días)");
            System.out.println("4. Crear factura de ejemplo (usa inventario)");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            String opt = sc.nextLine();
            try {
                switch (opt) {
                    case "1": listarInventario(); break;
                    case "2": listarAlertasStock(); break;
                    case "3": listarAlertasVencimiento(); break;
                    case "4": crearFacturaEjemplo(); break;
                    case "0": System.out.println("Saliendo..."); return;
                    default: System.out.println("Opción inválida");
                }
            } catch (SQLException ex) {
                System.err.println("Error de BD: " + ex.getMessage());
            } catch (Exception ex) {
                System.err.println("Error: " + ex.getMessage());
            }
        }
    }

    private void listarInventario() throws SQLException {
        List<Inventario> lista = inventarioController.listar();
        System.out.println("ID | Producto | Stock | StockMin | Vencimiento");
        for (Inventario i : lista) {
            System.out.printf("%d | %s | %d | %d | %s%n", i.getId(), i.getNombreProducto(), i.getCantidadStock(), i.getStockMinimo(),
                    i.getFechaVencimiento() == null ? "-" : i.getFechaVencimiento().format(DateTimeFormatter.ISO_DATE));
        }
    }

    private void listarAlertasStock() throws SQLException {
        List<Inventario> lista = inventarioController.alertasStockMinimo();
        if (lista.isEmpty()) System.out.println("No hay productos por debajo del stock mínimo.");
        else {
            System.out.println("Productos por debajo del stock mínimo:");
            listarInventarioList(lista);
        }
    }

    private void listarAlertasVencimiento() throws SQLException {
        List<Inventario> lista = inventarioController.alertasVencimiento(7);
        if (lista.isEmpty()) System.out.println("No hay productos próximos a vencer en 7 días.");
        else {
            System.out.println("Productos próximos a vencer en 7 días:");
            listarInventarioList(lista);
        }
    }

    private void listarInventarioList(List<Inventario> lista) {
        for (Inventario i : lista) {
            System.out.printf("%d | %s | %d | %d | %s%n", i.getId(), i.getNombreProducto(), i.getCantidadStock(), i.getStockMinimo(),
                    i.getFechaVencimiento() == null ? "-" : i.getFechaVencimiento().format(DateTimeFormatter.ISO_DATE));
        }
    }

    private void crearFacturaEjemplo() throws SQLException {
        System.out.println("Creando factura de ejemplo para dueno_id = 1 (asegúrate de tener datos en la BD)");
        Factura f = new Factura();
        f.setDuenoId(1);
        ItemFactura it1 = new ItemFactura();
        it1.setProductoId(1); // requiere que exista producto id=1 en inventario
        it1.setCantidad(2);
        it1.setPrecioUnitario(25.0);
        it1.setSubtotal(it1.getCantidad() * it1.getPrecioUnitario());

        ItemFactura it2 = new ItemFactura();
        it2.setProductoId(null);
        it2.setServicioDescripcion("Consulta general");
        it2.setCantidad(1);
        it2.setPrecioUnitario(50.0);
        it2.setSubtotal(it2.getCantidad() * it2.getPrecioUnitario());

        f.getItems().add(it1);
        f.getItems().add(it2);

        int id = facturaController.crearFactura(f);
        System.out.println("Factura creada con ID: " + id + ". Total: " + f.getTotal());
    }
}
