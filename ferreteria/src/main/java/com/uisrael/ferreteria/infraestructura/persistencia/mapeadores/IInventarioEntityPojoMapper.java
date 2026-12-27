package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Inventario;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.InventarioEntity;

@Mapper (componentModel = "spring")
public interface IInventarioEntityPojoMapper {
	Inventario toDominio(InventarioEntity entity);
	InventarioEntity toEntity (Inventario productopojo);
	
}
