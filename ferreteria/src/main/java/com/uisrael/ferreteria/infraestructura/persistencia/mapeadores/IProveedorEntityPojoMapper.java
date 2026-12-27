package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Proveedor;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.ProveedorEntity;

@Mapper(componentModel = "spring")
public interface IProveedorEntityPojoMapper {
	Proveedor toDominio (ProveedorEntity entity);
	ProveedorEntity toEntity (Proveedor proveedorpojo);
	

}
