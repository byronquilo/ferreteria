package com.uisrael.ferreteria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.ferreteria.infraestructura.persistencia.jpa.CompraEntity;

public interface ICompraJpaRepositorio extends JpaRepository<CompraEntity, Integer> {
	// programar consultas

}
