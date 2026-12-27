package com.uisrael.ferreteria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.ferreteria.infraestructura.persistencia.jpa.VentaEntity;

public interface IVentaJpaRepositorio extends JpaRepository<VentaEntity, Integer> {

}
