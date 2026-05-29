package com.ec593.api_venta_springboot.service;

import com.ec593.api_venta_springboot.dto.ProductoDTO;
import com.ec593.api_venta_springboot.exception.NotFoundException;
import com.ec593.api_venta_springboot.mapper.Mapper;
import com.ec593.api_venta_springboot.model.Producto;
import com.ec593.api_venta_springboot.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService{

    @Autowired
    private ProductoRepository repo;

    @Override
    public List<ProductoDTO> traerProductos() {
        return repo.findAll().stream().map  (Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDto) {
        var prod = Producto.builder()
                .nombre(productoDto.getNombre())
                .id(productoDto.getId())
                .precio(productoDto.getPrecio())
                .cantidad(productoDto.getCantidad())
                .categoria(productoDto.getCategoria())
                .build();
        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto) {
        Producto prod = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        prod.setNombre(productoDto.getNombre());
        prod.setCategoria(productoDto.getCategoria());
        prod.setCantidad(productoDto.getCantidad());
        prod.setPrecio(productoDto.getPrecio());

        return Mapper.toDTO(repo.save(prod));

    }

    @Override
    public void eliminarProducto(Long id) {
        if(!repo.existsById(id)) throw new NotFoundException("Producto no encontrado`");
        repo.deleteById(id);
    }
}



























