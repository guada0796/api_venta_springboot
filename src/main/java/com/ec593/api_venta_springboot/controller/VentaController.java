package com.ec593.api_venta_springboot.controller;

import com.ec593.api_venta_springboot.dto.VentaDTO;
import com.ec593.api_venta_springboot.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDTO>> traerVentas(){
        return ResponseEntity.ok(ventaService.traerVentas());
    }

    @PostMapping
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO dto){
        VentaDTO ventaCreado = ventaService.crearVenta(dto);
        return ResponseEntity.created(URI.create("/api/ventas"+ventaCreado.getId())).body(ventaCreado);
    }

    /***
     * Pilas que aquí se retorna solo Venta DTO y no un response entity
     * @param id
     * @param dto
     * @return
     */
    @PutMapping("/{id}")
    public VentaDTO actualizarVenta(@PathVariable Long id,
                                                          @RequestBody VentaDTO dto){
        return ventaService.actualizarVenta(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarVenta(@PathVariable Long id){
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }
}
