package com.ec593.api_venta_springboot.dto;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class SucursalDTO {
    private Long id;
    private String nombre;
    private String direccion;
}
