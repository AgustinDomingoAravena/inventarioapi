package cl.usm.inventarioapi.controllers;

import cl.usm.inventarioapi.entities.ProductoRequest;
import cl.usm.inventarioapi.services.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventarioController {

    private final InventarioService inventarioService;

    @Autowired
    public InventarioController(InventarioService inventarioService) {
        this.inventarioService = inventarioService;
    }

    @PostMapping("/valorizar")
    public ResponseEntity<Object> valorizar(@RequestBody ProductoRequest request) {
        try {
            double descuento = request.getDescuento() != null ? request.getDescuento() : 0.0;
            var res = inventarioService.valorizar(
                    request.getNombre(),
                    request.getPrecioUnitario(),
                    request.getCantidad(),
                    descuento
            );
            return new ResponseEntity<>(res, HttpStatus.OK);
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/estado-stock")
    public ResponseEntity<Object> consultarEstadoStock(@RequestParam int cantidad) {
        try {
            var estado = inventarioService.clasificarStock(cantidad);
            return new ResponseEntity<>(estado, HttpStatus.OK);
        } catch (IllegalArgumentException ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
