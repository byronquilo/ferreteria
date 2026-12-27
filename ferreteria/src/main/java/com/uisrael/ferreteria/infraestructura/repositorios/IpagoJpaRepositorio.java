package com.uisrael.ferreteria.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.ferreteria.infraestructura.persistencia.jpa.PagoEntity;

public interface IpagoJpaRepositorio extends JpaRepository<PagoEntity, Integer>{

}
