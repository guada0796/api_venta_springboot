package com.ec593.api_venta_springboot.service;

import com.ec593.api_venta_springboot.dto.SucursalDTO;
import com.ec593.api_venta_springboot.exception.NotFoundException;
import com.ec593.api_venta_springboot.mapper.Mapper;
import com.ec593.api_venta_springboot.model.Sucursal;
import com.ec593.api_venta_springboot.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISucursalService{

    @Autowired
    private SucursalRepository repo;

    @Override
    public List<SucursalDTO> traerSucursales() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDto) {
        var s = Sucursal.builder()
                .nombre(sucursalDto.getNombre())
                .id(sucursalDto.getId())
                .direccion(sucursalDto.getDireccion())
                .build();
        return Mapper.toDTO(repo.save(s));
    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO) {
        Sucursal s = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        s.setNombre(sucursalDTO.getNombre());
        s.setDireccion(sucursalDTO.getDireccion());

        return Mapper.toDTO(repo.save(s));
    }

    @Override
    public void eliminarSucursal(Long id) {
        if(!repo.existsById(id)) throw new NotFoundException("Sucursal no encontrada");
        repo.deleteById(id);
    }
}
