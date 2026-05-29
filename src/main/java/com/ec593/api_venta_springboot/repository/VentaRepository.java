package com.ec593.api_venta_springboot.repository;

import com.ec593.api_venta_springboot.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    //Se pueden implementar métodos personalizados
}
