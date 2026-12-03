package cl.usm.inventarioapi.entities;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ValorizacionResponse {

    private String nombre;
    private double subtotalNeto;
    private double montoDescuento;
    private double totalConIva;
    private String estadoStock;

}
