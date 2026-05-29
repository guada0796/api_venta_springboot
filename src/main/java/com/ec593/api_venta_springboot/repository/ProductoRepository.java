package com.ec593.api_venta_springboot.repository;

import com.ec593.api_venta_springboot.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {


    Optional<Producto> findByNombre(String nombre);
}
