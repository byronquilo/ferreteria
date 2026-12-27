package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Rol;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.RolEntity;

@Mapper(componentModel = "spring")
public interface IRolEntityPojoMapper {
	Rol toDominio(RolEntity entity);
	RolEntity toEntity (Rol rolpojo);

}
