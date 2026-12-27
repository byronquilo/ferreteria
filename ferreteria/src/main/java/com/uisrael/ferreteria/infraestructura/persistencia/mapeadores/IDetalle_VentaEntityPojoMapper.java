package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Venta;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.Detalle_VentaEntity;

@Mapper(componentModel = "spring")
public interface IDetalle_VentaEntityPojoMapper {
	Detalle_Venta toDominio(Detalle_VentaEntity entity);
	Detalle_VentaEntity toEntity(Detalle_Venta detalle_ventapojo);

}
