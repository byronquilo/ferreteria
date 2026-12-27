package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Venta;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.VentaEntity;

@Mapper (componentModel = "spring")
public interface IventaEntityPojoMapper {
	Venta toDominio (VentaEntity entity);
	VentaEntity toEntity (Venta ventapojo);

}
