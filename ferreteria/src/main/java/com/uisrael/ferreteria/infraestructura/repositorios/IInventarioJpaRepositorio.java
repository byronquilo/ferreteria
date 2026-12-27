package com.uisrael.ferreteria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.ferreteria.infraestructura.persistencia.jpa.InventarioEntity;

public interface IInventarioJpaRepositorio extends JpaRepository<InventarioEntity, Integer>{

}
