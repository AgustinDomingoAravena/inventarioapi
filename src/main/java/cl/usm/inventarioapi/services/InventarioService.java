package cl.usm.inventarioapi.services;

import cl.usm.inventarioapi.entities.ValorizacionResponse;
import org.springframework.stereotype.Service;

@Service
public class InventarioService {

    private static final double TASA_IVA = 0.19;

    public ValorizacionResponse valorizar(String nombre, double precioUnitario, int cantidad, double descuento) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if (precioUnitario <= 0) {
            throw new IllegalArgumentException("El precio unitario debe ser mayor a cero");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        if (descuento < 0 || descuento > 100) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y 100");
        }

        double subtotalNeto = Math.round(precioUnitario * cantidad * 100.0) / 100.0;
        double montoDescuento = Math.round(subtotalNeto * (descuento / 100.0) * 100.0) / 100.0;
        double netoConDescuento = subtotalNeto - montoDescuento;
        double totalConIva = Math.round(netoConDescuento * (1.0 + TASA_IVA) * 100.0) / 100.0;

        return new ValorizacionResponse(
                nombre.trim(),
                subtotalNeto,
                montoDescuento,
                totalConIva,
                clasificarStock(cantidad)
        );
    }

    public String clasificarStock(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        if (cantidad == 0) {
            return "SIN_STOCK";
        }
        if (cantidad <= 5) {
            return "STOCK_CRITICO";
        }
        return "STOCK_NORMAL";
    }
}
