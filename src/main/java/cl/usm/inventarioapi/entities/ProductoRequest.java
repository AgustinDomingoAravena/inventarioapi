package cl.usm.inventarioapi.entities;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ProductoRequest {

    private String nombre;
    private Double precioUnitario;
    private Integer cantidad;
    private Double descuento;

}
