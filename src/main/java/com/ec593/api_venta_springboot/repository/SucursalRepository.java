package com.ec593.api_venta_springboot.repository;

import com.ec593.api_venta_springboot.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalRepository extends JpaRepository<Sucursal, Long> {

    //Se pueden implementar métodos personalizados
}
