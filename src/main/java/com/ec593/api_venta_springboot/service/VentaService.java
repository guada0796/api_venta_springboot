package com.ec593.api_venta_springboot.service;

import com.ec593.api_venta_springboot.dto.DetalleVentaDTO;
import com.ec593.api_venta_springboot.dto.VentaDTO;
import com.ec593.api_venta_springboot.exception.NotFoundException;
import com.ec593.api_venta_springboot.mapper.Mapper;
import com.ec593.api_venta_springboot.model.DetalleVenta;
import com.ec593.api_venta_springboot.model.Producto;
import com.ec593.api_venta_springboot.model.Sucursal;
import com.ec593.api_venta_springboot.model.Venta;
import com.ec593.api_venta_springboot.repository.ProductoRepository;
import com.ec593.api_venta_springboot.repository.SucursalRepository;
import com.ec593.api_venta_springboot.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService{

    @Autowired
    private VentaRepository vtaRepo;
    @Autowired
    private ProductoRepository prodRepo;
    @Autowired
    private SucursalRepository sucRepo;

    @Override
    public List<VentaDTO> traerVentas() {

        List<Venta> ventas = vtaRepo.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();

        for(Venta v : ventas){
            ventasDto.add(Mapper.toDTO(v));
        }

        //return repo.findAll().stream().map(Mapper::toDTO).toList();
        return ventasDto;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDto) {

        Sucursal s = sucRepo.findById(ventaDto.getIdSucursal()).orElse(null);
        if(s == null) throw new NotFoundException("Sucursal no encontrada");

        List<DetalleVenta> detalleVentas = new ArrayList<>();

        Venta v = Venta.builder()
                .fecha(ventaDto.getFecha())
                .id(ventaDto.getId())
                .estado(ventaDto.getEstado())
                .total(ventaDto.getTotal())
                .sucursal(s)
                .build();

        Double totalCalculado = 0.0;

        for(DetalleVentaDTO detDto : ventaDto.getDetalle()){
            Producto p = prodRepo.findByNombre(detDto.getNombreProd()).orElse(null);
            if(p == null) throw new NotFoundException("Producto "+detDto.getNombreProd()+" no encontrado");

            DetalleVenta detalleVent =  new DetalleVenta();
            detalleVent.setProd(p);
            detalleVent.setPrecio(detDto.getPrecio());
            detalleVent.setCantProd(detDto.getCantProd());
            detalleVent.setVenta(v);

            detalleVentas.add(detalleVent);
            totalCalculado += (detDto.getCantProd() * detDto.getPrecio());
        }

        v.setDetalle(detalleVentas);

        return Mapper.toDTO(vtaRepo.save(v));
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {
        Venta v = vtaRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Venta no encontrada"));

        if(ventaDTO.getFecha() != null) v.setFecha(ventaDTO.getFecha());
        if(ventaDTO.getEstado() != null) v.setEstado(ventaDTO.getEstado());
        if(ventaDTO.getTotal() != null) v.setTotal(ventaDTO.getTotal());

        Sucursal s = sucRepo.findById(ventaDTO.getIdSucursal())
                .orElse(null);

        if(s == null)throw  new NotFoundException("Sucursal no encontrada");

        v.setSucursal(s);
        return Mapper.toDTO(vtaRepo.save(v));
    }

    @Override
    public void eliminarVenta(Long id) {
        if(!vtaRepo.existsById(id)) throw new NotFoundException("Venta no encontrada");
        vtaRepo.deleteById(id);
    }
}
