package cl.usm.inventarioapi.services;

import cl.usm.inventarioapi.entities.ValorizacionResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventarioServiceTest {

    InventarioService inventarioService;

    @BeforeEach
    void setUp() {
        inventarioService = new InventarioService();
    }

    @Test
    void valorizarSinDescuentoOk() {
        ValorizacionResponse res = inventarioService.valorizar("Teclado Mecanico", 10000, 10, 0);
        assertEquals("Teclado Mecanico", res.getNombre());
        assertEquals(100000.0, res.getSubtotalNeto());
        assertEquals(0.0, res.getMontoDescuento());
        assertEquals(119000.0, res.getTotalConIva());
        assertEquals("STOCK_NORMAL", res.getEstadoStock());
    }

    @Test
    void valorizarConDescuentoYStockCriticoOk() {
        ValorizacionResponse res = inventarioService.valorizar("Monitor 27", 100000, 3, 10);
        assertEquals(300000.0, res.getSubtotalNeto());
        assertEquals(30000.0, res.getMontoDescuento());
        assertEquals(321300.0, res.getTotalConIva());
        assertEquals("STOCK_CRITICO", res.getEstadoStock());
    }

    @Test
    void clasificarStockEstadosOk() {
        assertEquals("SIN_STOCK", inventarioService.clasificarStock(0));
        assertEquals("STOCK_CRITICO", inventarioService.clasificarStock(5));
        assertEquals("STOCK_NORMAL", inventarioService.clasificarStock(15));
    }

    @Test
    void valorizarNombreInvalidoNok() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            inventarioService.valorizar("  ", 1000, 5, 0);
        });
        assertEquals("El nombre del producto es obligatorio", ex.getMessage());
    }

    @Test
    void valorizarPrecioInvalidoNok() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            inventarioService.valorizar("Mouse", 0, 5, 0);
        });
        assertEquals("El precio unitario debe ser mayor a cero", ex.getMessage());
    }

    @Test
    void valorizarCantidadNegativaNok() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            inventarioService.valorizar("Mouse", 5000, -1, 0);
        });
        assertEquals("La cantidad no puede ser negativa", ex.getMessage());
    }

    @Test
    void valorizarDescuentoFueraDeRangoNok() {
        assertThrows(IllegalArgumentException.class, () -> {
            inventarioService.valorizar("Mouse", 5000, 2, -5);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            inventarioService.valorizar("Mouse", 5000, 2, 105);
        });
    }

    @Test
    void clasificarStockNegativoNok() {
        assertThrows(IllegalArgumentException.class, () -> {
            inventarioService.clasificarStock(-3);
        });
    }
}
