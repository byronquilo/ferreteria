package com.uisrael.ferreteria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.ferreteria.infraestructura.persistencia.jpa.Detalle_CompraEntity;

public interface IDetalle_CompraJpaRepositorio extends JpaRepository<Detalle_CompraEntity, Integer> {

}
