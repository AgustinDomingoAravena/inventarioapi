package cl.usm.inventarioapi.controllers;

import cl.usm.inventarioapi.entities.ProductoRequest;
import cl.usm.inventarioapi.entities.ValorizacionResponse;
import cl.usm.inventarioapi.services.InventarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InventarioControllerTest {

    InventarioController inventarioController;

    @Mock
    InventarioService inventarioService;

    @BeforeEach
    void setUp() {
        this.inventarioController = new InventarioController(inventarioService);
    }

    @Test
    void valorizar_Ok() {
        ProductoRequest request = new ProductoRequest("Notebook", 500000.0, 4, 10.0);
        ValorizacionResponse esperado = new ValorizacionResponse("Notebook", 2000000.0, 200000.0, 2142000.0, "STOCK_CRITICO");

        when(inventarioService.valorizar(anyString(), anyDouble(), anyInt(), anyDouble())).thenReturn(esperado);

        ResponseEntity<Object> responseEntity = this.inventarioController.valorizar(request);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertNotNull(responseEntity.getBody());
    }

    @Test
    void valorizar_SinDescuentoExplicito_Ok() {
        ProductoRequest request = new ProductoRequest();
        request.setNombre("Mouse");
        request.setPrecioUnitario(15000.0);
        request.setCantidad(10);
        request.setDescuento(null);

        ValorizacionResponse esperado = new ValorizacionResponse();
        esperado.setNombre("Mouse");
        esperado.setSubtotalNeto(150000.0);
        esperado.setMontoDescuento(0.0);
        esperado.setTotalConIva(178500.0);
        esperado.setEstadoStock("STOCK_NORMAL");

        when(inventarioService.valorizar(anyString(), anyDouble(), anyInt(), eq(0.0))).thenReturn(esperado);

        ResponseEntity<Object> responseEntity = this.inventarioController.valorizar(request);
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertTrue(request.toString().contains("Mouse"));
        assertTrue(esperado.toString().contains("STOCK_NORMAL"));
    }

    @Test
    void valorizar_BadRequestNok() {
        ProductoRequest request = new ProductoRequest("", -10.0, 1, 0.0);
        when(inventarioService.valorizar(anyString(), anyDouble(), anyInt(), anyDouble()))
                .thenThrow(new IllegalArgumentException("Datos invalidos"));

        ResponseEntity<Object> responseEntity = this.inventarioController.valorizar(request);
        assertEquals(HttpStatus.BAD_REQUEST, responseEntity.getStatusCode());
    }

    @Test
    void valorizar_InternalErrorNok() {
        ProductoRequest request = new ProductoRequest("Mouse", 10000.0, 2, 0.0);
        when(inventarioService.valorizar(anyString(), anyDouble(), anyInt(), anyDouble()))
                .thenThrow(new NullPointerException("Error inesperado"));

        ResponseEntity<Object> responseEntity = this.inventarioController.valorizar(request);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, responseEntity.getStatusCode());
    }

    @Test
    void consultarEstadoStock_OkYNok() {
        when(inventarioService.clasificarStock(10)).thenReturn("STOCK_NORMAL");
        ResponseEntity<Object> okResp = this.inventarioController.consultarEstadoStock(10);
        assertEquals(HttpStatus.OK, okResp.getStatusCode());

        when(inventarioService.clasificarStock(-1)).thenThrow(new IllegalArgumentException("Negativo"));
        ResponseEntity<Object> badResp = this.inventarioController.consultarEstadoStock(-1);
        assertEquals(HttpStatus.BAD_REQUEST, badResp.getStatusCode());

        when(inventarioService.clasificarStock(999)).thenThrow(new RuntimeException("Fallo"));
        ResponseEntity<Object> errResp = this.inventarioController.consultarEstadoStock(999);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, errResp.getStatusCode());
    }
}
