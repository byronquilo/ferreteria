package com.uisrael.ferreteria.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.ferreteria.dominio.entidades.Detalle_Compra;
import com.uisrael.ferreteria.infraestructura.persistencia.jpa.Detalle_CompraEntity;

@Mapper (componentModel = "spring")
public interface IDetalle_CompraEntityPojoMapper {
	Detalle_Compra toDominio (Detalle_CompraEntity entity);
	Detalle_CompraEntity toEntity (Detalle_Compra detalle_comprapojo);

}
