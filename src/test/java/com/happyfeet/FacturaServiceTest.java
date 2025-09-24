package com.happyfeet;

import com.happyfeet.model.entities.Factura;
import com.happyfeet.model.entities.ItemFactura;
import com.happyfeet.service.FacturaService;
import com.happyfeet.service.InventarioService;
import org.junit.jupiter.api.*;

import java.sql.SQLException;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class FacturaServiceTest {

    private static FacturaService facturaService;
    private static InventarioService inventarioService;

    @BeforeAll
    public static void setup() {
        facturaService = new FacturaService();
        inventarioService = new InventarioService();
    }

    @Test
    @Order(1)
    public void testCrearFacturaYDescontarInventario() throws SQLException {
        Factura f = new Factura();
        f.setDuenoId(1); // debe existir en data.sql
        ItemFactura it = new ItemFactura();
        it.setProductoId(1); // requiere producto id=1
        it.setCantidad(1);
        it.setPrecioUnitario(25.0);
        it.setSubtotal(it.getCantidad() * it.getPrecioUnitario());
        f.getItems().add(it);

        double before = inventarioService.obtenerPorId(1).getCantidadStock();
        int id = facturaService.crearFactura(f);
        Assertions.assertTrue(id > 0, "Factura debe guardarse y retornar id > 0");
        double after = inventarioService.obtenerPorId(1).getCantidadStock();
        Assertions.assertEquals(before - 1, after);
    }
}
