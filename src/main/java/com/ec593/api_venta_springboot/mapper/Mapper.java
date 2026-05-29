package com.ec593.api_venta_springboot.mapper;

import com.ec593.api_venta_springboot.dto.DetalleVentaDTO;
import com.ec593.api_venta_springboot.dto.ProductoDTO;
import com.ec593.api_venta_springboot.dto.SucursalDTO;
import com.ec593.api_venta_springboot.dto.VentaDTO;
import com.ec593.api_venta_springboot.model.Producto;
import com.ec593.api_venta_springboot.model.Sucursal;
import com.ec593.api_venta_springboot.model.Venta;

import java.util.stream.Collectors;

public class Mapper {

    public static ProductoDTO toDTO(Producto p){
        if(p == null) return null;

        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();
    }

    public static SucursalDTO toDTO(Sucursal s){

        if(s == null) return null;

        return SucursalDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }

    public static VentaDTO toDTO(Venta v){
        if (v == null) return null;

        var detalle = v.getDetalle().stream().map(det -> DetalleVentaDTO.builder()
                        .id(det.getProd().getId())
                        .nombreProd(det.getProd().getNombre())
                        .cantProd(det.getCantProd() )
                        .precio(det.getPrecio())
                        .subtotal(det.getCantProd() * det.getPrecio())
                        .build()
        ).collect(Collectors.toList());

        var total = detalle.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0,Double::sum);

        return VentaDTO.builder()
                .id(v.getId())
                .fecha(v.getFecha())
                .idSucursal(v.getSucursal().getId())
                .estado(v.getEstado())
                .detalle(detalle)
                .total(total)
                .build();
    }


}




























