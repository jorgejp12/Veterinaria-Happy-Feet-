package com.happyfeet;

import com.happyfeet.model.entities.Inventario;
import com.happyfeet.service.InventarioService;
import org.junit.jupiter.api.*;

import java.sql.SQLException;
import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class InventarioServiceTest {

    private static InventarioService service;

    @BeforeAll
    public static void setup() {
        service = new InventarioService();
    }

    @Test
    @Order(1)
    public void testAgregarProducto() throws SQLException {
        Inventario inv = new Inventario();
        inv.setNombreProducto("TestProduct-Unit");
        inv.setCantidadStock(10);
        inv.setStockMinimo(2);
        inv.setPrecioVenta(5.0);
        service.agregarProducto(inv);
        Assertions.assertNotNull(inv.getId(), "El producto debe tener ID luego de guardarlo");
    }

    @Test
    @Order(2)
    public void testSalidaYAlertaStock() throws SQLException {
        List<Inventario> lista = service.listarTodos();
        Assertions.assertFalse(lista.isEmpty(), "Debe haber productos en inventario para la prueba");
        Inventario any = lista.get(0);
        int initial = any.getCantidadStock();
        int salir = Math.max(1, initial / 2);
        service.deducirStock(any.getId(), salir);
        Inventario updated = service.obtenerPorId(any.getId());
        Assertions.assertEquals(initial - salir, updated.getCantidadStock().intValue());
    }
}
