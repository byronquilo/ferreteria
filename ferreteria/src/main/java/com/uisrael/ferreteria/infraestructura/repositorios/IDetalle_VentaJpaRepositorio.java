package com.uisrael.ferreteria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.ferreteria.infraestructura.persistencia.jpa.Detalle_VentaEntity;

public interface IDetalle_VentaJpaRepositorio extends JpaRepository<Detalle_VentaEntity, Integer> {

}
